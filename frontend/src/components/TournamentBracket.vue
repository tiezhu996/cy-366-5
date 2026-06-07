<script setup lang="ts">
import { ref, onMounted, reactive } from "vue";
import { showToast, showDialog } from "vant";
import {
  fetchTournament,
  performRandomDraw,
  fetchGroups,
  fetchMatches,
  recordMatchResult,
} from "../api/client";
import type {
  Tournament,
  MatchGroup,
  Match,
  RecordMatchResultRequest,
} from "../types";
import {
  TOURNAMENT_STATUS_LABELS,
  MATCH_STATUS_LABELS,
} from "../types";

const props = defineProps<{
  tournamentId: number;
}>();

const emit = defineEmits<{
  (e: "back"): void;
}>();

const loading = ref(false);
const drawing = ref(false);
const tournament = ref<Tournament | null>(null);
const groups = ref<MatchGroup[]>([]);
const matches = ref<Match[]>([]);
const activeTab = ref<"groups" | "matches">("groups");

const resultDialog = reactive({
  show: false,
  match: null as Match | null,
  winner: 1,
  score1: 0,
  score2: 0,
  details: "",
});

function canDraw(): boolean {
  if (tournament.value) {
    return (
      tournament.value.status === "REGISTRATION_OPEN" ||
      tournament.value.status === "REGISTRATION_CLOSED"
    );
  }
  return false;
}

async function handleDraw() {
  try {
    await showDialog({
      title: "确认抽签",
      message: "抽签后将自动分组并生成对阵，确认继续？",
    });

    drawing.value = true;
    groups.value = await performRandomDraw(props.tournamentId);
    showToast("抽签完成");
    await Promise.all([loadGroups(), loadMatches(), loadTournament()]);
  } catch (e: any) {
    if (e !== "cancel") {
      showToast(e.message || "抽签失败");
    }
  } finally {
    drawing.value = false;
  }
}

function openResultDialog(match: Match) {
  if (match.status === "COMPLETED") {
    showToast("该比赛已记录结果");
    return;
  }
  resultDialog.match = match;
  resultDialog.winner = 1;
  resultDialog.score1 = 0;
  resultDialog.score2 = 0;
  resultDialog.details = "";
  resultDialog.show = true;
}

async function submitResult() {
  if (!resultDialog.match) return;

  const winnerId =
    resultDialog.winner === 1
      ? resultDialog.match.participant1Id
      : resultDialog.match.participant2Id;
  const winnerType =
    resultDialog.winner === 1
      ? resultDialog.match.participant1Type
      : resultDialog.match.participant2Type;
  const winnerName =
    resultDialog.winner === 1
      ? resultDialog.match.participant1Name
      : resultDialog.match.participant2Name;
  const loserId =
    resultDialog.winner === 1
      ? resultDialog.match.participant2Id
      : resultDialog.match.participant1Id;
  const loserType =
    resultDialog.winner === 1
      ? resultDialog.match.participant2Type
      : resultDialog.match.participant1Type;
  const loserName =
    resultDialog.winner === 1
      ? resultDialog.match.participant2Name
      : resultDialog.match.participant1Name;
  const scoreWinner =
    resultDialog.winner === 1 ? resultDialog.score1 : resultDialog.score2;
  const scoreLoser =
    resultDialog.winner === 1 ? resultDialog.score2 : resultDialog.score1;

  if (scoreWinner <= scoreLoser) {
    showToast("获胜方得分必须大于失败方");
    return;
  }

  try {
    loading.value = true;
    const request: RecordMatchResultRequest = {
      winnerId,
      winnerType,
      winnerName,
      loserId,
      loserType,
      loserName,
      scoreWinner,
      scoreLoser,
      matchDetails: resultDialog.details,
    };
    await recordMatchResult(resultDialog.match.id, request);
    showToast("结果记录成功");
    resultDialog.show = false;
    await loadMatches();
  } catch (e: any) {
    showToast(e.message || "记录失败");
  } finally {
    loading.value = false;
  }
}

async function loadTournament() {
  tournament.value = await fetchTournament(props.tournamentId);
}

async function loadGroups() {
  groups.value = await fetchGroups(props.tournamentId);
}

async function loadMatches() {
  matches.value = await fetchMatches(props.tournamentId);
}

async function loadData() {
  try {
    loading.value = true;
    await Promise.all([loadTournament(), loadGroups(), loadMatches()]);
  } catch (e: any) {
    showToast("加载数据失败");
  } finally {
    loading.value = false;
  }
}

function getMatchStatusColor(status: string): any {
  switch (status) {
    case "SCHEDULED":
      return "";
    case "IN_PROGRESS":
      return "primary";
    case "COMPLETED":
      return "success";
    case "CANCELLED":
      return "danger";
    default:
      return "";
  }
}

