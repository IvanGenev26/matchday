package io.github.ivangenev26.matchday.league;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class LeagueController {
    private final LeagueService service;
    private final LeagueDeletionService deletionService;

    public LeagueController(LeagueService service, LeagueDeletionService deletionService) {
        this.service = service;
        this.deletionService = deletionService;
    }

    @GetMapping("/api/leagues/{id}")
    public LeagueResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/api/leagues")
    public List<LeagueResponse> findAll(@RequestParam(required = false) String country) {
        if (country == null) {
            return service.findAll();
        }
        return service.findByCountry(country);
    }

    @PostMapping("/api/leagues")
    public ResponseEntity<LeagueResponse> create(@Valid @RequestBody CreateLeagueRequest request) {
        LeagueResponse response = service.create(request);
        return ResponseEntity.created(URI.create("/api/leagues/" + response.id())).body(response);
    }

    @PutMapping("/api/leagues/{id}")
    public LeagueResponse updated(@PathVariable Long id, @Valid @RequestBody CreateLeagueRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/api/leagues/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deletionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
