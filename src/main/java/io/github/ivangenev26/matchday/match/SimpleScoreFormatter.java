package io.github.ivangenev26.matchday.match;

import org.springframework.stereotype.Component;

@Component
public class SimpleScoreFormatter implements ScoreFormatter{
    @Override
    public String format(int home, int away) {
        return home + " - " + away;
    }
}
