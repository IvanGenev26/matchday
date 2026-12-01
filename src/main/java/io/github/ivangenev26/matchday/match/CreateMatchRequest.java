package io.github.ivangenev26.matchday.match;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateMatchRequest(@NotBlank String home, @NotBlank String away, @NotNull @Min(0) Integer homeGoals, @NotNull @Min(0) Integer awayGoals) {
}
