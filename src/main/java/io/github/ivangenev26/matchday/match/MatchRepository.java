package io.github.ivangenev26.matchday.match;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {
    @EntityGraph(attributePaths = {"homeTeam", "awayTeam"})
    List<Match> findByHomeTeamShortNameIgnoreCaseOrAwayTeamShortNameIgnoreCase(String home, String away);

    @Query("select m from Match m join fetch m.homeTeam join fetch m.awayTeam")
    List<Match> findAllWithTeams();

    @EntityGraph(attributePaths = {"homeTeam", "awayTeam"})
    List<Match> findByLeagueIdAndStatus(Long leagueId, MatchStatus status);
}
