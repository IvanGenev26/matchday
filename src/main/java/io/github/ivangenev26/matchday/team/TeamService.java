package io.github.ivangenev26.matchday.team;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.common.NotFoundException;
import io.github.ivangenev26.matchday.league.LeagueService;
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
    private final LeagueService leagueService;

    public TeamService(LeagueService leagueService) {
        this.leagueService = leagueService;
        teams.put(1L, new TeamResponse(1L, "Arsenal FC", "Arsenal", "ARS", "London", 1L));
        teams.put(2L, new TeamResponse(2L, "Liverpool FC", "Liverpool", "LIV", "Liverpool", 1L));
        teams.put(3L, new TeamResponse(3L, "Manchester United", "Man United", "MUN", "Manchester", 1L));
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

    public List<TeamResponse> findByLeague(Long leagueId) {
        leagueService.findById(leagueId);
        List<TeamResponse> found = new ArrayList<>();

        for(TeamResponse t : teams.values()) {
            if(t.leagueId().equals(leagueId)) {
                found.add(t);
            }
        }
        return found;
    }

    public boolean hasTeamsInLeague(Long leagueId) {
        for(TeamResponse t : teams.values()) {
            if (t.leagueId().equals(leagueId)) {
                return true;
            }
        }
        return false;
    }

    public TeamResponse update(Long id, CreateTeamRequest request) {
        findById(id);
        leagueService.findById(request.leagueId());
        for(TeamResponse existing : teams.values()) {
            if(existing.name().equalsIgnoreCase(request.name()) && !existing.id().equals(id)) {
                throw new ConflictException("Team name " + request.name() + " already exists");
            }
        }
        TeamResponse updated = new TeamResponse(id, request.name(), request.shortName(), request.code(), request.city(), request.leagueId());
        teams.put(id, updated);
        return updated;
    }

    public TeamResponse create(CreateTeamRequest request) {
        leagueService.findById(request.leagueId());
        for (TeamResponse existing: teams.values()) {
            if (existing.name().equalsIgnoreCase(request.name())) {
                throw new ConflictException("Team name " + request.name() + " already exists");
            }
        }
        Long id = nextId.incrementAndGet();
        TeamResponse team = new TeamResponse(id, request.name(), request.shortName(), request.code(), request.city(), request.leagueId());
        teams.put(id, team);
        return team;
    }

    public void delete(Long id) {
        findById(id);
        teams.remove(id);
    }
}
