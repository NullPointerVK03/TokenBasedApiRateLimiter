package com.nullPointerVK.tokenBucketBasedRateLimiter.resource;


import lombok.Data;

@Data
public class Bucket {
    private static int capacity = 10;
    private static int tokenCount = 5;

    //    three tokens per second
    private static int refillRate = 3;
    private static long lastRefillTime = System.nanoTime();

    private Bucket() {
    }


    public static void refillBucket() {
        long currentTime = System.nanoTime();
        long secondsPassed = (currentTime - lastRefillTime) / 1000000000L;
        int tokenToAdd = (int) secondsPassed * refillRate;
        tokenCount = Math.min(capacity, tokenCount + tokenToAdd);
        lastRefillTime = currentTime;
    }

    public static synchronized boolean tryConsume() {
//        lazy refill of tokens
//        triggers when a request to access resource arrives
        refillBucket();
        if (tokenCount > 0) {
            tokenCount--;
            return true;
        }
        return false;
    }
}
