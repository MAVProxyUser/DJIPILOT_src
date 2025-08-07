package com.google.android.exoplayer.upstream.cache;

import android.os.ConditionVariable;
import com.google.android.exoplayer.util.Assertions;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.NavigableSet;
import java.util.Set;

public final class SimpleCache implements Cache {
    private final File cacheDir;
    private final HashMap cachedSpans;
    private final CacheEvictor evictor;
    private final HashMap listeners;
    private final HashMap lockedSpans;
    private long totalSpace;

    public SimpleCache(File file0, CacheEvictor cacheEvictor0) {

        class com.google.android.exoplayer.upstream.cache.SimpleCache.1 extends Thread {
            final ConditionVariable val$conditionVariable;

            com.google.android.exoplayer.upstream.cache.SimpleCache.1(SimpleCache simpleCache0, ConditionVariable conditionVariable0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static void access$000(SimpleCache simpleCache0) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public NavigableSet addListener(String s, Listener cache$Listener0) {
    }

    private void addSpan(CacheSpan cacheSpan0) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public void commitFile(File file0) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public long getCacheSpace() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.totalSpace;
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public NavigableSet getCachedSpans(String s) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public Set getKeys() {
    }

    private CacheSpan getSpan(CacheSpan cacheSpan0) {
    }

    private void initialize() {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public boolean isCached(String s, long v, long v1) {
    }

    private void notifySpanAdded(CacheSpan cacheSpan0) {
        ArrayList arrayList0 = (ArrayList)this.listeners.get(cacheSpan0.key);
        if(arrayList0 != null) {
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                ((Listener)arrayList0.get(v)).onSpanAdded(this, cacheSpan0);
            }
        }
        this.evictor.onSpanAdded(this, cacheSpan0);
    }

    private void notifySpanRemoved(CacheSpan cacheSpan0) {
    }

    private void notifySpanTouched(CacheSpan cacheSpan0, CacheSpan cacheSpan1) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public void releaseHoleSpan(CacheSpan cacheSpan0) {
        synchronized(this) {
            Assertions.checkState(cacheSpan0 == this.lockedSpans.remove(cacheSpan0.key));
            this.notifyAll();
        }
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public void removeListener(String s, Listener cache$Listener0) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public void removeSpan(CacheSpan cacheSpan0) {
    }

    private void removeStaleSpans() {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public File startFile(String s, long v, long v1) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public CacheSpan startReadWrite(String s, long v) throws InterruptedException {
        CacheSpan cacheSpan1;
        synchronized(this) {
            CacheSpan cacheSpan0 = CacheSpan.createLookup(s, v);
            while(true) {
            label_2:
                cacheSpan1 = this.startReadWriteNonBlocking(cacheSpan0);
                if(cacheSpan1 == null) {
                    goto label_6;
                }
                break;
            }
        }
        return cacheSpan1;
        try {
        label_6:
            this.wait();
            goto label_2;
        }
        catch(Throwable throwable0) {
        }
        throw throwable0;
    }

    private CacheSpan startReadWriteNonBlocking(CacheSpan cacheSpan0) {
    }

    @Override  // com.google.android.exoplayer.upstream.cache.Cache
    public CacheSpan startReadWriteNonBlocking(String s, long v) {
    }
}

