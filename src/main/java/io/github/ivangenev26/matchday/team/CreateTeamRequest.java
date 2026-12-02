package io.github.ivangenev26.matchday.team;

import jakarta.validation.constraints.NotBlank;

public record CreateTeamRequest(@NotBlank String name, @NotBlank String shortName, @NotBlank String code, @NotBlank String city) {
}
