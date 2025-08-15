package com.backlog.gamming.repository;

import com.backlog.gamming.domain.Game;
import com.backlog.gamming.domain.GameStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {

    @Query("select g from Game g " +
            "where (:q is null or lower(g.title) like lower(concat('%', :q, '%'))) " +
            "and (:status is null or g.status = :status) " +
            "and (:platformId is null or g.platform.id = :platformId)")
    List<Game> search(
            @Param("q") String q,
            @Param("status") GameStatus status,
            @Param("platformId") Long platformId
    );
}

