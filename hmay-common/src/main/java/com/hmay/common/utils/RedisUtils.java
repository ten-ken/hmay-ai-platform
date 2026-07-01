package com.hmay.common.utils;
import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Component
public class RedisUtils {
    private final Map<String, CacheEntry> store = new ConcurrentHashMap<>();

    public void set(String key, String value) { store.put(key, new CacheEntry(value, -1)); }
    public void set(String key, String value, long ttl, TimeUnit unit) {
        store.put(key, new CacheEntry(value, System.currentTimeMillis() + unit.toMillis(ttl)));
    }
    public String get(String key) {
        CacheEntry e = store.get(key);
        if (e == null) return null;
        if (e.expireAt > 0 && System.currentTimeMillis() > e.expireAt) { store.remove(key); return null; }
        return e.value;
    }
    public void delete(String key) { store.remove(key); }
    public boolean hasKey(String key) { return store.containsKey(key); }

    private static class CacheEntry {
        final String value;
        final long expireAt;
        CacheEntry(String v, long exp) { this.value = v; this.expireAt = exp; }
    }
}