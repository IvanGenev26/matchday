package io.github.ivangenev26.matchday.match;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {
    private final MatchService service;

    public MatchController(MatchService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public MatchResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<MatchResponse> create(@Valid @RequestBody CreateMatchRequest request) {
        MatchResponse created = service.create(request);
        return ResponseEntity.created(URI.create("/api/matches/" + created.id())).body(created);
    }

    @PostMapping("/{id}/goals")
    public MatchResponse recordGoal(@PathVariable Long id, @Valid @RequestBody RecordGoalRequest request) {
        return service.recordGoal(id, request);
    }

    @GetMapping
    public List<MatchResponse> findAll(@RequestParam(required = false) String team) {
        if (team == null) {
            return service.findAll();
        }
        return service.findByTeam(team);
    }

    @PutMapping("/{id}")
    public MatchResponse updated(@PathVariable Long id, @Valid @RequestBody CreateMatchRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleted(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
