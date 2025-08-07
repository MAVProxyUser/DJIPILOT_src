package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.gifencoder.AnimatedGifEncoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.OutputStream;

public class GifResourceEncoder implements ResourceEncoder {
    static class Factory {
        public GifHeaderParser CY() {
        }

        public AnimatedGifEncoder CZ() {
        }

        public GifDecoder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapProvider gifDecoder$BitmapProvider0) {
            return new GifDecoder(gifDecoder$BitmapProvider0);
        }

        public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, BitmapPool bitmapPool0) {
        }
    }

    private static final String TAG;
    private final BitmapPool bqs;
    private final Factory bzA;
    private static final Factory bzy;
    private final BitmapProvider bzz;

    static {
    }

    public GifResourceEncoder(BitmapPool bitmapPool0) {
    }

    GifResourceEncoder(BitmapPool bitmapPool0, Factory gifResourceEncoder$Factory0) {
        this.bqs = bitmapPool0;
        this.bzz = new GifBitmapProvider(bitmapPool0);
        this.bzA = gifResourceEncoder$Factory0;
    }

    private GifDecoder Wwwwwwwwwwwwwwww(byte[] arr_b) {
    }

    private Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Transformation transformation0, GifDrawable gifDrawable0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, OutputStream outputStream0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resource resource0, OutputStream outputStream0) {
    }

    @Override  // com.bumptech.glide.load.Encoder
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, OutputStream outputStream0) {
    }

    @Override  // com.bumptech.glide.load.Encoder
    public String getId() {
    }
}

