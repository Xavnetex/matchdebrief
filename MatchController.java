package com.haktanyurur.matchdebrief.web;

import com.haktanyurur.matchdebrief.entity.FootballMatch;
import com.haktanyurur.matchdebrief.entity.Highlight;
import com.haktanyurur.matchdebrief.service.MatchService;
import com.haktanyurur.matchdebrief.service.TeamSummary;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MatchController {

    private final MatchService service;

    public MatchController(MatchService service) {
        this.service = service;
    }

    @GetMapping("/matches")
    public List<FootballMatch> all() {
        return service.findAll();
    }

    @GetMapping("/matches/{id}")
    public FootballMatch one(@PathVariable Long id) {
        return service.find(id);
    }

    @PostMapping("/matches")
    @ResponseStatus(HttpStatus.CREATED)
    public FootballMatch create(@Valid @RequestBody FootballMatch match) {
        return service.create(match);
    }

    @PostMapping("/matches/{id}/highlights")
    public FootballMatch addHighlight(@PathVariable Long id, @Valid @RequestBody Highlight highlight) {
        return service.addHighlight(id, highlight);
    }

    @GetMapping("/summary")
    public TeamSummary summary(@RequestParam String team) {
        return service.summary(team);
    }

    @DeleteMapping("/matches/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}