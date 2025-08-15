package com.backlog.gamming.web;

import com.backlog.gamming.domain.Platform;
import com.backlog.gamming.service.PlatformService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platforms")
public class PlatformController {

    private final PlatformService platformService;

    public PlatformController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @GetMapping
    public List<Platform> list() {
        return platformService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Platform create(@RequestBody @Valid Platform platform) {
        return platformService.create(platform);
    }
}

