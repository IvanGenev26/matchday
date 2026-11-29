package io.github.ivangenev26.matchday.common;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "football.api")
public record FootballApiProperties(String baseUrl, String token) {

}
