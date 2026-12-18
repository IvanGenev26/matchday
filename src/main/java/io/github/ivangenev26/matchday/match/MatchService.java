package io.github.ivangenev26.matchday.match;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.common.NotFoundException;
import io.github.ivangenev26.matchday.league.League;
import io.github.ivangenev26.matchday.league.LeagueService;
import io.github.ivangenev26.matchday.team.Team;
import io.github.ivangenev26.matchday.team.TeamService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class MatchService {
    private final MatchRepository repository;
    private final TeamService teamService;
    private final LeagueService leagueService;
    private final ApplicationEventPublisher events;

    public MatchService(MatchRepository repository, TeamService teamService, LeagueService leagueService, ApplicationEventPublisher events) {
        this.repository = repository;
        this.teamService = teamService;
        this.leagueService = leagueService;
        this.events = events;
    }

    private Match findEntity(Long id) {
        Match match = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Match id " + id + " not found"));
        return match;
    }

    private MatchResponse toResponse(Match match) {
        return new MatchResponse(match.getId(), match.getHomeTeam().getId(), match.getHomeTeam().getName(), match.getAwayTeam().getId(),
                                match.getAwayTeam().getName(), match.getHomeGoals(), match.getAwayGoals(), match.getKickoff(), match.getStatus(), match.getLeague().getId());
    }

    public MatchResponse findById(Long id) {
        return toResponse(findEntity(id));
    }

    public List<MatchResponse> findAll(String team) {
        if (team == null) {
            return repository.findAllWithTeams().stream()
                    .map(this::toResponse)
                    .toList();
        }
        return findByTeam(team);
    }

    public List<MatchResponse> findByTeam(String team) {
        List<MatchResponse> matchesForTeam = new ArrayList<>();

        for (Match m : repository.findByHomeTeamShortNameIgnoreCaseOrAwayTeamShortNameIgnoreCase(team, team)) {
            matchesForTeam.add(toResponse(m));
        }
        return matchesForTeam;
    }

    @Transactional
    public MatchResponse recordGoal(Long matchId, RecordGoalRequest request) {
        Match match = findEntity(matchId);
        match.recordGoal(request.teamId(), request.minute());
        events.publishEvent(new GoalScoredEvent(matchId, request.teamId(), request.minute()));
        return toResponse(match);
    }

    @Transactional
    public MatchResponse create(CreateMatchRequest request) {
        if (request.homeId().equals(request.awayId())) {
            throw new ConflictException("Teams cannot be the same");
        }

        Team home = teamService.findEntity(request.homeId());
        Team away = teamService.findEntity(request.awayId());

        League league = leagueService.findEntity(request.leagueId());

        Match match = new Match(home, away, request.homeGoals(), request.awayGoals(), request.kickoff(), request.status(), league);
        Match saved = repository.save(match);
        return toResponse(saved);

    }

    @Transactional
    public MatchResponse update(Long id, CreateMatchRequest request) {
        Match match = findEntity(id);

        if (request.homeId().equals(request.awayId())) {
            throw new ConflictException("Teams cannot be the same");
        }

        Team home = teamService.findEntity(request.homeId());
        Team away = teamService.findEntity(request.awayId());

        League league = leagueService.findEntity(request.leagueId());

        match.setHomeTeam(home);
        match.setAwayTeam(away);
        match.setHomeGoals(request.homeGoals());
        match.setAwayGoals(request.awayGoals());
        match.setKickoff(request.kickoff());
        match.setStatus(request.status());
        match.setLeague(league);

        Match saved = repository.save(match);
        return toResponse(saved);
    }

    @Transactional
    public void delete(Long id) {
        findEntity(id);
        repository.deleteById(id);
    }
}
