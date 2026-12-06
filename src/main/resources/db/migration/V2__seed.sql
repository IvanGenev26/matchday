INSERT INTO leagues (name, country, code) values ('Premier League', 'England', 'PL'), ('La Liga', 'Spain', 'PD'), ('Bundesliga', 'Germany', 'BL1');
INSERT INTO teams (name, short_name, code, city, league_id) VALUES ('Arsenal FC', 'Arsenal', 'ARS', 'London', (SELECT id FROM leagues WHERE code = 'PL')),
                                                                   ('Liverpool FC', 'Liverpool', 'LIV', 'Liverpool', (SELECT id FROM leagues WHERE code = 'PL')),
                                                                   ('Manchester United', 'Man United', 'MUN', 'Manchester', (SELECT id FROM leagues WHERE code = 'PL')),
                                                                   ('Chelsea FC', 'Chelsea', 'CHE', 'London', (SELECT id FROM leagues WHERE code = 'PL')),
                                                                   ('Tottenham Hotspur', 'Tottenham', 'TOT', 'London', (SELECT id FROM leagues WHERE code = 'PL')),
                                                                   ('Manchester City', 'Man City', 'MCI', 'Manchester', (SELECT id FROM leagues WHERE code = 'PL'));