package com.backlog.gamming.service;

import com.backlog.gamming.domain.Platform;
import com.backlog.gamming.exception.NotFoundException;
import com.backlog.gamming.repository.PlatformRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PlatformService {

    private final PlatformRepository platformRepository;

    public PlatformService(PlatformRepository platformRepository) {
        this.platformRepository = platformRepository;
    }

    public Platform create(@Valid Platform platform) {
        return platformRepository.save(platform);
    }

    public List<Platform> findAll() {
        return platformRepository.findAll();
    }

    public Platform getBySlug(@NotBlank String slug) {
        return platformRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Platform not found: " + slug));
    }
}