onMounted(loadData);
</script>

<template>
  <div class="tournament-bracket">
    <div class="page-header">
      <van-button icon="arrow-left" plain @click="emit('back')">
        返回
      </van-button>
      <h2>赛事管理</h2>
      <div class="header-placeholder" />
    </div>

    <van-loading v-if="loading && !tournament" />

    <template v-else-if="tournament">
      <div class="tournament-header">
        <h3>{{ tournament.name }}</h3>
        <div class="header-info">
          <van-tag type="primary">{{ tournament.gameType }}</van-tag>
          <van-tag>{{ TOURNAMENT_STATUS_LABELS[tournament.status] }}</van-tag>
        </div>
        <div class="draw-section" v-if="canDraw()">
          <van-button
            type="warning"
            block
            :loading="drawing"
            @click="handleDraw"
          >
            <template #icon>
              <van-icon name="random" />
            </template>
            开始抽签分组
          </van-button>
          <p class="draw-tip">
            抽签后系统将自动随机分组并生成对阵表
          </p>
        </div>
      </div>

      <van-tabs v-model:active="activeTab">
        <van-tab title="分组情况" name="groups">
          <div class="groups-container">
            <div
              v-if="groups.length === 0"
              class="empty-groups"
            >
              <van-empty description="暂无分组数据，请先进行抽签" />
            </div>
            <div
              v-else
              class="group-card"
              v-for="group in groups"
              :key="group.id"
            >
              <div class="group-header">
                <h4>{{ group.groupName }}</h4>
              </div>
              <div class="group-members">
                <div
                  class="member-item"
                  v-for="(member, idx) in group.members"
                  :key="member.id"
                >
                  <span class="seed">
                    {{ member.seed || idx + 1 }}
                  </span>
                  <span class="member-name">{{ member.participantName }}</span>
                  <van-tag>
                    {{ member.participantType === "TEAM" ? "战队" : "个人" }}
                  </van-tag>
                </div>
              </div>
            </div>
          </div>
        </van-tab>

        <van-tab title="比赛对阵" name="matches">
          <div class="matches-container">
            <div
              v-if="matches.length === 0"
              class="empty-matches"
            >
              <van-empty description="暂无比赛数据" />
            </div>
            <div
              v-else
              class="match-card"
              v-for="match in matches"
              :key="match.id"
            >
              <div class="match-header">
                <span class="match-round">{{ match.matchRound }}</span>
                <van-tag :type="getMatchStatusColor(match.status)">
                  {{ MATCH_STATUS_LABELS[match.status] }}
                </van-tag>
              </div>

              <div class="match-body">
                <div class="team-side">
                  <span class="team-name">{{ match.participant1Name }}</span>
                  <span class="team-type">
                    {{ match.participant1Type === "TEAM" ? "战队" : "个人" }}
                  </span>
                </div>

                <div class="vs-section">
                  <template v-if="match.result">
                    <div class="score-display">
                      <span
                        :class="{ winner: match.result.winnerId === match.participant1Id }"
                      >
                        {{ match.result.winnerId === match.participant1Id ? match.result.scoreWinner : match.result.scoreLoser }}
                      </span>
                      <span class="vs">VS</span>
                      <span
                        :class="{ winner: match.result.winnerId === match.participant2Id }"
                      >
                        {{ match.result.winnerId === match.participant2Id ? match.result.scoreWinner : match.result.scoreLoser }}
                      </span>
                    </div>
                    <div class="winner-info">
                      <van-tag type="success">
                        胜者: {{ match.result.winnerName }}
                      </van-tag>
                    </div>
                  </template>
                  <template v-else>
                    <span class="vs-text">VS</span>
                  </template>
                </div>

                <div class="team-side right">
                  <span class="team-name">{{ match.participant2Name }}</span>
                  <span class="team-type">
                    {{ match.participant2Type === "TEAM" ? "战队" : "个人" }}
                  </span>
                </div>
              </div>

              <div class="match-footer">
                <van-button
                  v-if="match.status !== 'COMPLETED'"
                  size="small"
                  type="primary"
                  @click="openResultDialog(match)"
                >
                  记录结果
                </van-button>
                <div v-else class="completed-info">
                  比赛已结束
                </div>
              </div>
            </div>
          </div>
        </van-tab>
      </van-tabs>
    </template>

    <van-popup
      v-model:show="resultDialog.show"
      position="bottom"
      round
      :style="{ height: '60%' }"
    >
      <div class="result-dialog" v-if="resultDialog.match">
        <div class="dialog-header">
          <h3>记录比赛结果</h3>
          <van-icon name="cross" @click="resultDialog.show = false" />
        </div>

        <div class="dialog-match-info">
          <div class="team-info">
            <span
              class="team-name"
              :class="{ selected: resultDialog.winner === 1 }"
              @click="resultDialog.winner = 1"
            >
              {{ resultDialog.match.participant1Name }}
            </span>
          </div>
          <span class="vs">VS</span>
          <div class="team-info">
            <span
              class="team-name"
              :class="{ selected: resultDialog.winner === 2 }"
              @click="resultDialog.winner = 2"
            >
              {{ resultDialog.match.participant2Name }}
            </span>
          </div>
        </div>

        <div class="score-inputs">
          <van-field
            v-model.number="resultDialog.score1"
            type="number"
            :label="resultDialog.match.participant1Name"
            placeholder="请输入得分"
          />
          <van-field
            v-model.number="resultDialog.score2"
            type="number"
            :label="resultDialog.match.participant2Name"
            placeholder="请输入得分"
          />
        </div>

        <van-field
          v-model="resultDialog.details"
          label="比赛详情"
          type="textarea"
          placeholder="请输入比赛详情（可选）"
          rows="3"
          maxlength="500"
        />

        <div class="dialog-footer">
          <van-button
            type="primary"
            block
            :loading="loading"
            @click="submitResult"
          >
            确认提交
          </van-button>
        </div>
      </div>
    </van-popup>
  </div>
