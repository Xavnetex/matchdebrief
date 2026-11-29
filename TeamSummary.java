package com.haktanyurur.matchdebrief.service;

public record TeamSummary(String team, int played, int wins, int draws, int losses,
                          int goalsFor, int goalsAgainst, int points) {
}