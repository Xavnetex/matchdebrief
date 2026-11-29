package com.haktanyurur.matchdebrief.repo;

import com.haktanyurur.matchdebrief.entity.FootballMatch;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<FootballMatch, Long> {

    List<FootballMatch> findAllByOrderByPlayedOnDesc();

    List<FootballMatch> findByTeamIgnoreCase(String team);
}