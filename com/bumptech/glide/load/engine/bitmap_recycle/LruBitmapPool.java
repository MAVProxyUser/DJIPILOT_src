package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Set;

public class LruBitmapPool implements BitmapPool {
    interface BitmapTracker {
        void Wwwwwwwwwwww(Bitmap arg1);

        void Wwwwwwwwwwwww(Bitmap arg1);
    }

    static class NullBitmapTracker implements BitmapTracker {
        private NullBitmapTracker() {
        }

        NullBitmapTracker(com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.1 lruBitmapPool$10) {
        }

        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool$BitmapTracker
        public void Wwwwwwwwwwww(Bitmap bitmap0) {
        }

        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool$BitmapTracker
        public void Wwwwwwwwwwwww(Bitmap bitmap0) {
        }
    }

    static class ThrowingBitmapTracker implements BitmapTracker {
        private final Set bwi;

        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool$BitmapTracker
        public void Wwwwwwwwwwww(Bitmap bitmap0) {
        }

        @Override  // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool$BitmapTracker
        public void Wwwwwwwwwwwww(Bitmap bitmap0) {
        }
    }

    private static final String TAG;
    private static final Bitmap.Config bvZ;
    private final LruPoolStrategy bwa;
    private final Set bwb;
    private final int bwc;
    private final BitmapTracker bwd;
    private int bwe;
    private int bwf;
    private int bwg;
    private int bwh;
    private int maxSize;
    private int wm;

    static {
    }

    public LruBitmapPool(int v) {
    }

    LruBitmapPool(int v, LruPoolStrategy lruPoolStrategy0, Set set0) {
    }

    public LruBitmapPool(int v, Set set0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void Az() {
        if(Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        this.trimToSize(0);
    }

    private void BQ() {
    }

    private void BR() {
    }

    private static LruPoolStrategy BS() {
    }

    private static Set BT() {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void O00000000(float f) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public boolean Wwwwwwwwwwwwww(Bitmap bitmap0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void dJ(int v) {
    }

    private void dump() {
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public int getMaxSize() {
    }

    private void trimToSize(int v) {
    }

    class com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.1 {
    }

}

