package io.github.ivangenev26.matchday.match;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ColonScoreFormatter implements ScoreFormatter{
    @Override
    public String format(int home, int away) {
        return home + " : " + away;
    }
}
