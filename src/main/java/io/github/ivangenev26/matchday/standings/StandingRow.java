package io.github.ivangenev26.matchday.standings;

public record StandingRow(Long teamId, String teamName, int played, int wins,
                          int draws, int losses, int goalsFor,
                          int goalsAgainst, int goalDifference, int points) {
}
