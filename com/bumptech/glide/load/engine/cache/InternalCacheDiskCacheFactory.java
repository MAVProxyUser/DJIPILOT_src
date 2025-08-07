package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import java.io.File;

public final class InternalCacheDiskCacheFactory extends DiskLruCacheFactory {
    public InternalCacheDiskCacheFactory(Context context0) {
        this(context0, "image_manager_disk_cache", 0xFA00000);
    }

    public InternalCacheDiskCacheFactory(Context context0, int v) {
    }

    public InternalCacheDiskCacheFactory(Context context0, String s, int v) {

        class com.bumptech.glide.load.engine.cache.InternalCacheDiskCacheFactory.1 implements CacheDirectoryGetter {
            final String bwC;
            final Context val$context;

            com.bumptech.glide.load.engine.cache.InternalCacheDiskCacheFactory.1(Context context0, String s) {
            }

            @Override  // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$CacheDirectoryGetter
            public File BX() {
            }
        }

    }
}

