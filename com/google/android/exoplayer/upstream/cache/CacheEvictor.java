package com.google.android.exoplayer.upstream.cache;

public interface CacheEvictor extends Listener {
    void onStartFile(Cache arg1, String arg2, long arg3, long arg4);
}

