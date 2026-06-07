<script setup lang="ts">
import { ref, reactive, computed, onMounted } from "vue";
import { showToast } from "vant";
import {
  fetchTournament,
  registerIndividual,
  registerTeam,
  fetchRegistrations,
  fetchTeams,
} from "../api/client";
import type {
  Tournament,
  TeamMemberRequest,
  Registration,
  Team,
} from "../types";
import {
  TOURNAMENT_STATUS_LABELS,
  PARTICIPATION_MODE_LABELS,
} from "../types";

const props = defineProps<{
  tournamentId: number;
}>();

const emit = defineEmits<{
  (e: "back"): void;
}>();

const loading = ref(false);
const tournament = ref<Tournament | null>(null);
const registrations = ref<Registration[]>([]);
const teams = ref<Team[]>([]);
const activeTab = ref<"info" | "individual" | "team">("info");

const individualForm = reactive({
  playerId: 0,
  playerName: "",
});

const teamForm = reactive({
  teamName: "",
  captainId: 0,
  captainName: "",
  members: [] as TeamMemberRequest[],
});

const canRegisterIndividual = computed(() => {
  return (
    tournament.value &&
    (tournament.value.participationMode === "INDIVIDUAL" ||
      tournament.value.participationMode === "BOTH")
  );
});

const canRegisterTeam = computed(() => {
  return (
    tournament.value &&
    (tournament.value.participationMode === "TEAM" ||
      tournament.value.participationMode === "BOTH")
  );
});

const teamMemberCount = computed(() => {
  return teamForm.members.length + 1;
});

const isValidTeamSize = computed(() => {
  if (!tournament.value) return false;
  return (
    teamMemberCount.value >= tournament.value.minTeamSize &&
    teamMemberCount.value <= tournament.value.maxTeamSize
  );
});

const playerIds = computed(() => {
  const ids = new Set<number>();
  if (teamForm.captainId) ids.add(teamForm.captainId);
  teamForm.members.forEach((m) => ids.add(m.playerId));
  return ids;
});

function addMember() {
  if (!tournament.value) return;
  if (teamMemberCount.value >= tournament.value.maxTeamSize) {
    showToast("已达到最大战队人数");
    return;
  }
  teamForm.members.push({ playerId: 0, playerName: "" });
}

function removeMember(index: number) {
  teamForm.members.splice(index, 1);
}

async function handleIndividualRegister() {
  if (!individualForm.playerId || !individualForm.playerName.trim()) {
    showToast("请填写完整信息");
    return;
  }

  try {
    loading.value = true;
    await registerIndividual({
      tournamentId: props.tournamentId,
      playerId: individualForm.playerId,
      playerName: individualForm.playerName,
    });
    showToast("报名成功");
    individualForm.playerId = 0;
    individualForm.playerName = "";
    await loadData();
  } catch (e: any) {
    showToast(e.message || "报名失败");
  } finally {
    loading.value = false;
  }
}

async function handleTeamRegister() {
  if (
    !teamForm.teamName.trim() ||
    !teamForm.captainId ||
    !teamForm.captainName.trim()
  ) {
    showToast("请填写完整信息");
    return;
  }

  if (
    teamForm.members.some((m) => !m.playerId || !m.playerName.trim())
  ) {
    showToast("请填写所有队员信息");
    return;
  }

  if (!isValidTeamSize.value) {
    showToast(
      `战队人数必须在 ${tournament.value?.minTeamSize} 到 ${tournament.value?.maxTeamSize} 人之间`
    );
    return;
  }

  if (playerIds.value.size !== teamMemberCount.value) {
    showToast("战队成员不能重复");
    return;
  }

  try {
    loading.value = true;
    await registerTeam({
      tournamentId: props.tournamentId,
      teamName: teamForm.teamName,
      captainId: teamForm.captainId,
      captainName: teamForm.captainName,
      members: teamForm.members,
    });
    showToast("战队报名成功");
    teamForm.teamName = "";
    teamForm.captainId = 0;
    teamForm.captainName = "";
    teamForm.members = [];
    await loadData();
  } catch (e: any) {
    showToast(e.message || "报名失败");
  } finally {
    loading.value = false;
  }
}

async function loadData() {
  try {
    loading.value = true;
    const [t, r, teamsData] = await Promise.all([
      fetchTournament(props.tournamentId),
      fetchRegistrations(props.tournamentId),
      fetchTeams(props.tournamentId),
    ]);
    tournament.value = t;
    registrations.value = r;
    teams.value = teamsData;
  } catch (e: any) {
    showToast("加载数据失败");
  } finally {
    loading.value = false;
  }
}

