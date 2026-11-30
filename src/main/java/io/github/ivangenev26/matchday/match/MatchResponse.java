package io.github.ivangenev26.matchday.match;

public record MatchResponse(Long id, String home, String away, int homeGoals, int awayGoals) {
}
