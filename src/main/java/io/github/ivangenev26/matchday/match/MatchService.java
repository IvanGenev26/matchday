package io.github.ivangenev26.matchday.match;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MatchService {
    private final ScoreFormatter formatter;
    private final Map<Long, MatchResponse> matches = new HashMap<>();

    public MatchService (@Qualifier("simpleScoreFormatter") ScoreFormatter formatter) {
        this.formatter = formatter;
        matches.put(1L, new MatchResponse(1L, "Arsenal", "Chelsea", 3, 2));
        matches.put(2L, new MatchResponse(2L, "Liverpool", "Manchester United", 4, 0));
        matches.put(3L, new MatchResponse(3L, "Tottenham", "Manchester City", 2, 1));
    }

    public MatchResponse findById(Long id) {
        return matches.get(id);
    }

    public String describe(String homeName, String awayName, int homeGoals, int awayGoals) {
        return homeName + " " + formatter.format(homeGoals, awayGoals) +  " " + awayName;
    }
}
