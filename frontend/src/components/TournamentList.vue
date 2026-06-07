<script setup lang="ts">
import { onMounted, ref } from "vue";
import { showToast } from "vant";
import { fetchTournaments, publishTournament } from "../api/client";
import type { Tournament } from "../types";
import {
  TOURNAMENT_STATUS_LABELS,
  PARTICIPATION_MODE_LABELS,
} from "../types";

const emit = defineEmits<{
  (e: "create"): void;
  (e: "view", id: number): void;
  (e: "register", id: number): void;
  (e: "draw", id: number): void;
  (e: "matches", id: number): void;
}>();

const tournaments = ref<Tournament[]>([]);
const loading = ref(false);

const statusColors: Record<string, any> = {
  DRAFT: "",
  PUBLISHED: "primary",
  REGISTRATION_OPEN: "success",
  REGISTRATION_CLOSED: "warning",
  GROUPING: "warning",
  IN_PROGRESS: "primary",
  COMPLETED: "success",
  CANCELLED: "danger",
};

function formatDate(dateStr: string): string {
  return new Date(dateStr).toLocaleString("zh-CN", {
    month: "2-digit",
    day: "2-digit",
    hour: "2-digit",
    minute: "2-digit",
  });
}

function canPublish(t: Tournament): boolean {
  return t.status === "DRAFT";
}

function canRegister(t: Tournament): boolean {
  return (
    t.status === "PUBLISHED" || t.status === "REGISTRATION_OPEN"
  );
}

function canDraw(t: Tournament): boolean {
  return (
    t.status === "REGISTRATION_OPEN" || t.status === "REGISTRATION_CLOSED"
  );
}

function canViewMatches(t: Tournament): boolean {
  return (
    t.status === "GROUPING" ||
    t.status === "IN_PROGRESS" ||
    t.status === "COMPLETED"
  );
}

async function handlePublish(id: number) {
  try {
    loading.value = true;
    await publishTournament(id);
    showToast("发布成功");
    await loadTournaments();
  } catch (e: any) {
    showToast(e.message || "发布失败");
  } finally {
    loading.value = false;
  }
}

async function loadTournaments() {
  try {
    tournaments.value = await fetchTournaments();
  } catch (e: any) {
    showToast("加载赛事列表失败");
  }
}

onMounted(loadTournaments);
</script>

<template>
  <div class="tournament-list">
    <div class="list-header">
      <h2>赛事管理</h2>
      <van-button type="primary" size="small" @click="emit('create')">
        发布赛事
      </van-button>
    </div>

    <div class="tournament-grid">
      <van-loading v-if="loading" />
      <div v-else class="tournament-card" v-for="t in tournaments" :key="t.id">
        <div class="card-header">
          <div class="card-title">{{ t.name }}</div>
          <van-tag :type="statusColors[t.status]">
            {{ TOURNAMENT_STATUS_LABELS[t.status] }}
          </van-tag>
        </div>

        <div class="card-body">
          <div class="info-row">
            <span class="label">游戏</span>
            <span class="value">{{ t.gameType }}</span>
          </div>
          <div class="info-row">
            <span class="label">模式</span>
            <span class="value">{{ PARTICIPATION_MODE_LABELS[t.participationMode] }}</span>
          </div>
          <div class="info-row">
            <span class="label">奖金池</span>
            <span class="value prize">¥{{ t.prizePool.toFixed(2) }}</span>
          </div>
          <div class="info-row">
            <span class="label">报名截止</span>
            <span class="value">{{ formatDate(t.registrationDeadline) }}</span>
          </div>
          <div class="info-row">
            <span class="label">比赛时间</span>
            <span class="value">{{ formatDate(t.startTime) }}</span>
          </div>
          <div class="info-row" v-if="t.maxParticipants > 0">
            <span class="label">人数上限</span>
            <span class="value">{{ t.maxParticipants }} 人</span>
          </div>
          <div class="info-row" v-if="t.participationMode !== 'INDIVIDUAL'">
            <span class="label">战队规模</span>
            <span class="value">{{ t.minTeamSize }}-{{ t.maxTeamSize }} 人</span>
          </div>
        </div>

        <div class="card-footer">
          <van-button
            v-if="canPublish(t)"
            size="small"
            type="primary"
            @click="handlePublish(t.id)"
            :loading="loading"
          >
            发布
          </van-button>
          <van-button
            v-if="canRegister(t)"
            size="small"
            type="success"
            @click="emit('register', t.id)"
          >
            报名
          </van-button>
          <van-button
            v-if="canDraw(t)"
            size="small"
            type="warning"
            @click="emit('draw', t.id)"
          >
            抽签分组
          </van-button>
          <van-button
            v-if="canViewMatches(t)"
            size="small"
            @click="emit('matches', t.id)"
          >
            比赛详情
          </van-button>
          <van-button size="small" plain @click="emit('view', t.id)">
            查看
          </van-button>
        </div>
      </div>

      <div v-if="!loading && tournaments.length === 0" class="empty-state">
        <van-empty description="暂无赛事" />
      </div>
    </div>
  </div>
</template>

<style scoped>
.tournament-list {
  padding: 16px;
}

.list-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.list-header h2 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
}

.tournament-grid {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.tournament-card {
  background: #fff;
  border-radius: 12px;
  padding: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
  padding-bottom: 12px;
  border-bottom: 1px solid #f0f0f0;
}

.card-title {
  font-size: 16px;
  font-weight: 600;
}

.card-body {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 8px;
  margin-bottom: 12px;
}

.info-row {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.info-row .label {
  font-size: 12px;
  color: #999;
}

.info-row .value {
  font-size: 14px;
  color: #333;
}

.info-row .prize {
  color: #ff6034;
  font-weight: 600;
}

.card-footer {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.empty-state {
  padding: 40px 0;
}
</style>
