package io.github.ivangenev26.matchday.match;

import io.github.ivangenev26.matchday.common.ConflictException;
import io.github.ivangenev26.matchday.league.League;
import io.github.ivangenev26.matchday.team.Team;
import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "matches")
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "home_team_id")
    private Team homeTeam;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "away_team_id")
    private Team awayTeam;

    @Column
    private Integer homeGoals;

    @Column
    private Integer awayGoals;

    @Column(nullable = false)
    private OffsetDateTime kickoff;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MatchStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "league_id")
    private League league;

    protected Match() {}

    public Match(Team homeTeam, Team awayTeam, Integer homeGoals, Integer awayGoals, OffsetDateTime kickoff, MatchStatus status, League league) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
        this.kickoff = kickoff;
        this.status = status;
        this.league = league;
    }

    public Long getId() {
        return id;
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public Integer getHomeGoals() {
        return homeGoals;
    }

    public Integer getAwayGoals() {
        return awayGoals;
    }

    public OffsetDateTime getKickoff() {
        return kickoff;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public League getLeague() {
        return league;
    }

    public void setHomeTeam(Team homeTeam) {
        this.homeTeam = homeTeam;
    }

    public void setAwayTeam(Team awayTeam) {
        this.awayTeam = awayTeam;
    }

    public void setHomeGoals(Integer homeGoals) {
        this.homeGoals = homeGoals;
    }

    public void setAwayGoals(Integer awayGoals) {
        this.awayGoals = awayGoals;
    }

    public void setKickoff(OffsetDateTime kickoff) {
        this.kickoff = kickoff;
    }

    public void setStatus(MatchStatus status) {
        this.status = status;
    }

    public void setLeague(League league) {
        this.league = league;
    }

    public void recordGoal(Long teamId, int minute) {
        if(status != MatchStatus.LIVE) {
            throw new ConflictException("The match is not live");
        }
        if(!teamId.equals(getHomeTeam().getId()) && !teamId.equals(getAwayTeam().getId())) {
            throw new ConflictException("Team id is not valid");
        }
        if(teamId.equals(getHomeTeam().getId())) {
            homeGoals = (homeGoals == null ? 0 : homeGoals) + 1;
        }else {
            awayGoals = (awayGoals == null ? 0 : awayGoals) + 1;
        }
    }
}
