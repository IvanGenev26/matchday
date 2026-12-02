package io.github.ivangenev26.matchday.team;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTeamRequest(@NotBlank String name, @NotBlank String shortName, @NotBlank String code, @NotBlank String city, @NotNull Long leagueId) {
}
