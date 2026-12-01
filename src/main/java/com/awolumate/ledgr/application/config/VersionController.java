package com.awolumate.ledgr.application.config;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VersionController {

    private final String commit;

    public VersionController(@Value("${SOURCE_COMMIT:local}") String commit) {
        this.commit = commit;
    }

    @GetMapping("/version")
    public Map<String, String> version() {
        return Map.of("commit", commit);
    }
}