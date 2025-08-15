package com.backlog.gamming.web;

import com.backlog.gamming.domain.GameStatus;
import com.backlog.gamming.web.dto.GameDtos;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class GameControllerIT {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate rest;

    @Test
    void create_and_list_game() {
        String base = "http://localhost:" + port;
        GameDtos.Create create = new GameDtos.Create(
                "Celeste", "pc", GameStatus.BACKLOG, true, null, null, null, null
        );
        ResponseEntity<GameDtos.Response> created = rest.postForEntity(base + "/api/games", create, GameDtos.Response.class);
        assertEquals(HttpStatus.CREATED, created.getStatusCode());
        assertNotNull(created.getBody());
        assertEquals("Celeste", created.getBody().title());

        ResponseEntity<GameDtos.Response[]> listed = rest.getForEntity(base + "/api/games?q=cel&platform=pc&status=BACKLOG", GameDtos.Response[].class);
        assertEquals(HttpStatus.OK, listed.getStatusCode());
        assertNotNull(listed.getBody());
        assertTrue(listed.getBody().length >= 1);
    }
}