function formatDate(dateStr: string): string {
  return new Date(dateStr).toLocaleString("zh-CN", {
    year: "numeric",
    month: "2-digit",
    day: "2-digit",
    hour: "2-digit",
    minute: "2-digit",
  });
}

onMounted(loadData);
</script>

<template>
  <div class="registration-page">
    <div class="page-header">
      <van-button icon="arrow-left" plain @click="emit('back')">
        返回
      </van-button>
      <h2>赛事报名</h2>
      <div class="header-placeholder" />
    </div>

    <van-loading v-if="loading && !tournament" />

    <template v-else-if="tournament">
      <van-tabs v-model:active="activeTab">
        <van-tab title="赛事信息" name="info">
          <div class="tournament-info">
            <div class="info-card">
              <h3>{{ tournament.name }}</h3>
              <div class="tags">
                <van-tag type="primary">
                  {{ tournament.gameType }}
                </van-tag>
                <van-tag type="success">
                  {{ PARTICIPATION_MODE_LABELS[tournament.participationMode] }}
                </van-tag>
                <van-tag>
                  {{ TOURNAMENT_STATUS_LABELS[tournament.status] }}
                </van-tag>
              </div>
              <p class="description" v-if="tournament.description">
                {{ tournament.description }}
              </p>
              <div class="info-grid">
                <div class="info-item">
                  <span class="label">门店</span>
                  <span class="value">{{ tournament.storeName }}</span>
                </div>
                <div class="info-item">
                  <span class="label">奖金池</span>
                  <span class="value prize">
                    ¥{{ tournament.prizePool.toFixed(2) }}
                  </span>
                </div>
                <div class="info-item">
                  <span class="label">报名截止</span>
                  <span class="value">
                    {{ formatDate(tournament.registrationDeadline) }}
                  </span>
                </div>
                <div class="info-item">
                  <span class="label">比赛时间</span>
                  <span class="value">
                    {{ formatDate(tournament.startTime) }}
                  </span>
                </div>
                <div class="info-item" v-if="tournament.maxParticipants > 0">
                  <span class="label">人数上限</span>
                  <span class="value">{{ tournament.maxParticipants }} 人</span>
                </div>
                <div class="info-item" v-if="tournament.participationMode !== 'INDIVIDUAL'">
                  <span class="label">战队规模</span>
                  <span class="value">
                    {{ tournament.minTeamSize }}-{{ tournament.maxTeamSize }} 人
                  </span>
                </div>
              </div>
            </div>

            <div class="stats-section">
              <h4>报名统计</h4>
              <div class="stats-grid">
                <div class="stat-item">
                  <div class="stat-value">{{ registrations.length }}</div>
                  <div class="stat-label">总报名数</div>
                </div>
                <div class="stat-item">
                  <div class="stat-value">{{ teams.length }}</div>
                  <div class="stat-label">战队数</div>
                </div>
              </div>
            </div>

            <div class="teams-section" v-if="teams.length > 0">
              <h4>已报名战队</h4>
              <div class="team-list">
                <div class="team-item" v-for="team in teams" :key="team.id">
                  <div class="team-name">{{ team.name }}</div>
                  <div class="team-members">
                    <span
                      v-for="member in team.members"
                      :key="member.id"
                      class="member-tag"
                    >
                      {{ member.playerName }}
                      <van-tag v-if="member.isCaptain" type="primary">
                        队长
                      </van-tag>
                    </span>
                  </div>
                </div>
              </div>
            </div>

            <div class="players-section" v-if="registrations.filter(r => r.registrationType === 'INDIVIDUAL').length > 0">
              <h4>已报名个人</h4>
              <div class="player-list">
                <van-tag
                  v-for="reg in registrations.filter(r => r.registrationType === 'INDIVIDUAL')"
                  :key="reg.id"
                  class="player-tag"
                >
                  {{ reg.playerName }}
                </van-tag>
              </div>
            </div>
          </div>
        </van-tab>

        <van-tab
          v-if="canRegisterIndividual"
          title="个人报名"
          name="individual"
        >
          <div class="form-section">
            <van-cell-group inset>
              <van-field
                v-model.number="individualForm.playerId"
                label="玩家ID"
                type="number"
                placeholder="请输入玩家ID"
                required
              />
              <van-field
                v-model="individualForm.playerName"
                label="玩家昵称"
                placeholder="请输入玩家昵称"
                required
              />
            </van-cell-group>
            <van-button
              type="primary"
              block
              class="submit-btn"
              :loading="loading"
              @click="handleIndividualRegister"
            >
              确认报名
            </van-button>
          </div>
        </van-tab>

        <van-tab v-if="canRegisterTeam" title="战队报名" name="team">
          <div class="form-section">
            <van-cell-group inset>
              <van-field
                v-model="teamForm.teamName"
                label="战队名称"
                placeholder="请输入战队名称"
                required
              />
              <van-field
                v-model.number="teamForm.captainId"
                label="队长ID"
                type="number"
                placeholder="请输入队长ID"
                required
              />
              <van-field
                v-model="teamForm.captainName"
                label="队长昵称"
                placeholder="请输入队长昵称"
                required
              />
            </van-cell-group>

            <div class="members-section">
              <div class="members-header">
                <h4>
                  队员列表 ({{ teamMemberCount }}/{{ tournament.maxTeamSize }})
                </h4>
                <van-button size="small" @click="addMember">
                  添加队员
                </van-button>
              </div>
              <van-cell-group inset v-if="teamForm.members.length > 0">
                <div v-for="(member, index) in teamForm.members" :key="index">
                  <van-field
                    v-model.number="member.playerId"
                    :label="`队员${index + 1}ID`"
                    type="number"
                    placeholder="请输入玩家ID"
                    required
                  />
                  <van-field
                    v-model="member.playerName"
                    :label="`队员${index + 1}昵称`"
                    placeholder="请输入玩家昵称"
                    required
                  >
                    <template #right-icon>
                      <van-icon name="cross" @click="removeMember(index)" />
                    </template>
                  </van-field>
                </div>
              </van-cell-group>
              <div v-else class="empty-members">
                <van-empty description="点击上方按钮添加队员" />
              </div>
            </div>

            <div class="team-tip" v-if="!isValidTeamSize">
              <van-tag type="warning">
                战队人数需在 {{ tournament.minTeamSize }} 到 {{ tournament.maxTeamSize }} 人之间
              </van-tag>
            </div>

            <van-button
              type="primary"
              block
              class="submit-btn"
              :loading="loading"
              :disabled="!isValidTeamSize"
              @click="handleTeamRegister"
            >
              确认战队报名
            </van-button>
          </div>
        </van-tab>
      </van-tabs>
    </template>
  </div>
