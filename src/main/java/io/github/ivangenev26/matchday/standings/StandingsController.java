package io.github.ivangenev26.matchday.standings;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StandingsController {
    private final StandingsService service;

    public StandingsController(StandingsService service) {
        this.service = service;
    }

    @GetMapping("/api/leagues/{leagueId}/standings")
    public List<StandingRow> getStandings(@PathVariable Long leagueId){
        return service.getStandings(leagueId);
    }
}
