package io.github.ivangenev26.matchday.standings;

import io.github.ivangenev26.matchday.league.LeagueService;
import io.github.ivangenev26.matchday.match.Match;
import io.github.ivangenev26.matchday.match.MatchRepository;
import io.github.ivangenev26.matchday.match.MatchStatus;
import io.github.ivangenev26.matchday.team.Team;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class StandingsService {
    private final MatchRepository matches;
    private final LeagueService leagues;

    public StandingsService(MatchRepository matches, LeagueService leagues) {
        this.matches = matches;
        this.leagues = leagues;
    }

    public List<StandingRow> getStandings(Long leagueId) {
        leagues.findEntity(leagueId);

        List<Match> finishedMatches = matches.findByLeagueIdAndStatus(leagueId, MatchStatus.FINISHED);
        Map<Long, TeamStats> statsByTeamId = new LinkedHashMap<>();

        for(Match m : finishedMatches) {
            statsByTeamId.computeIfAbsent(m.getHomeTeam().getId(), id -> new TeamStats(id, m.getHomeTeam().getName())).addResult(m.getHomeGoals(), m.getAwayGoals());
            statsByTeamId.computeIfAbsent(m.getAwayTeam().getId(), id -> new TeamStats(id, m.getAwayTeam().getName())).addResult(m.getAwayGoals(), m.getHomeGoals());
        }

        return statsByTeamId.values().stream()
                .map(TeamStats::toRow)
                .sorted(Comparator.comparingInt(StandingRow::points)
                        .thenComparingInt(StandingRow::goalDifference)
                        .thenComparingInt(StandingRow::goalsFor)
                        .reversed())
                .toList();
    }

    private static class TeamStats {
        private final Long teamId;
        private final String teamName;
        private int played;
        private int wins;
        private int draws;
        private int losses;
        private int goalsFor;
        private int goalsAgainst;

        public TeamStats(Long teamId, String teamName) {
            this.teamId = teamId;
            this.teamName = teamName;
        }

        public void addResult(int scored, int conceded) {
            played++;
            goalsFor += scored;
            goalsAgainst += conceded;

            if(scored > conceded) {
                wins++;
            } else if (scored < conceded) {
                losses++;
            } else {
                draws++;
            }
        }

        public StandingRow toRow() {
            int goalDifference = goalsFor - goalsAgainst;
            int points = wins * 3 + draws;
            return new StandingRow(teamId, teamName, played, wins, draws, losses, goalsFor, goalsAgainst, goalDifference,points);
        }
    }
}
