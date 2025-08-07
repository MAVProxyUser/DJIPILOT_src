package com.google.android.exoplayer;

import com.google.android.exoplayer.upstream.Allocator;

public interface LoadControl {
    Allocator getAllocator();

    void register(Object arg1, int arg2);

    void trimAllocator();

    void unregister(Object arg1);

    boolean update(Object arg1, long arg2, long arg3, boolean arg4);
}

