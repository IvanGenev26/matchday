package io.github.ivangenev26.matchday.match;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MatchService {
    private final ScoreFormatter formatter;

    public MatchService (@Qualifier("simpleScoreFormatter") ScoreFormatter formatter) {
        this.formatter = formatter;
    }

    public String describe(String homeName, String awayName, int homeGoals, int awayGoals) {
        return homeName + " " + formatter.format(homeGoals, awayGoals) +  " " + awayName;
    }
}
