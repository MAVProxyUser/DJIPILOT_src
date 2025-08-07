package com.google.android.exoplayer.upstream.cache;

import java.util.Comparator;
import java.util.TreeSet;

public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor, Comparator {
    private long currentSize;
    private final TreeSet leastRecentlyUsed;
    private final long maxBytes;

    public LeastRecentlyUsedCacheEvictor(long v) {
    }

    public int compare(CacheSpan cacheSpan0, CacheSpan cacheSpan1) {
        if(cacheSpan0.lastAccessTimestamp - cacheSpan1.lastAccessTimestamp == 0L) {
            return cacheSpan0.compareTo(cacheSpan1);
        }
        return cacheSpan0.lastAccessTimestamp >= cacheSpan1.lastAccessTimestamp ? 1 : -1;
    }

    @Override
    public int compare(Object object0, Object object1) {
    }

    private void evictCache(Cache cache0, long v) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache$Listener
    public void onSpanAdded(Cache cache0, CacheSpan cacheSpan0) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache$Listener
    public void onSpanRemoved(Cache cache0, CacheSpan cacheSpan0) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache$Listener
    public void onSpanTouched(Cache cache0, CacheSpan cacheSpan0, CacheSpan cacheSpan1) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.CacheEvictor
    public void onStartFile(Cache cache0, String s, long v, long v1) {
        this.evictCache(cache0, v1);
    }
}

