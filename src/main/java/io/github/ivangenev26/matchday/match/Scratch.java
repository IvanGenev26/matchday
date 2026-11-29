package io.github.ivangenev26.matchday.match;

public class Scratch {
    public static void main (String[] args) {
        ScoreFormatter formatter = new SimpleScoreFormatter();
        MatchService matchService = new MatchService(formatter);

        System.out.println(matchService.describe("Arsenal", "Chelsea", 2, 1));
    }
}

