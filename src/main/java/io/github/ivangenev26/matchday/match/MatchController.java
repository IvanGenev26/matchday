package io.github.ivangenev26.matchday.match;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MatchController {
    @GetMapping("/api/matches/{id}")
    public MatchResponse response(@PathVariable Long id) {
        return new MatchResponse(id, "Arsenal", "Chelsea", 3, 2);
    }
}
