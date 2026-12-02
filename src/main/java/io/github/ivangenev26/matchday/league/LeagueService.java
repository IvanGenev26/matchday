package io.github.ivangenev26.matchday.league;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.common.NotFoundException;
import io.github.ivangenev26.matchday.match.MatchResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class LeagueService {
    private final Map<Long, LeagueResponse> leagues = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(3);

    public LeagueService() {
        leagues.put(1L, new LeagueResponse(1L, "Premier League", "PL", "England"));
        leagues.put(2L, new LeagueResponse(2L, "La liga", "PD", "Spain"));
        leagues.put(3L, new LeagueResponse(3L, "Bundesliga", "BL1", "Germany"));
    }

    public LeagueResponse findById(Long id) {
        LeagueResponse league = leagues.get(id);
        if (league == null) {
            throw new NotFoundException("League with id " + id + " not found");
        }
        return league;
    }

    public List<LeagueResponse> findAll() {
        return new ArrayList<>(leagues.values());
    }

    public List<LeagueResponse> findByCountry(String country) {
        List<LeagueResponse> leaguesByCountry = new ArrayList<>();

        for (LeagueResponse l : leagues.values()) {
            if (l.country().equalsIgnoreCase(country)) {
                leaguesByCountry.add(l);
            }
        }
        return leaguesByCountry;
    }

    public LeagueResponse create(CreateLeagueRequest request) {
        for (LeagueResponse existing : leagues.values()) {
            if (existing.name().equalsIgnoreCase(request.name())) {
                throw new ConflictException("League name " + request.name() + " already exists");
            }
        }
        Long id = nextId.incrementAndGet();
        LeagueResponse league = new LeagueResponse(id, request.name(), request.code(), request.country());
        leagues.put(id, league);
        return league;
    }

    public LeagueResponse update(Long id, CreateLeagueRequest request) {
        findById(id);
        LeagueResponse updated = new LeagueResponse(id, request.name(), request.code(), request.country());
        leagues.put(id, updated);
        return updated;
    }

    public void delete(Long id) {
        findById(id);
        leagues.remove(id);
    }

}
