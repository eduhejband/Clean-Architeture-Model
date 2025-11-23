package com.example.demo.core.usecase.port;

import java.util.Optional;

public interface CacheClientPort {

    <T> Optional<T> get(String key, Class<T> type);

    <T> void put(String key, T value);

    void evict(String key);
}
