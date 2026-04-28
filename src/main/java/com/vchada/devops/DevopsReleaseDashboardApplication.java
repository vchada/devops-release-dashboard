package com.vchada.devops;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class DevopsReleaseDashboardApplication {
    public static void main(String[] args) {
        SpringApplication.run(DevopsReleaseDashboardApplication.class, args);
    }
}

@RestController
@RequestMapping("/api/releases")
class ReleaseController {
    private final List<ReleaseRun> runs = new ArrayList<>(List.of(
            new ReleaseRun(UUID.randomUUID().toString(), "portfolio-site", "main", "SUCCESS", Instant.now())
    ));

    @GetMapping
    List<ReleaseRun> all() {
        return runs;
    }

    @PostMapping
    ReleaseRun add(@Valid @RequestBody ReleaseRequest request) {
        ReleaseRun run = new ReleaseRun(UUID.randomUUID().toString(), request.app(), request.branch(), request.status(), Instant.now());
        runs.add(run);
        return run;
    }

    @GetMapping("/summary")
    ReleaseSummary summary() {
        long failed = runs.stream().filter(run -> !"SUCCESS".equalsIgnoreCase(run.status())).count();
        return new ReleaseSummary(runs.size(), failed, runs.size() - failed);
    }

    record ReleaseRun(String id, String app, String branch, String status, Instant completedAt) {
    }

    record ReleaseRequest(@NotBlank String app, @NotBlank String branch, @NotBlank String status) {
    }

    record ReleaseSummary(long total, long failed, long successful) {
    }
}
