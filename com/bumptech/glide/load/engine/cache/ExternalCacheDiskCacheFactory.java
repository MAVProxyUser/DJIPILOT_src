package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import java.io.File;

public final class ExternalCacheDiskCacheFactory extends DiskLruCacheFactory {
    public ExternalCacheDiskCacheFactory(Context context0) {
    }

    public ExternalCacheDiskCacheFactory(Context context0, int v) {
    }

    public ExternalCacheDiskCacheFactory(Context context0, String s, int v) {

        class com.bumptech.glide.load.engine.cache.ExternalCacheDiskCacheFactory.1 implements CacheDirectoryGetter {
            final String bwC;
            final Context val$context;

            com.bumptech.glide.load.engine.cache.ExternalCacheDiskCacheFactory.1(Context context0, String s) {
            }

            @Override  // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$CacheDirectoryGetter
            public File BX() {
                File file0 = this.val$context.getExternalCacheDir();
                if(file0 == null) {
                    return null;
                }
                return this.bwC == null ? file0 : new File(file0, this.bwC);
            }
        }

    }
}

