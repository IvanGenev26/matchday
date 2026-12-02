package io.github.ivangenev26.matchday.league;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.team.TeamService;
import org.springframework.stereotype.Service;

@Service
public class LeagueDeletionService {
    private final LeagueService leagueService;
    private final TeamService teamService;

    public LeagueDeletionService(LeagueService leagueService, TeamService teamService) {
        this.leagueService = leagueService;
        this.teamService = teamService;
    }

    public void delete(Long id) {
        leagueService.findById(id);
        if(teamService.hasTeamsInLeague(id)) {
            throw new ConflictException("League with id #" + id +  " contains team/s");
        }
        leagueService.delete(id);
    }
}
