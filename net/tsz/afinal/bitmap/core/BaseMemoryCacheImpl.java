package net.tsz.afinal.bitmap.core;

import android.graphics.Bitmap;

public class BaseMemoryCacheImpl implements IMemoryCache {
    private final LruMemoryCache nJy;

    public BaseMemoryCacheImpl(int v) {

        class net.tsz.afinal.bitmap.core.BaseMemoryCacheImpl.1 extends LruMemoryCache {
            final BaseMemoryCacheImpl nJz;

            net.tsz.afinal.bitmap.core.BaseMemoryCacheImpl.1(int v) {
                BaseMemoryCacheImpl.this = baseMemoryCacheImpl0;
                super(v);
            }

            @Override  // net.tsz.afinal.bitmap.core.LruMemoryCache
            protected int sizeOf(Object object0, Object object1) {
            }

            protected int sizeOf(String s, Bitmap bitmap0) {
            }
        }

    }

    @Override  // net.tsz.afinal.bitmap.core.IMemoryCache
    public void evictAll() {
    }

    @Override  // net.tsz.afinal.bitmap.core.IMemoryCache
    public Bitmap get(String s) {
    }

    @Override  // net.tsz.afinal.bitmap.core.IMemoryCache
    public void put(String s, Bitmap bitmap0) {
    }

    @Override  // net.tsz.afinal.bitmap.core.IMemoryCache
    public void remove(String s) {
    }
}

