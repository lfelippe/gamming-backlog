package com.backlog.gamming.repository;

import com.backlog.gamming.domain.Game;
import com.backlog.gamming.domain.GameStatus;
import com.backlog.gamming.domain.Platform;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class GameRepositoryTest {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private PlatformRepository platformRepository;

    private Platform pc;

    @BeforeEach
    void setUp() {
        pc = platformRepository.findBySlug("pc").orElseThrow();
        gameRepository.deleteAll();
        Game g1 = Game.builder().title("Half-Life").status(GameStatus.BACKLOG).platform(pc).owned(true).build();
        Game g2 = Game.builder().title("Halo").status(GameStatus.COMPLETED).platform(pc).owned(false).build();
        gameRepository.saveAll(List.of(g1, g2));
    }

    @Test
    void search_by_text_and_status_and_platform() {
        List<Game> r1 = gameRepository.search("half", GameStatus.BACKLOG, pc.getId());
        assertEquals(1, r1.size());
        assertEquals("Half-Life", r1.get(0).getTitle());

        List<Game> r2 = gameRepository.search(null, GameStatus.COMPLETED, pc.getId());
        assertEquals(1, r2.size());
        assertEquals("Halo", r2.get(0).getTitle());

        List<Game> r3 = gameRepository.search("missing", null, pc.getId());
        assertTrue(r3.isEmpty());
    }
}