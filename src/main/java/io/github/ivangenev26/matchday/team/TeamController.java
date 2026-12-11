package io.github.ivangenev26.matchday.team;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class TeamController {
    private final TeamService service;

    public TeamController(TeamService service) {
        this.service = service;
    }

    @GetMapping("/api/teams/{id}")
    public TeamResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/api/teams")
    public Page<TeamResponse> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }

    @GetMapping("/api/leagues/{leagueId}/teams")
    public List<TeamResponse> findByLeagueId(@PathVariable Long leagueId) {
        return service.findByLeague(leagueId);
    }

    @PostMapping("/api/teams")
    public ResponseEntity<TeamResponse> create(@Valid @RequestBody CreateTeamRequest request) {
        TeamResponse created = service.create(request);
        return ResponseEntity.created(URI.create("/api/teams/" + created.id())).body(created);
    }

    @PutMapping("/api/teams/{id}")
    public TeamResponse updated(@PathVariable Long id, @Valid @RequestBody CreateTeamRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/api/teams/{id}")
    public ResponseEntity<Void> deleted(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
