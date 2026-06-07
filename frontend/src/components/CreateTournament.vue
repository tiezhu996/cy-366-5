<script setup lang="ts">
import { ref, reactive } from "vue";
import { showToast } from "vant";
import { createTournament } from "../api/client";
import type { CreateTournamentRequest } from "../types";

const emit = defineEmits<{
  (e: "back"): void;
  (e: "success"): void;
}>();

const loading = ref(false);

const form = reactive<CreateTournamentRequest>({
  name: "",
  gameType: "",
  description: "",
  storeId: 1,
  storeName: "中心电竞馆",
  participationMode: "BOTH",
  registrationDeadline: "",
  startTime: "",
  endTime: "",
  maxParticipants: 32,
  minTeamSize: 1,
  maxTeamSize: 5,
  prizePool: 0,
});

const gameTypes = [
  { text: "英雄联盟", value: "英雄联盟" },
  { text: "CSGO", value: "CSGO" },
  { text: "王者荣耀", value: "王者荣耀" },
  { text: "DOTA2", value: "DOTA2" },
  { text: "和平精英", value: "和平精英" },
  { text: "绝地求生", value: "绝地求生" },
  { text: "原神", value: "原神" },
  { text: "其他", value: "其他" },
];

const participationModes = [
  { text: "个人赛", value: "INDIVIDUAL" },
  { text: "团队赛", value: "TEAM" },
  { text: "混合赛", value: "BOTH" },
];

const minDate = ref(getMinDateTime());

function getMinDateTime(): number {
  return Date.now();
}

async function handleSubmit() {
  if (!form.name.trim()) {
    showToast("请输入赛事名称");
    return;
  }
  if (!form.gameType) {
    showToast("请选择游戏类型");
    return;
  }
  if (!form.registrationDeadline) {
    showToast("请选择报名截止时间");
    return;
  }
  if (!form.startTime) {
    showToast("请选择比赛开始时间");
    return;
  }
  if (new Date(form.registrationDeadline) >= new Date(form.startTime)) {
    showToast("报名截止时间必须早于比赛开始时间");
    return;
  }

  try {
    loading.value = true;
    await createTournament(form);
    showToast("赛事创建成功");
    emit("success");
  } catch (e: any) {
    showToast(e.message || "创建失败");
  } finally {
    loading.value = false;
  }
}
</script>

<template>
  <div class="create-tournament">
    <div class="page-header">
      <van-button icon="arrow-left" plain @click="emit('back')">
        返回
      </van-button>
      <h2>发布赛事</h2>
      <div class="header-placeholder" />
    </div>

    <van-form @submit="handleSubmit" class="tournament-form">
      <van-cell-group inset>
        <van-field
          v-model="form.name"
          label="赛事名称"
          placeholder="请输入赛事名称"
          maxlength="50"
          required
        />
        <van-field
          v-model="form.gameType"
          is-link
          readonly
          label="游戏类型"
          placeholder="请选择游戏类型"
          required
          @click="gameTypePicker = true"
        />
        <van-popup
          v-model:show="gameTypePicker"
          position="bottom"
          round
        >
          <van-picker
            :columns="gameTypes"
            @confirm="(val: any) => (form.gameType = val.value)"
          />
        </van-popup>
        <van-field
          v-model="form.description"
          label="赛事描述"
          type="textarea"
          placeholder="请输入赛事描述"
          rows="3"
          maxlength="500"
          autosize
        />
        <van-field
          v-model="form.storeName"
          label="门店名称"
          placeholder="请输入门店名称"
          readonly
        />
        <van-field
          v-model="form.participationMode"
          is-link
          readonly
          label="参赛模式"
          placeholder="请选择参赛模式"
          required
          @click="modePicker = true"
        />
        <van-popup v-model:show="modePicker" position="bottom" round>
          <van-picker
            :columns="participationModes"
            @confirm="(val: any) => (form.participationMode = val.value)"
          />
        </van-popup>
        <van-field
          v-model="form.registrationDeadline"
          label="报名截止"
          type="datetime-local"
          :min="getMinDateTime()"
          placeholder="请选择报名截止时间"
          required
        />
        <van-field
          v-model="form.startTime"
          label="比赛开始"
          type="datetime-local"
          :min="getMinDateTime()"
          placeholder="请选择比赛开始时间"
          required
        />
        <van-field
          v-model="form.endTime"
          label="比赛结束"
          type="datetime-local"
          :min="form.startTime ? new Date(form.startTime).getTime() : getMinDateTime()"
          placeholder="请选择比赛结束时间（可选）"
        />
        <van-field
          v-model.number="form.maxParticipants"
          label="人数上限"
          type="number"
          placeholder="0 表示不限制"
        />
        <van-field
          v-model.number="form.minTeamSize"
          label="最小战队人数"
          type="number"
          placeholder="请输入最小战队人数"
        />
        <van-field
          v-model.number="form.maxTeamSize"
          label="最大战队人数"
          type="number"
          placeholder="请输入最大战队人数"
        />
        <van-field
          v-model.number="form.prizePool"
          label="奖金池(元)"
          type="number"
          placeholder="请输入奖金池金额"
        />
      </van-cell-group>

      <div class="submit-section">
        <van-button
          type="primary"
          native-type="submit"
          block
          :loading="loading"
        >
            创建赛事
          </van-button>
      </div>
    </van-form>
  </div>
</template>

<script lang="ts">
export default {
  data() {
    return {
      gameTypePicker: false,
      modePicker: false,
    };
  },
};
</script>

<style scoped>
.create-tournament {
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

.tournament-form {
  max-width: 600px;
  margin: 0 auto;
}

.submit-section {
  margin-top: 24px;
  padding: 0 16px;
}
</style>