</template>

<style scoped>
.registration-page {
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

.info-card {
  background: #fff;
  border-radius: 12px;
  padding: 16px;
  margin-bottom: 16px;
}

.info-card h3 {
  margin: 0 0 12px 0;
  font-size: 18px;
}

.tags {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
  flex-wrap: wrap;
}

.description {
  color: #666;
  margin-bottom: 16px;
  line-height: 1.6;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

.info-item {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.info-item .label {
  font-size: 12px;
  color: #999;
}

.info-item .value {
  font-size: 14px;
  color: #333;
}

.info-item .prize {
  color: #ff6034;
  font-weight: 600;
}

.stats-section,
.teams-section,
.players-section {
  background: #fff;
  border-radius: 12px;
  padding: 16px;
  margin-bottom: 16px;
}

.stats-section h4,
.teams-section h4,
.players-section h4 {
  margin: 0 0 12px 0;
  font-size: 16px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
}

.stat-item {
  text-align: center;
}

.stat-value {
  font-size: 28px;
  font-weight: 600;
  color: #1989fa;
}

.stat-label {
  font-size: 12px;
  color: #999;
}

.team-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.team-item {
  padding: 12px;
  background: #f7f8fa;
  border-radius: 8px;
}

.team-name {
  font-weight: 600;
  margin-bottom: 8px;
}

.team-members {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.member-tag {
  display: flex;
  align-items: center;
  gap: 4px;
  padding: 4px 8px;
  background: #fff;
  border-radius: 4px;
  font-size: 12px;
}

.player-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.player-tag {
  margin: 0 !important;
}

.form-section {
  padding: 16px 0;
}

.members-section {
  margin-top: 16px;
}

.members-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 16px;
  margin-bottom: 12px;
}

.members-header h4 {
  margin: 0;
  font-size: 16px;
}

.empty-members {
  padding: 20px 0;
}

.team-tip {
  padding: 12px 16px;
  text-align: center;
}

.submit-btn {
  margin-top: 24px;
}
</style>
