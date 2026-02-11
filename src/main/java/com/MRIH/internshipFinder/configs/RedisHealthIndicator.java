package com.MRIH.internshipFinder.configs;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.stereotype.Component;

@Component
public class RedisHealthIndicator implements HealthIndicator {

    private final RedisConnectionFactory connectionFactory;

    public RedisHealthIndicator(RedisConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public Health health() {
        try {
            connectionFactory.getConnection().ping();
            return Health.up().withDetail("message", "Successfully connected to Redis").build();
        } catch (Exception e) {
            return Health.down(e).withDetail("error", "Redis connection failed").build();
        }
    }
}