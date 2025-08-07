package com.google.android.exoplayer.upstream.cache;

import java.io.File;
import java.util.NavigableSet;
import java.util.Set;

public interface Cache {
    public interface Listener {
        void onSpanAdded(Cache arg1, CacheSpan arg2);

        void onSpanRemoved(Cache arg1, CacheSpan arg2);

        void onSpanTouched(Cache arg1, CacheSpan arg2, CacheSpan arg3);
    }

    NavigableSet addListener(String arg1, Listener arg2);

    void commitFile(File arg1);

    long getCacheSpace();

    NavigableSet getCachedSpans(String arg1);

    Set getKeys();

    boolean isCached(String arg1, long arg2, long arg3);

    void releaseHoleSpan(CacheSpan arg1);

    void removeListener(String arg1, Listener arg2);

    void removeSpan(CacheSpan arg1);

    File startFile(String arg1, long arg2, long arg3);

    CacheSpan startReadWrite(String arg1, long arg2) throws InterruptedException;

    CacheSpan startReadWriteNonBlocking(String arg1, long arg2);
}

