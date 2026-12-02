package io.github.ivangenev26.matchday.league;

import jakarta.validation.constraints.NotBlank;

public record CreateLeagueRequest(@NotBlank String name, @NotBlank String code, @NotBlank String country) {
}
