package com.backlog.gamming.service;

import com.backlog.gamming.domain.Game;
import com.backlog.gamming.domain.GameStatus;
import com.backlog.gamming.exception.NotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import(GameService.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class GameServiceTest {

    @Autowired
    private GameService gameService;

    @Test
    void create_and_fetch_game() {
        Game toCreate = Game.builder()
                .title("Half-Life")
                .status(GameStatus.BACKLOG)
                .owned(true)
                .build();

        Game saved = gameService.create(toCreate, "pc");
        assertNotNull(saved.getId());
        assertEquals("Half-Life", saved.getTitle());
        assertEquals("pc", saved.getPlatform().getSlug());
        assertNotNull(saved.getCreatedAt());
        assertNotNull(saved.getUpdatedAt());

        Game fetched = gameService.get(saved.getId());
        assertEquals(saved.getId(), fetched.getId());
    }

    @Test
    void update_game_fields() {
        Game toCreate = Game.builder()
                .title("Zelda")
                .status(GameStatus.BACKLOG)
                .owned(false)
                .build();
        Game saved = gameService.create(toCreate, "pc");

        Game update = Game.builder()
                .title("Zelda TOTK")
                .status(GameStatus.PLAYING)
                .owned(true)
                .startedAt(LocalDate.of(2025, 1, 1))
                .rating(9)
                .build();
        Game updated = gameService.update(saved.getId(), update, "pc");

        assertEquals("Zelda TOTK", updated.getTitle());
        assertEquals(GameStatus.PLAYING, updated.getStatus());
        assertTrue(updated.isOwned());
        assertEquals(9, updated.getRating());
    }

    @Test
    void create_with_unknown_platform_throws() {
        Game toCreate = Game.builder()
                .title("Unknown Platform Game")
                .status(GameStatus.BACKLOG)
                .owned(true)
                .build();
        assertThrows(NotFoundException.class, () -> gameService.create(toCreate, "non-existent"));
    }
}

