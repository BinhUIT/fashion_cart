package com.example.cache.service;

import java.util.ArrayList;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.cache.model.CartData;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@Service
public class CacheService {
    @Cacheable(value="cart", key="#userId")
    public CartData getCart(int userId) {
        return new CartData( new ArrayList<>(), userId); 
    }
    @CachePut(value="cart", key="#cartData.userId") 
    
    public CartData updateCart(CartData cartData) {
        return cartData;
    }
    @CacheEvict(value="cart", key="#userId")
    public void clearCart(int userId) {

    }
    
}
