package net.tsz.afinal.bitmap.core;

import android.graphics.Bitmap;
import java.lang.ref.SoftReference;

public class SoftMemoryCacheImpl implements IMemoryCache {
    private final LruMemoryCache nJy;

    public SoftMemoryCacheImpl(int v) {
        this.nJy = new LruMemoryCache(v) {
            final SoftMemoryCacheImpl nJI;

            protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SoftReference softReference0) {
            }

            @Override  // net.tsz.afinal.bitmap.core.LruMemoryCache
            protected int sizeOf(Object object0, Object object1) {
            }
        };
    }

    @Override  // net.tsz.afinal.bitmap.core.IMemoryCache
    public void evictAll() {
    }

    @Override  // net.tsz.afinal.bitmap.core.IMemoryCache
    public Bitmap get(String s) {
        SoftReference softReference0 = (SoftReference)this.nJy.get(s);
        return softReference0 == null ? null : ((Bitmap)softReference0.get());
    }

    @Override  // net.tsz.afinal.bitmap.core.IMemoryCache
    public void put(String s, Bitmap bitmap0) {
    }

    @Override  // net.tsz.afinal.bitmap.core.IMemoryCache
    public void remove(String s) {
        this.nJy.remove(s);
    }
}

