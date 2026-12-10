package io.github.ivangenev26.matchday.match;

import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public record CreateMatchRequest(@NotNull Long homeId, @NotNull Long awayId, @NotNull Long leagueId, @Min(0) Integer homeGoals, @Min(0) Integer awayGoals,
                                 @NotNull OffsetDateTime kickoff, @NotNull MatchStatus status) {
}
