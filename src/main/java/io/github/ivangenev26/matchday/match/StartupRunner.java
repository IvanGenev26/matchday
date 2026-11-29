package io.github.ivangenev26.matchday.match;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
    private final MatchService service;

    public StartupRunner (MatchService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        System.out.println(service.describe("Arsenal", "Chelsea", 2, 1));
    }
}
