package io.github.ivangenev26.matchday.team;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.common.NotFoundException;
import io.github.ivangenev26.matchday.league.League;
import io.github.ivangenev26.matchday.league.LeagueService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TeamService {
    private final TeamRepository repository;
    private final LeagueService leagueService;

    public TeamService(TeamRepository repository, LeagueService leagueService) {
        this.repository = repository;
        this.leagueService = leagueService;
    }

    private Team findEntity(Long id) {
        Team team = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Team id " + id + " not found"));
        return team;
    }

    private TeamResponse toResponse(Team team) {
        return new TeamResponse(team.getId(), team.getName(), team.getShortName(), team.getCode(), team.getCity(), team.getLeague().getId());
    }

    public TeamResponse findById(Long id) {
        return toResponse(findEntity(id));
    }

    public List<TeamResponse> findAll() {
        List<TeamResponse> teams = new ArrayList<>();

        for (Team t : repository.findAll()) {
            teams.add(toResponse(t));
        }

        return teams;
    }

    public List<TeamResponse> findByLeague(Long leagueId) {
        leagueService.findById(leagueId);
        List<TeamResponse> found = new ArrayList<>();

        for(Team t : repository.findByLeagueId(leagueId)) {
            found.add(toResponse(t));
        }
        return found;
    }

    public TeamResponse update(Long id, CreateTeamRequest request) {
        Team team = findEntity(id);
        League league = leagueService.findEntity(request.leagueId());

        if(repository.existsByNameIgnoreCaseAndIdNot(request.name(), id)) {
            throw new ConflictException("Team name " + request.name() + " already exists");
        }
        team.setName(request.name());
        team.setShortName(request.shortName());
        team.setCode(request.code());
        team.setCity(request.city());
        team.setLeague(league);

        Team saved = repository.save(team);
        return toResponse(saved);
    }

    public TeamResponse create(CreateTeamRequest request) {
        League league = leagueService.findEntity(request.leagueId());

        if(repository.existsByNameIgnoreCase(request.name())) {
            throw new ConflictException("Team name " + request.name() + " already exists");
        }

        Team team = new Team(request.name(), request.shortName(), request.code(), request.city(), league);
        Team saved = repository.save(team);
        return toResponse(saved);
    }

    public void delete(Long id) {
        findEntity(id);
        repository.deleteById(id);
    }
}
