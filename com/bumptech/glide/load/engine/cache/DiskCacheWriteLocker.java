package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;

final class DiskCacheWriteLocker {
    static class WriteLock {
        int bwy;
        final Lock lock;

        private WriteLock() {
        }

        WriteLock(com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.1 diskCacheWriteLocker$10) {
        }
    }

    static class WriteLockPool {
        private static final int bwz;
        private final Queue pool;

        private WriteLockPool() {
        }

        WriteLockPool(com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.1 diskCacheWriteLocker$10) {
        }

        WriteLock BW() {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WriteLock diskCacheWriteLocker$WriteLock0) {
            Queue queue0 = this.pool;
            synchronized(queue0) {
                if(this.pool.size() < 10) {
                    this.pool.offer(diskCacheWriteLocker$WriteLock0);
                }
                return;
            }
        }
    }

    private final Map bww;
    private final WriteLockPool bwx;

    void Wwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
    }

    class com.bumptech.glide.load.engine.cache.DiskCacheWriteLocker.1 {
    }

}

