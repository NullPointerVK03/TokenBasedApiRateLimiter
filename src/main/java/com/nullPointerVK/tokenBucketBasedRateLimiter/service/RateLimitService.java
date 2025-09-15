package com.nullPointerVK.tokenBucketBasedRateLimiter.service;

import com.nullPointerVK.tokenBucketBasedRateLimiter.resource.Bucket;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RateLimitService {

    public boolean isAllowedToAccess(){
        return Bucket.tryConsume();
    }
}
