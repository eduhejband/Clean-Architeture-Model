package com.example.demo.interfaceadapters.cache;

import com.example.demo.core.usecase.port.CacheClientPort;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CafinCacheAdapter implements CacheClientPort {

    private final Map<String, Object> localCache = new ConcurrentHashMap<>();

    @Override
    @SuppressWarnings("unchecked")
    public <T> Optional<T> get(String key, Class<T> type) {
        Object value = localCache.get(key);
        if (value == null) {
            return Optional.empty();
        }
        if (!type.isInstance(value)) {
            return Optional.empty();
        }
        return Optional.of((T) value);
    }

    @Override
    public <T> void put(String key, T value) {
        localCache.put(key, value);
    }

    @Override
    public void evict(String key) {
        localCache.remove(key);
    }
}
