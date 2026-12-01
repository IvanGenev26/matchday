package io.github.ivangenev26.matchday.match;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class MatchController {
    private final MatchService service;

    public MatchController(MatchService service) {
        this.service = service;
    }

    @GetMapping("/api/matches/{id}")
    public MatchResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/api/matches")
    public ResponseEntity<MatchResponse> create(@Valid @RequestBody CreateMatchRequest request) {
        MatchResponse created = service.create(request);
        return ResponseEntity.created(URI.create("/api/matches/" + created.id())).body(created);
    }
}
