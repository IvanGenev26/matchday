package io.github.ivangenev26.matchday.team;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.common.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TeamService {
    private final Map<Long, TeamResponse> teams = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(3);

    public TeamService() {
        teams.put(1L, new TeamResponse(1L, "Arsenal FC", "Arsenal", "ARS", "London"));
        teams.put(2L, new TeamResponse(2L, "Liverpool FC", "Liverpool", "LIV", "Liverpool"));
        teams.put(3L, new TeamResponse(3L, "Manchester United", "Man United", "MUN", "Manchester"));
    }

    public TeamResponse findById(Long id) {
        TeamResponse team = teams.get(id);
        if (team == null) {
            throw new NotFoundException("Team id " + id + " not found");
        }
        return team;
    }

    public List<TeamResponse> findAll() {
        return new ArrayList<>(teams.values());
    }

    public TeamResponse update(Long id, CreateTeamRequest request) {
        findById(id);
        for(TeamResponse existing : teams.values()) {
            if(existing.name().equalsIgnoreCase(request.name()) && !existing.id().equals(id)) {
                throw new ConflictException("Team name " + request.name() + " already exists");
            }
        }
        TeamResponse updated = new TeamResponse(id, request.name(), request.shortName(), request.code(), request.city());
        teams.put(id, updated);
        return updated;
    }

    public TeamResponse create(CreateTeamRequest request) {
        for (TeamResponse existing: teams.values()) {
            if (existing.name().equalsIgnoreCase(request.name())) {
                throw new ConflictException("Team name " + request.name() + " already exists");
            }
        }
        Long id = nextId.incrementAndGet();
        TeamResponse team = new TeamResponse(id, request.name(), request.shortName(), request.code(), request.city());
        teams.put(id, team);
        return team;
    }

    public void delete(Long id) {
        findById(id);
        teams.remove(id);
    }
}
