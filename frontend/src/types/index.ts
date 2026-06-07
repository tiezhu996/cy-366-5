export interface FeatureItem {
  id: number;
  title: string;
  description: string;
  status: string;
  metric: string;
}

export interface KpiItem {
  label: string;
  value: string;
  trend: string;
  tone: string;
}

export interface OperationRecord {
  key: string;
  name: string;
  owner: string;
  status: string;
  metric: string;
  priority: string;
}

export interface OverviewResponse {
  appName: string;
  appCode: string;
  description: string;
  features: FeatureItem[];
  kpis: KpiItem[];
  records: OperationRecord[];
}

export type TournamentStatus =
  | "DRAFT"
  | "PUBLISHED"
  | "REGISTRATION_OPEN"
  | "REGISTRATION_CLOSED"
  | "GROUPING"
  | "IN_PROGRESS"
  | "COMPLETED"
  | "CANCELLED";

export type ParticipationMode = "INDIVIDUAL" | "TEAM" | "BOTH";

export type RegistrationType = "INDIVIDUAL" | "TEAM";

export type RegistrationStatus =
  | "REGISTERED"
  | "CONFIRMED"
  | "CANCELLED"
  | "DISQUALIFIED";

export type MatchStatus = "SCHEDULED" | "IN_PROGRESS" | "COMPLETED" | "CANCELLED";

export interface Tournament {
  id: number;
  name: string;
  gameType: string;
  description: string;
  storeId: number;
  storeName: string;
  participationMode: ParticipationMode;
  registrationDeadline: string;
  startTime: string;
  endTime?: string;
  maxParticipants: number;
  minTeamSize: number;
  maxTeamSize: number;
  prizePool: number;
  status: TournamentStatus;
  createdAt: string;
  updatedAt: string;
}

export interface TeamMember {
  id: number;
  teamId: number;
  playerId: number;
  playerName: string;
  isCaptain: boolean;
  joinedAt: string;
}

export interface Team {
  id: number;
  name: string;
  logoUrl?: string;
  captainId: number;
  tournamentId: number;
  createdAt: string;
  members: TeamMember[];
}

export interface Registration {
  id: number;
  tournamentId: number;
  registrationType: RegistrationType;
  playerId: number;
  playerName: string;
  teamId?: number;
  status: RegistrationStatus;
  registeredAt: string;
}

export interface MatchGroupMember {
  id: number;
  groupId: number;
  participantType: string;
  participantId: number;
  participantName: string;
  seed?: number;
}

export interface MatchGroup {
  id: number;
  tournamentId: number;
  groupName: string;
  createdAt: string;
  members: MatchGroupMember[];
}

export interface MatchResult {
  id: number;
  matchId: number;
  winnerType: string;
  winnerId: number;
  winnerName: string;
  loserType: string;
  loserId: number;
  loserName: string;
  scoreWinner: number;
  scoreLoser: number;
  matchDetails?: string;
  completedAt: string;
}

export interface Match {
  id: number;
  tournamentId: number;
  groupId?: number;
  matchRound?: string;
  participant1Type: string;
  participant1Id: number;
  participant1Name: string;
  participant2Type: string;
  participant2Id: number;
  participant2Name: string;
  matchTime?: string;
  status: MatchStatus;
  bestOf: number;
  createdAt: string;
  result?: MatchResult;
}

export interface TournamentStats {
  totalTournaments: number;
  publishedTournaments: number;
  ongoingTournaments: number;
  completedTournaments: number;
  totalRegistrations: number;
  totalTeams: number;
  totalMatches: number;
}

export interface CreateTournamentRequest {
  name: string;
  gameType: string;
  description?: string;
  storeId: number;
  storeName: string;
  participationMode: ParticipationMode;
  registrationDeadline: string;
  startTime: string;
  endTime?: string;
  maxParticipants?: number;
  minTeamSize?: number;
  maxTeamSize?: number;
  prizePool?: number;
}

export interface IndividualRegistrationRequest {
  tournamentId: number;
  playerId: number;
  playerName: string;
}

export interface TeamMemberRequest {
  playerId: number;
  playerName: string;
}

export interface TeamRegistrationRequest {
  tournamentId: number;
  teamName: string;
  captainId: number;
  captainName: string;
  members: TeamMemberRequest[];
}

export interface RecordMatchResultRequest {
  winnerId: number;
  winnerType: string;
  winnerName?: string;
  loserId: number;
  loserType: string;
  loserName?: string;
  scoreWinner: number;
  scoreLoser: number;
  matchDetails?: string;
}

export const TOURNAMENT_STATUS_LABELS: Record<TournamentStatus, string> = {
  DRAFT: "草稿",
  PUBLISHED: "已发布",
  REGISTRATION_OPEN: "报名中",
  REGISTRATION_CLOSED: "报名截止",
  GROUPING: "抽签中",
  IN_PROGRESS: "进行中",
  COMPLETED: "已完成",
  CANCELLED: "已取消",
};

export const PARTICIPATION_MODE_LABELS: Record<ParticipationMode, string> = {
  INDIVIDUAL: "个人赛",
  TEAM: "团队赛",
  BOTH: "混合赛",
};

export const MATCH_STATUS_LABELS: Record<MatchStatus, string> = {
  SCHEDULED: "待开始",
  IN_PROGRESS: "进行中",
  COMPLETED: "已结束",
  CANCELLED: "已取消",
};
