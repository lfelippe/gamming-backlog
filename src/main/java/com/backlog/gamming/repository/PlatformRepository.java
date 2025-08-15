package com.backlog.gamming.repository;

import com.backlog.gamming.domain.Platform;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlatformRepository extends JpaRepository<Platform, Long> {
    Optional<Platform> findBySlug(String slug);
}

