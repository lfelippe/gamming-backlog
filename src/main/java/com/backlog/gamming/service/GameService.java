package com.backlog.gamming.service;

import com.backlog.gamming.domain.Game;
import com.backlog.gamming.domain.GameStatus;
import com.backlog.gamming.domain.Platform;
import com.backlog.gamming.exception.NotFoundException;
import com.backlog.gamming.repository.GameRepository;
import com.backlog.gamming.repository.PlatformRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class GameService {

    private final GameRepository gameRepository;
    private final PlatformRepository platformRepository;

    public GameService(GameRepository gameRepository, PlatformRepository platformRepository) {
        this.gameRepository = gameRepository;
        this.platformRepository = platformRepository;
    }

    public Game create(@Valid Game game, String platformSlug) {
        Platform platform = platformRepository.findBySlug(platformSlug)
                .orElseThrow(() -> new NotFoundException("Platform not found: " + platformSlug));
        game.setPlatform(platform);
        return gameRepository.save(game);
    }

    public Game update(Long id, @Valid Game update, String platformSlug) {
        Game current = get(id);
        if (platformSlug != null) {
            Platform platform = platformRepository.findBySlug(platformSlug)
                    .orElseThrow(() -> new NotFoundException("Platform not found: " + platformSlug));
            current.setPlatform(platform);
        }
        current.setTitle(update.getTitle());
        current.setStatus(update.getStatus());
        current.setOwned(update.isOwned());
        current.setStartedAt(update.getStartedAt());
        current.setFinishedAt(update.getFinishedAt());
        current.setRating(update.getRating());
        current.setNotes(update.getNotes());
        return gameRepository.save(current);
    }

    public Game get(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Game not found: " + id));
    }

    public void delete(Long id) {
        if (!gameRepository.existsById(id)) {
            throw new NotFoundException("Game not found: " + id);
        }
        gameRepository.deleteById(id);
    }

    public List<Game> search(String q, GameStatus status, String platformSlug) {
        Long platformId = null;
        if (platformSlug != null && !platformSlug.isBlank()) {
            platformId = platformRepository.findBySlug(platformSlug)
                    .map(Platform::getId)
                    .orElseThrow(() -> new NotFoundException("Platform not found: " + platformSlug));
        }
        return gameRepository.search(q, status, platformId);
    }
}

