package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

class GifBitmapProvider implements BitmapProvider {
    private final BitmapPool bqs;

    public GifBitmapProvider(BitmapPool bitmapPool0) {
        this.bqs = bitmapPool0;
    }

    @Override  // com.bumptech.glide.gifdecoder.GifDecoder$BitmapProvider
    public void Wwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
        if(!this.bqs.Wwwwwwwwwwwwww(bitmap0)) {
            bitmap0.recycle();
        }
    }

    @Override  // com.bumptech.glide.gifdecoder.GifDecoder$BitmapProvider
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0) {
    }
}

