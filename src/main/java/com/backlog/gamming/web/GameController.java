package com.backlog.gamming.web;

import com.backlog.gamming.domain.Game;
import com.backlog.gamming.domain.GameStatus;
import com.backlog.gamming.service.GameService;
import com.backlog.gamming.web.dto.GameDtos;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<GameDtos.Response> list(
            @RequestParam(value = "q", required = false) String q,
            @RequestParam(value = "status", required = false) GameStatus status,
            @RequestParam(value = "platform", required = false) String platformSlug
    ) {
        return gameService.search(q, status, platformSlug).stream().map(GameDtos.Response::from).toList();
    }

    @GetMapping("/{id}")
    public GameDtos.Response get(@PathVariable Long id) {
        return GameDtos.Response.from(gameService.get(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameDtos.Response create(@RequestBody @Valid GameDtos.Create req) {
        Game game = Game.builder()
                .title(req.title())
                .status(req.status())
                .owned(req.owned())
                .startedAt(req.startedAt())
                .finishedAt(req.finishedAt())
                .rating(req.rating())
                .notes(req.notes())
                .build();
        return GameDtos.Response.from(gameService.create(game, req.platformSlug()));
    }

    @PutMapping("/{id}")
    public GameDtos.Response update(@PathVariable Long id, @RequestBody @Valid GameDtos.Update req) {
        Game update = Game.builder()
                .title(req.title())
                .status(req.status())
                .owned(req.owned())
                .startedAt(req.startedAt())
                .finishedAt(req.finishedAt())
                .rating(req.rating())
                .notes(req.notes())
                .build();
        return GameDtos.Response.from(gameService.update(id, update, req.platformSlug()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        gameService.delete(id);
    }
}

