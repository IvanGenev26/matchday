package io.github.ivangenev26.matchday.league;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.common.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LeagueService {
    private final LeagueRepository repository;

    public LeagueService(LeagueRepository repository) {
        this.repository = repository;
    }

    private League findEntity(Long id) {
        League league = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("League id " + id + " not found"));
        return league;
    }

    private LeagueResponse toResponse(League league) {
        return new LeagueResponse(league.getId(), league.getName(), league.getCode(), league.getCountry());
    }

    public LeagueResponse findById(Long id) {
        return toResponse(findEntity(id));
    }

    public List<LeagueResponse> findAll() {
        List<LeagueResponse> leagues = new ArrayList<>();

        for (League l : repository.findAll()){
            leagues.add(toResponse(l));
        }

        return leagues;
    }

    public List<LeagueResponse> findByCountry(String country) {
        List<LeagueResponse> leaguesByCountry = new ArrayList<>();

        for (League l : repository.findByCountryIgnoreCase(country)) {
            leaguesByCountry.add(toResponse(l));
        }
        return leaguesByCountry;
    }

    public LeagueResponse create(CreateLeagueRequest request) {
        if (repository.existsByNameIgnoreCase(request.name())) {
            throw new ConflictException("League name " + request.name() + " already exists");
        }

        League league = new League(request.name(), request.country(), request.code());
        League saved = repository.save(league);
        return toResponse(saved);
    }

    public LeagueResponse update(Long id, CreateLeagueRequest request) {
        League league = findEntity(id);

        if(repository.existsByNameIgnoreCaseAndIdNot(request.name(), id)){
            throw new ConflictException("League name " + request.name() + " already exists");
        }
        league.setName(request.name());
        league.setCountry(request.country());
        league.setCode(request.code());

        League saved = repository.save(league);
        return toResponse(saved);
    }

    public void delete(Long id) {
        findEntity(id);
        repository.deleteById(id);
    }

}
