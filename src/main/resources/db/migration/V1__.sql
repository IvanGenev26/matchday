CREATE TABLE leagues (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR NOT NULL UNIQUE,
    country VARCHAR NOT NULL,
    code VARCHAR(3) NOT NULL
);

CREATE TABLE teams (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR NOT NULL UNIQUE,
    short_name VARCHAR NOT NULL,
    code VARCHAR(3) NOT NULL,
    city VARCHAR NOT NULL,
    league_id BIGINT NOT NULL REFERENCES leagues (id)
);

CREATE TABLE matches (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    home_team_id BIGINT NOT NULL REFERENCES teams (id),
    away_team_id BIGINT NOT NULL REFERENCES teams (id),
    home_goals INT,
    away_goals INT,
    kickoff TIMESTAMPTZ NOT NULL,
    status VARCHAR NOT NULL,
    league_id BIGINT REFERENCES leagues(id) NOT NULL,
    CHECK ( home_team_id<>away_team_id ),
    CHECK (home_goals >= 0),
    CHECK ( away_goals >= 0 )
);

CREATE TABLE players (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR NOT NULL,
    position VARCHAR NOT NULL,
    team_id BIGINT REFERENCES teams(id),
    shirt_number INT,
    UNIQUE(team_id, shirt_number)
);

CREATE TABLE match_events (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    match_id BIGINT NOT NULL REFERENCES matches(id),
    team_id BIGINT NOT NULL REFERENCES teams(id),
    player_id BIGINT NOT NULL REFERENCES players(id),
    related_player_id BIGINT REFERENCES players(id),
    minute INT NOT NULL,
    event_type VARCHAR NOT NULL,
    CHECK ( minute >= 0 )
);

CREATE TABLE users (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR NOT NULL UNIQUE,
    email VARCHAR NOT NULL UNIQUE,
    password_hash VARCHAR NOT NULL,
    role VARCHAR NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE favourite_teams (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id),
    team_id BIGINT NOT NULL REFERENCES teams(id),
    UNIQUE (user_id, team_id)
);