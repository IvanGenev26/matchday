package io.github.ivangenev26.matchday.match;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {
    List<Match> findByHomeTeamShortNameIgnoreCaseOrAwayTeamShortNameIgnoreCase(String home, String away);
}
