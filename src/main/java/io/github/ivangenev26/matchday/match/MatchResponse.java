package io.github.ivangenev26.matchday.match;

import java.time.OffsetDateTime;

public record MatchResponse(Long id, Long homeTeamId, String homeTeam, Long awayTeamId, String awayTeam,
                            Integer homeGoals, Integer awayGoals, OffsetDateTime kickoff, MatchStatus status, Long leagueId) {
}
