package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.IOException;

public class DiskLruCacheWrapper implements DiskCache {
    private static final String TAG;
    private static final int bwD;
    private static final int bwE;
    private static DiskLruCacheWrapper bwF;
    private final DiskCacheWriteLocker bwG;
    private final SafeKeyGenerator bwH;
    private DiskLruCache bwI;
    private final File directory;
    private final int maxSize;

    static {
    }

    protected DiskLruCacheWrapper(File file0, int v) {
    }

    private DiskLruCache BY() throws IOException {
    }

    private void BZ() {
    }

    @Override  // com.bumptech.glide.load.engine.cache.DiskCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
    }

    @Override  // com.bumptech.glide.load.engine.cache.DiskCache
    public File Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0) {
    }

    public static DiskCache Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, int v) {
        DiskCache diskCache0;
        Class class0 = DiskLruCacheWrapper.class;
        synchronized(class0) {
            if(DiskLruCacheWrapper.bwF == null) {
                DiskLruCacheWrapper.bwF = new DiskLruCacheWrapper(file0, v);
            }
            diskCache0 = DiskLruCacheWrapper.bwF;
        }
        return diskCache0;
    }

    @Override  // com.bumptech.glide.load.engine.cache.DiskCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key key0, Writer diskCache$Writer0) {
    }

    @Override  // com.bumptech.glide.load.engine.cache.DiskCache
    public void clear() {
    }
}

