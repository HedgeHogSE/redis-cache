package com.example.redis_cache.service;

import org.springframework.stereotype.Service;
import redis.clients.jedis.Jedis;

@Service
public class UserService {

    private final Jedis redis;


    UserService(Jedis redis) {
        this.redis = redis;
    }

    public String getCachedUserData(int userId) {

        String data = redis.get(String.valueOf(userId));

        if (data != null) {
            System.out.println("Из кэша: " + "Данные пользователя " + userId + " из Redis");
            return data;
        }

        String dataFromDb = "Данные";

        redis.setex(String.valueOf(userId), 10, dataFromDb);

        System.out.println("Из БД: " + "Данные пользователя " + userId + " из Postgres");
        return dataFromDb;
    }
}
