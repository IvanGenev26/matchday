package io.github.ivangenev26.matchday.match;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class GoalLogListener {
    private static final Logger log = LoggerFactory.getLogger(GoalLogListener.class);

    @TransactionalEventListener
    public void onGoalScored(GoalScoredEvent event) {
        log.info("GOAL! Match {}, team {}, minute {}", event.matchId(), event.teamId(), event.minute());
    }
}
