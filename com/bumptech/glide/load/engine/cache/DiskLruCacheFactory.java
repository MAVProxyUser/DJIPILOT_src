package com.bumptech.glide.load.engine.cache;

import java.io.File;

public class DiskLruCacheFactory implements Factory {
    public interface CacheDirectoryGetter {
        File BX();
    }

    private final CacheDirectoryGetter bwA;
    private final int diskCacheSize;

    public DiskLruCacheFactory(CacheDirectoryGetter diskLruCacheFactory$CacheDirectoryGetter0, int v) {
    }

    public DiskLruCacheFactory(String s, int v) {

        class com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.1 implements CacheDirectoryGetter {
            final String bwB;

            com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.1(String s) {
            }

            @Override  // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$CacheDirectoryGetter
            public File BX() {
            }
        }

    }

    public DiskLruCacheFactory(String s, String s1, int v) {

        class com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.2 implements CacheDirectoryGetter {
            final String bwB;
            final String bwC;

            com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.2(String s, String s1) {
            }

            @Override  // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$CacheDirectoryGetter
            public File BX() {
            }
        }

    }

    @Override  // com.bumptech.glide.load.engine.cache.DiskCache$Factory
    public DiskCache AB() {
        File file0 = this.bwA.BX();
        if(file0 == null) {
            return null;
        }
        return (file0.mkdirs()) || (file0.exists()) && (file0.isDirectory()) ? DiskLruCacheWrapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, this.diskCacheSize) : null;
    }
}

