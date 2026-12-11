package io.github.ivangenev26.matchday.match;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record RecordGoalRequest(@NotNull Long teamId, @NotNull @Min(0) Integer minute) {
}
