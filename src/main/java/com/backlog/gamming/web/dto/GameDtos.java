package com.backlog.gamming.web.dto;

import com.backlog.gamming.domain.Game;
import com.backlog.gamming.domain.GameStatus;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.time.LocalDate;

public class GameDtos {

    public record Create(
            @NotBlank @Size(max = 200) String title,
            @NotBlank String platformSlug,
            @NotNull GameStatus status,
            boolean owned,
            LocalDate startedAt,
            LocalDate finishedAt,
            @Min(0) @Max(10) Integer rating,
            @Size(max = 2000) String notes
    ) {}

    public record Update(
            @NotBlank @Size(max = 200) String title,
            String platformSlug,
            @NotNull GameStatus status,
            boolean owned,
            LocalDate startedAt,
            LocalDate finishedAt,
            @Min(0) @Max(10) Integer rating,
            @Size(max = 2000) String notes
    ) {}

    public record Response(
            Long id,
            String title,
            String platform,
            String platformSlug,
            GameStatus status,
            boolean owned,
            LocalDate startedAt,
            LocalDate finishedAt,
            Integer rating,
            String notes,
            Instant createdAt,
            Instant updatedAt
    ) {
        public static Response from(Game g) {
            return new Response(
                    g.getId(),
                    g.getTitle(),
                    g.getPlatform().getName(),
                    g.getPlatform().getSlug(),
                    g.getStatus(),
                    g.isOwned(),
                    g.getStartedAt(),
                    g.getFinishedAt(),
                    g.getRating(),
                    g.getNotes(),
                    g.getCreatedAt(),
                    g.getUpdatedAt()
            );
        }
    }
}

