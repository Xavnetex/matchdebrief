package com.haktanyurur.matchdebrief.service;

import com.haktanyurur.matchdebrief.entity.FootballMatch;
import com.haktanyurur.matchdebrief.entity.Highlight;
import com.haktanyurur.matchdebrief.repo.MatchRepository;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MatchService {

    private final MatchRepository matches;

    public MatchService(MatchRepository matches) {
        this.matches = matches;
    }

    public List<FootballMatch> findAll() {
        return matches.findAllByOrderByPlayedOnDesc();
    }

    public FootballMatch find(Long id) {
        return matches.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Maç bulunamadı: " + id));
    }

    public FootballMatch create(FootballMatch r) {
        if (r.getTeam().trim().equalsIgnoreCase(r.getOpponent().trim())) {
            throw new IllegalArgumentException("Takım ile rakip aynı olamaz");
        }
        return matches.save(new FootballMatch(r.getTeam().trim(), r.getOpponent().trim(),
                r.getGoalsFor(), r.getGoalsAgainst(), r.getPlayedOn(), r.getType(),
                r.getTacticNote(), r.getPerformanceNote()));
    }

    @Transactional
    public FootballMatch addHighlight(Long id, Highlight highlight) {
        FootballMatch match = find(id);
        match.getHighlights().add(highlight);
        match.getHighlights().sort((a, b) -> Integer.compare(a.minuteNo(), b.minuteNo()));
        return match;
    }

    /** Puan: galibiyet 3, beraberlik 1. */
    public TeamSummary summary(String team) {
        List<FootballMatch> list = matches.findByTeamIgnoreCase(team.trim());
        int wins = (int) list.stream().filter(m -> m.getResult().equals("G")).count();
        int draws = (int) list.stream().filter(m -> m.getResult().equals("B")).count();
        return new TeamSummary(team.trim(), list.size(), wins, draws, list.size() - wins - draws,
                list.stream().mapToInt(FootballMatch::getGoalsFor).sum(),
                list.stream().mapToInt(FootballMatch::getGoalsAgainst).sum(),
                wins * 3 + draws);
    }

    public void delete(Long id) {
        matches.delete(find(id));
    }
}