package io.github.ivangenev26.matchday.match;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MatchController {
    private final MatchService service;

    public MatchController(MatchService service) {
        this.service = service;
    }

    @GetMapping("/api/matches/{id}")
    public MatchResponse response(@PathVariable Long id) {
        return service.findById(id);
    }
}
