package dji.thirdparty.afinal.bitmap.core;

import android.graphics.Bitmap;

public class BaseMemoryCacheImpl implements IMemoryCache {
    private final LruMemoryCache mMemoryCache;

    public BaseMemoryCacheImpl(int v) {

        class dji.thirdparty.afinal.bitmap.core.BaseMemoryCacheImpl.1 extends LruMemoryCache {
            dji.thirdparty.afinal.bitmap.core.BaseMemoryCacheImpl.1(BaseMemoryCacheImpl baseMemoryCacheImpl0, int v) {
            }

            @Override  // dji.thirdparty.afinal.bitmap.core.LruMemoryCache
            protected int sizeOf(Object object0, Object object1) {
            }

            protected int sizeOf(String s, Bitmap bitmap0) {
            }
        }

    }

    @Override  // dji.thirdparty.afinal.bitmap.core.IMemoryCache
    public void evictAll() {
        this.mMemoryCache.evictAll();
    }

    @Override  // dji.thirdparty.afinal.bitmap.core.IMemoryCache
    public Bitmap get(String s) {
    }

    @Override  // dji.thirdparty.afinal.bitmap.core.IMemoryCache
    public void put(String s, Bitmap bitmap0) {
    }

    @Override  // dji.thirdparty.afinal.bitmap.core.IMemoryCache
    public void remove(String s) {
        this.mMemoryCache.remove(s);
    }
}

