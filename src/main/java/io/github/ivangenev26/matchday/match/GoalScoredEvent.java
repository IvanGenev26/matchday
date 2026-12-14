package io.github.ivangenev26.matchday.match;

public record GoalScoredEvent(Long matchId, Long teamId, int minute) {
}
