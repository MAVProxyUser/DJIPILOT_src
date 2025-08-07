package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

public class GifResourceDecoder implements ResourceDecoder {
    static class GifDecoderPool {
        private final Queue pool;

        public GifDecoder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapProvider gifDecoder$BitmapProvider0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GifDecoder gifDecoder0) {
        }
    }

    static class GifHeaderParserPool {
        private final Queue pool;

        public GifHeaderParser Wwwwwwwwwwwwwwwww(byte[] arr_b) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GifHeaderParser gifHeaderParser0) {
        }
    }

    private static final String TAG;
    private final BitmapPool bqs;
    private static final GifHeaderParserPool bzt;
    private static final GifDecoderPool bzu;
    private final GifHeaderParserPool bzv;
    private final GifDecoderPool bzw;
    private final GifBitmapProvider bzx;
    private final Context context;

    static {
        GifResourceDecoder.bzt = new GifHeaderParserPool();
        GifResourceDecoder.bzu = new GifDecoderPool();
    }

    public GifResourceDecoder(Context context0) {
    }

    public GifResourceDecoder(Context context0, BitmapPool bitmapPool0) {
    }

    GifResourceDecoder(Context context0, BitmapPool bitmapPool0, GifHeaderParserPool gifResourceDecoder$GifHeaderParserPool0, GifDecoderPool gifResourceDecoder$GifDecoderPool0) {
    }

    private static byte[] Wwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) {
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) throws IOException {
    }

    public GifDrawableResource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, int v, int v1) {
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GifDecoder gifDecoder0, GifHeader gifHeader0, byte[] arr_b) {
        gifDecoder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(gifHeader0, arr_b);
        gifDecoder0.advance();
        return gifDecoder0.AV();
    }

    private GifDrawableResource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, GifHeaderParser gifHeaderParser0, GifDecoder gifDecoder0) {
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public String getId() {
    }
}

