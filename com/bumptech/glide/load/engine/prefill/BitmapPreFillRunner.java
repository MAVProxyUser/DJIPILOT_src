package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.Set;

final class BitmapPreFillRunner implements Runnable {
    static class Clock {
        public long now() {
        }
    }

    static class UniqueKey implements Key {
        private UniqueKey() {
        }

        UniqueKey(com.bumptech.glide.load.engine.prefill.BitmapPreFillRunner.1 bitmapPreFillRunner$10) {
        }

        @Override  // com.bumptech.glide.load.Key
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MessageDigest messageDigest0) throws UnsupportedEncodingException {
        }
    }

    private static final String TAG;
    private boolean bqc;
    private final BitmapPool bqs;
    private final MemoryCache brh;
    private static final Clock bwY;
    static final long bwZ;
    static final long bxa;
    static final int bxb;
    static final long bxc;
    private final PreFillQueue bxd;
    private final Clock bxe;
    private final Set bxf;
    private long bxg;
    private final Handler handler;

    static {
    }

    public BitmapPreFillRunner(BitmapPool bitmapPool0, MemoryCache memoryCache0, PreFillQueue preFillQueue0) {
    }

    BitmapPreFillRunner(BitmapPool bitmapPool0, MemoryCache memoryCache0, PreFillQueue preFillQueue0, Clock bitmapPreFillRunner$Clock0, Handler handler0) {
    }

    private boolean Cg() {
    }

    private int Ch() {
    }

    private long Ci() {
    }

    private boolean Kkkkkkkkkkkkkkk(long v) {
        return this.bxe.now() - v >= 0x20L;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFillType preFillType0, Bitmap bitmap0) {
        if(this.bxf.add(preFillType0)) {
            Bitmap bitmap1 = this.bqs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(preFillType0.getWidth(), preFillType0.getHeight(), preFillType0.getConfig());
            if(bitmap1 != null) {
                this.bqs.Wwwwwwwwwwwwww(bitmap1);
            }
        }
        this.bqs.Wwwwwwwwwwwwww(bitmap0);
    }

    public void cancel() {
    }

    @Override
    public void run() {
    }

    class com.bumptech.glide.load.engine.prefill.BitmapPreFillRunner.1 {
    }

}

