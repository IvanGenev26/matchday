package io.github.ivangenev26.matchday.league;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.team.TeamRepository;
import org.springframework.stereotype.Service;

@Service
public class LeagueDeletionService {
    private final LeagueService leagueService;
    private final TeamRepository teamRepository;

    public LeagueDeletionService(LeagueService leagueService, TeamRepository teamRepository) {
        this.leagueService = leagueService;
        this.teamRepository = teamRepository;
    }

    public void delete(Long id) {
        leagueService.findById(id);
        if(teamRepository.existsByLeagueId(id)) {
            throw new ConflictException("League with id #" + id +  " contains team/s");
        }
        leagueService.delete(id);
    }
}
