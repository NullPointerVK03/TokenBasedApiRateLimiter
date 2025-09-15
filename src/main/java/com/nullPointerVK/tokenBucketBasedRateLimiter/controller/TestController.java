package com.nullPointerVK.tokenBucketBasedRateLimiter.controller;

import com.nullPointerVK.tokenBucketBasedRateLimiter.service.RateLimitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {
    private final RateLimitService rateLimitservice;

    @GetMapping("/try-access")
    public ResponseEntity<String> tryToAccessViaRateLimiterService() {
        if (rateLimitservice.isAllowedToAccess())
            return new ResponseEntity<>("Access granted", HttpStatus.OK);
        return new ResponseEntity<>("Too many request try again after some time.", HttpStatus.TOO_MANY_REQUESTS);

    }
}