</template>

<style scoped>
.tournament-bracket {
  padding: 16px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.page-header h2 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
}

.header-placeholder {
  width: 60px;
}

.tournament-header {
  background: #fff;
  border-radius: 12px;
  padding: 16px;
  margin-bottom: 16px;
}

.tournament-header h3 {
  margin: 0 0 8px 0;
  font-size: 18px;
}

.header-info {
  display: flex;
  gap: 8px;
  margin-bottom: 16px;
}

.draw-section {
  margin-top: 12px;
}

.draw-tip {
  text-align: center;
  font-size: 12px;
  color: #999;
  margin: 8px 0 0 0;
}

.groups-container,
.matches-container {
  padding: 16px 0;
}

.empty-groups,
.empty-matches {
  padding: 40px 0;
}

.group-card {
  background: #fff;
  border-radius: 12px;
  margin-bottom: 12px;
  overflow: hidden;
}

.group-header {
  background: linear-gradient(135deg, #1989fa, #007dff);
  color: #fff;
  padding: 12px 16px;
}

.group-header h4 {
  margin: 0;
  font-size: 16px;
}

.group-members {
  padding: 12px 16px;
}

.member-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px 0;
  border-bottom: 1px solid #f0f0f0;
}

.member-item:last-child {
  border-bottom: none;
}

.seed {
  width: 24px;
  height: 24px;
  background: #1989fa;
  color: #fff;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: 600;
}

.member-name {
  flex: 1;
  font-size: 14px;
}

.match-card {
  background: #fff;
  border-radius: 12px;
  padding: 16px;
  margin-bottom: 12px;
}

.match-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.match-round {
  font-size: 14px;
  font-weight: 600;
  color: #333;
}

.match-body {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
}

.team-side {
  flex: 1;
  text-align: center;
}

.team-side.right {
  text-align: center;
}

.team-name {
  display: block;
  font-size: 14px;
  font-weight: 500;
  margin-bottom: 4px;
}

.team-type {
  font-size: 12px;
  color: #999;
}

.vs-section {
  padding: 0 16px;
  text-align: center;
}

.vs-text {
  font-size: 18px;
  font-weight: 600;
  color: #ff6034;
}

.score-display {
  display: flex;
  align-items: center;
  gap: 12px;
}

.score-display span {
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.score-display span.winner {
  color: #07c160;
}

.score-display .vs {
  font-size: 14px;
  color: #999;
}

.winner-info {
  margin-top: 4px;
}

.match-footer {
  text-align: center;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.completed-info {
  color: #07c160;
  font-size: 14px;
}

.result-dialog {
  padding: 16px;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.dialog-header h3 {
  margin: 0;
  font-size: 18px;
}

.dialog-match-info {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
  padding: 16px;
  background: #f7f8fa;
  border-radius: 8px;
}

.team-info {
  flex: 1;
  text-align: center;
}

.team-info .team-name {
  font-size: 16px;
  font-weight: 500;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 6px;
  transition: all 0.2s;
}

.team-info .team-name.selected {
  background: #1989fa;
  color: #fff;
}

.dialog-match-info .vs {
  padding: 0 16px;
  color: #999;
}

.score-inputs {
  margin-bottom: 16px;
}

.dialog-footer {
  margin-top: auto;
}
</style>
