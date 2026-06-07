import { API_BASE_URL } from "../constants/app";
import type {
  OverviewResponse,
  Tournament,
  TournamentStats,
  Registration,
  Team,
  MatchGroup,
  Match,
  MatchResult,
  CreateTournamentRequest,
  IndividualRegistrationRequest,
  TeamRegistrationRequest,
  RecordMatchResultRequest,
} from "../types";

export async function fetchOverview(): Promise<OverviewResponse> {
  const response = await fetch(`${API_BASE_URL}/overview`, {
    headers: { Accept: "application/json" },
  });

  if (!response.ok) {
    throw new Error(`Overview request failed: ${response.status}`);
  }

  return response.json() as Promise<OverviewResponse>;
}

export async function fetchTournaments(): Promise<Tournament[]> {
  const response = await fetch(`${API_BASE_URL}/tournaments`, {
    headers: { Accept: "application/json" },
  });

  if (!response.ok) {
    throw new Error(`Tournaments request failed: ${response.status}`);
  }

  return response.json() as Promise<Tournament[]>;
}

export async function fetchTournamentStats(): Promise<TournamentStats> {
  const response = await fetch(`${API_BASE_URL}/tournaments/stats`, {
    headers: { Accept: "application/json" },
  });

  if (!response.ok) {
    throw new Error(`Tournament stats request failed: ${response.status}`);
  }

  return response.json() as Promise<TournamentStats>;
}

export async function fetchTournament(id: number): Promise<Tournament> {
  const response = await fetch(`${API_BASE_URL}/tournaments/${id}`, {
    headers: { Accept: "application/json" },
  });

  if (!response.ok) {
    throw new Error(`Tournament request failed: ${response.status}`);
  }

  return response.json() as Promise<Tournament>;
}

export async function createTournament(
  data: CreateTournamentRequest
): Promise<Tournament> {
  const response = await fetch(`${API_BASE_URL}/tournaments`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      Accept: "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    const error = await response.text();
    throw new Error(`Create tournament failed: ${error}`);
  }

  return response.json() as Promise<Tournament>;
}

export async function publishTournament(id: number): Promise<Tournament> {
  const response = await fetch(`${API_BASE_URL}/tournaments/${id}/publish`, {
    method: "POST",
    headers: { Accept: "application/json" },
  });

  if (!response.ok) {
    const error = await response.text();
    throw new Error(`Publish tournament failed: ${error}`);
  }

  return response.json() as Promise<Tournament>;
}

export async function fetchRegistrations(
  tournamentId: number
): Promise<Registration[]> {
  const response = await fetch(
    `${API_BASE_URL}/tournaments/${tournamentId}/registrations`,
    { headers: { Accept: "application/json" } }
  );

  if (!response.ok) {
    throw new Error(`Registrations request failed: ${response.status}`);
  }

  return response.json() as Promise<Registration[]>;
}

export async function fetchTeams(tournamentId: number): Promise<Team[]> {
  const response = await fetch(
    `${API_BASE_URL}/tournaments/${tournamentId}/teams`,
    { headers: { Accept: "application/json" } }
  );

  if (!response.ok) {
    throw new Error(`Teams request failed: ${response.status}`);
  }

  return response.json() as Promise<Team[]>;
}

export async function registerIndividual(
  data: IndividualRegistrationRequest
): Promise<Registration> {
  const response = await fetch(`${API_BASE_URL}/tournaments/register/individual`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      Accept: "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    const error = await response.text();
    throw new Error(`Individual registration failed: ${error}`);
  }

  return response.json() as Promise<Registration>;
}

export async function registerTeam(
  data: TeamRegistrationRequest
): Promise<Team> {
  const response = await fetch(`${API_BASE_URL}/tournaments/register/team`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      Accept: "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    const error = await response.text();
    throw new Error(`Team registration failed: ${error}`);
  }

  return response.json() as Promise<Team>;
}

export async function performRandomDraw(
  tournamentId: number
): Promise<MatchGroup[]> {
  const response = await fetch(
    `${API_BASE_URL}/tournaments/${tournamentId}/draw`,
    {
      method: "POST",
      headers: { Accept: "application/json" },
    }
  );

  if (!response.ok) {
    const error = await response.text();
    throw new Error(`Random draw failed: ${error}`);
  }

  return response.json() as Promise<MatchGroup[]>;
}

export async function fetchGroups(
  tournamentId: number
): Promise<MatchGroup[]> {
  const response = await fetch(
    `${API_BASE_URL}/tournaments/${tournamentId}/groups`,
    { headers: { Accept: "application/json" } }
  );

  if (!response.ok) {
    throw new Error(`Groups request failed: ${response.status}`);
  }

  return response.json() as Promise<MatchGroup[]>;
}

export async function fetchMatches(tournamentId: number): Promise<Match[]> {
  const response = await fetch(
    `${API_BASE_URL}/tournaments/${tournamentId}/matches`,
    { headers: { Accept: "application/json" } }
  );

  if (!response.ok) {
    throw new Error(`Matches request failed: ${response.status}`);
  }

  return response.json() as Promise<Match[]>;
}

export async function recordMatchResult(
  matchId: number,
  data: RecordMatchResultRequest
): Promise<MatchResult> {
  const response = await fetch(
    `${API_BASE_URL}/tournaments/matches/${matchId}/result`,
    {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Accept: "application/json",
      },
      body: JSON.stringify(data),
    }
  );

  if (!response.ok) {
    const error = await response.text();
    throw new Error(`Record match result failed: ${error}`);
  }

  return response.json() as Promise<MatchResult>;
}

