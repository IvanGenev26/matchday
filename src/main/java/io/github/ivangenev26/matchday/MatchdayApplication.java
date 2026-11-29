package io.github.ivangenev26.matchday;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class MatchdayApplication {

    public static void main(String[] args) {
        SpringApplication.run(MatchdayApplication.class, args);
    }

}
