package io.github.ivangenev26.matchday.match;

import io.github.ivangenev26.matchday.common.NotFoundException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MatchService {
    private final ScoreFormatter formatter;
    private final Map<Long, MatchResponse> matches = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(3);

    public MatchService (@Qualifier("simpleScoreFormatter") ScoreFormatter formatter) {
        this.formatter = formatter;
        matches.put(1L, new MatchResponse(1L, "Arsenal", "Chelsea", 3, 2));
        matches.put(2L, new MatchResponse(2L, "Liverpool", "Manchester United", 4, 0));
        matches.put(3L, new MatchResponse(3L, "Tottenham", "Manchester City", 2, 1));
    }

    public MatchResponse findById(Long id) {
        MatchResponse match = matches.get(id);
        if(match == null) {
            throw new NotFoundException("Match id " + id + " not found" );
        }
        return match;
    }

    public List<MatchResponse> findAll () {
        return new ArrayList<>(matches.values());
    }

    public List<MatchResponse> findByTeam(String team) {
        List<MatchResponse> matchesForTeam = new ArrayList<>();

        for (MatchResponse m : matches.values()) {
            if(m.home().equalsIgnoreCase(team) || m.away().equalsIgnoreCase(team)){
                matchesForTeam.add(m);
            }
        }
        return matchesForTeam;
    }

    public MatchResponse update (Long id, CreateMatchRequest request) {
        findById(id);
        MatchResponse updated = new MatchResponse(id, request.home(), request.away(), request.homeGoals(), request.awayGoals());
        matches.put(id, updated);
        return updated;
    }

    public void delete(Long id) {
        findById(id);
        matches.remove(id);
    }

    public String describe(String homeName, String awayName, int homeGoals, int awayGoals) {
        return homeName + " " + formatter.format(homeGoals, awayGoals) +  " " + awayName;
    }

    public MatchResponse create (CreateMatchRequest request) {
        long id = nextId.incrementAndGet();
        MatchResponse response = new MatchResponse(id, request.home(), request.away(), request.homeGoals(), request.awayGoals());
        matches.put(id, response);
        return response;
    }
}
