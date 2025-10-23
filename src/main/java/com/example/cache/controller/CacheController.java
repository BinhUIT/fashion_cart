package com.example.cache.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.cache.model.CartData;
import com.example.cache.service.CacheService;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@RestController
@CrossOrigin("http://localhost:5173/")
public class CacheController {
    private final CacheService cacheService;
    public CacheController(CacheService cacheService) {
        this.cacheService = cacheService;
    }
    @GetMapping("/{userId}")
    public CartData getCart(@PathVariable int userId) {
        return cacheService.getCart(userId);
    }

    @PostMapping("/update")
    @RateLimiter(name="apiRateLimiter", fallbackMethod = "rateLimitFallBack")
    public CartData updateCart(@RequestBody CartData cartData) {
        return cacheService.updateCart(cartData);
    }

    @DeleteMapping("/{userId}")
    public void clearCart(@PathVariable int userId) {
        cacheService.clearCart(userId);
    }
    public CartData rateLimitFallBack() {
        System.out.println("Fall back");
        return null;
    }


}
