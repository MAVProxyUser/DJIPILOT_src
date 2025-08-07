package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.DiskCache.Factory;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import java.util.concurrent.ExecutorService;

public class GlideBuilder {
    private BitmapPool bqs;
    private DecodeFormat bqu;
    private Engine brg;
    private MemoryCache brh;
    private ExecutorService brq;
    private ExecutorService brr;
    private Factory brs;
    private final Context context;

    public GlideBuilder(Context context0) {
    }

    Glide AA() {
    }

    public GlideBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DecodeFormat decodeFormat0) {
    }

    public GlideBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutorService executorService0) {
    }

    GlideBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Engine engine0) {
    }

    public GlideBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapPool bitmapPool0) {
    }

    public GlideBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Factory diskCache$Factory0) {
    }

    public GlideBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiskCache diskCache0) {

        class com.bumptech.glide.GlideBuilder.1 implements Factory {
            final DiskCache brt;
            final GlideBuilder bru;

            com.bumptech.glide.GlideBuilder.1(GlideBuilder glideBuilder0, DiskCache diskCache0) {
            }

            @Override  // com.bumptech.glide.load.engine.cache.DiskCache$Factory
            public DiskCache AB() {
            }
        }

    }

    public GlideBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MemoryCache memoryCache0) {
        this.brh = memoryCache0;
        return this;
    }

    public GlideBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutorService executorService0) {
    }
}

