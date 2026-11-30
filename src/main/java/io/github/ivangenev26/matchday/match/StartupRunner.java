package io.github.ivangenev26.matchday.match;

import io.github.ivangenev26.matchday.common.FootballApiProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);
    private final FootballApiProperties properties;
    private final MatchService service;

    public StartupRunner(MatchService service, FootballApiProperties properties) {
        this.service = service;
        this.properties = properties;
    }

    @Override
    public void run(String... args) {
        log.info("Result: {}", service.describe("Arsenal", "Chelsea", 2, 1));
        log.info("Football API base URL: {}", properties.baseUrl());
        log.debug("Debugging");
    }
}
