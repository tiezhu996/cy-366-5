<script setup lang="ts">
import { onMounted, ref, watch } from "vue";
import { fetchOverview } from "./api/client";
import { APP_CODE, APP_NAME } from "./constants/app";
import { REQUEST_MESSAGES } from "./constants/messages";
import { createFallbackOverview } from "./state/dashboard";
import type { OverviewResponse } from "./types";
import FeatureStrip from "./components/FeatureStrip.vue";
import MetricGrid from "./components/MetricGrid.vue";
import OperationsTable from "./components/OperationsTable.vue";
import TournamentList from "./components/TournamentList.vue";
import CreateTournament from "./components/CreateTournament.vue";
import RegistrationPage from "./components/RegistrationPage.vue";
import TournamentBracket from "./components/TournamentBracket.vue";
import { routes } from "./routes";

const currentPath = ref(window.location.hash.slice(1) || "/");
const overview = ref<OverviewResponse>(createFallbackOverview());
const notice = ref(REQUEST_MESSAGES.overviewFallback);

const showCreateTournament = ref(false);
const showRegistration = ref(false);
const showBracket = ref(false);
const selectedTournamentId = ref<number | null>(null);

watch(currentPath, (newPath) => {
  window.location.hash = newPath;
  showCreateTournament.value = false;
  showRegistration.value = false;
  showBracket.value = false;
  selectedTournamentId.value = null;
});

function goHealth() {
  window.location.href = REQUEST_MESSAGES.healthPath;
}

function navigate(path: string) {
  currentPath.value = path;
}

function handleCreateTournament() {
  showCreateTournament.value = true;
}

function handleViewTournament(id: number) {
  selectedTournamentId.value = id;
  showRegistration.value = true;
}

function handleRegisterTournament(id: number) {
  selectedTournamentId.value = id;
  showRegistration.value = true;
}

function handleDrawTournament(id: number) {
  selectedTournamentId.value = id;
  showBracket.value = true;
}

function handleMatchesTournament(id: number) {
  selectedTournamentId.value = id;
  showBracket.value = true;
}

function handleBackFromCreate() {
  showCreateTournament.value = false;
}

function handleBackFromRegistration() {
  showRegistration.value = false;
  selectedTournamentId.value = null;
}

function handleBackFromBracket() {
  showBracket.value = false;
  selectedTournamentId.value = null;
}

function handleTournamentCreated() {
  showCreateTournament.value = false;
  refreshOverview();
}

async function refreshOverview() {
  try {
    overview.value = await fetchOverview();
  } catch {
    /* ignore */
  }
}

onMounted(async () => {
  window.addEventListener("hashchange", () => {
    currentPath.value = window.location.hash.slice(1) || "/";
  });

  try {
    overview.value = await fetchOverview();
    notice.value = "后端服务已联通，当前展示实时接口数据。";
  } catch {
    notice.value = REQUEST_MESSAGES.overviewFallback;
  }
});
</script>

<template>
  <main class="app-shell">
    <header class="topbar">
      <div>
        <span class="brand-code">{{ APP_CODE }}</span>
        <h1 class="brand-title">{{ APP_NAME }}</h1>
      </div>
      <van-button type="primary" @click="goHealth">API Health</van-button>
    </header>

    <nav class="tabbar">
      <router-link
        v-for="route in routes"
        :key="route.path"
        :to="'#' + route.path"
        class="tab-link"
        :class="{ active: currentPath === route.path }"
        @click.prevent="navigate(route.path)"
      >
        {{ route.label }}
      </router-link>
    </nav>

    <section class="workspace">
      <template v-if="currentPath === '/'">
        <div class="lead-grid">
          <article class="hero-panel">
            <span class="pill">{{ notice }}</span>
            <h2>{{ overview.appName }}</h2>
            <p>{{ overview.description }}</p>
          </article>
          <MetricGrid :items="overview.kpis" />
        </div>
        <FeatureStrip :items="overview.features" />
        <section class="work-panel">
          <h2>运营任务流</h2>
          <OperationsTable :records="overview.records" />
        </section>
      </template>

      <template v-else-if="currentPath === '/tournaments'">
        <template v-if="showCreateTournament">
          <CreateTournament
            @back="handleBackFromCreate"
            @success="handleTournamentCreated"
          />
        </template>
        <template v-else-if="showRegistration && selectedTournamentId">
          <RegistrationPage
            :tournament-id="selectedTournamentId"
            @back="handleBackFromRegistration"
          />
        </template>
        <template v-else-if="showBracket && selectedTournamentId">
          <TournamentBracket
            :tournament-id="selectedTournamentId"
            @back="handleBackFromBracket"
          />
        </template>
        <template v-else>
          <TournamentList
            @create="handleCreateTournament"
            @view="handleViewTournament"
            @register="handleRegisterTournament"
            @draw="handleDrawTournament"
            @matches="handleMatchesTournament"
          />
        </template>
      </template>

      <template v-else>
        <div class="placeholder-page">
          <van-empty description="功能开发中" />
        </div>
      </template>
    </section>
  </main>
</template>
