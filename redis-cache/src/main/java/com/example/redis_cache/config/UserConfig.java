package com.example.redis_cache.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import redis.clients.jedis.Jedis;

@Configuration
public class UserConfig {

    @Bean
    public Jedis jedis() {
        return new Jedis("127.0.0.1", 6379);
    }
}
