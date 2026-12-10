package io.github.ivangenev26.matchday.team;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {
    boolean existsByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
    List<Team> findByLeagueId(Long leagueId);
    boolean existsByLeagueId(Long leagueId);
}
