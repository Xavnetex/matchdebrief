package com.haktanyurur.matchdebrief.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "matches")
public class FootballMatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 60)
    private String team;

    @NotBlank @Size(max = 60)
    private String opponent;

    @Min(0)
    private int goalsFor;

    @Min(0)
    private int goalsAgainst;

    @NotNull @PastOrPresent
    private LocalDate playedOn;

    @NotNull
    @Enumerated(EnumType.STRING)
    private MatchType type;

    @Size(max = 1000)
    private String tacticNote;

    @Size(max = 1000)
    private String performanceNote;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "highlights", joinColumns = @JoinColumn(name = "match_id"))
    private List<Highlight> highlights = new ArrayList<>();

    protected FootballMatch() {
    }

    public FootballMatch(String team, String opponent, int goalsFor, int goalsAgainst,
                         LocalDate playedOn, MatchType type, String tacticNote, String performanceNote) {
        this.team = team;
        this.opponent = opponent;
        this.goalsFor = goalsFor;
        this.goalsAgainst = goalsAgainst;
        this.playedOn = playedOn;
        this.type = type;
        this.tacticNote = tacticNote;
        this.performanceNote = performanceNote;
    }

    /** G: galibiyet, B: beraberlik, M: mağlubiyet. Tabloda saklanmaz, skordan hesaplanır. */
    public String getResult() {
        if (goalsFor > goalsAgainst) return "G";
        return goalsFor == goalsAgainst ? "B" : "M";
    }

    public Long getId() { return id; }
    public String getTeam() { return team; }
    public String getOpponent() { return opponent; }
    public int getGoalsFor() { return goalsFor; }
    public int getGoalsAgainst() { return goalsAgainst; }
    public LocalDate getPlayedOn() { return playedOn; }
    public MatchType getType() { return type; }
    public String getTacticNote() { return tacticNote; }
    public String getPerformanceNote() { return performanceNote; }
    public List<Highlight> getHighlights() { return highlights; }
}