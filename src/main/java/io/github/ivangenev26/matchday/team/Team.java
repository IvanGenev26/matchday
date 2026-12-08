package io.github.ivangenev26.matchday.team;

import io.github.ivangenev26.matchday.league.League;
import jakarta.persistence.*;

@Entity
@Table(name = "teams")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String shortName;

    @Column(nullable = false, length = 3)
    private String code;

    @Column(nullable = false)
    private String city;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "league_id")
    private League league;

    protected Team() {}

    public Team(String name, String shortName, String code, String city, League league) {
        this.name = name;
        this.shortName = shortName;
        this.code = code;
        this.city = city;
        this.league = league;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getShortName() {
        return shortName;
    }

    public String getCode() {
        return code;
    }

    public String getCity() {
        return city;
    }

    public League getLeague() {
        return league;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setLeague(League league) {
        this.league = league;
    }
}
