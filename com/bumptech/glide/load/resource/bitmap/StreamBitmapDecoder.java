package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.IOException;
import java.io.InputStream;

public class StreamBitmapDecoder implements ResourceDecoder {
    private static final String ID;
    private BitmapPool bqs;
    private final Downsampler bqt;
    private DecodeFormat bqu;
    private String id;

    public StreamBitmapDecoder(Context context0) {
    }

    public StreamBitmapDecoder(Context context0, DecodeFormat decodeFormat0) {
    }

    public StreamBitmapDecoder(BitmapPool bitmapPool0) {
    }

    public StreamBitmapDecoder(BitmapPool bitmapPool0, DecodeFormat decodeFormat0) {
    }

    public StreamBitmapDecoder(Downsampler downsampler0, BitmapPool bitmapPool0, DecodeFormat decodeFormat0) {
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) throws IOException {
    }

    public Resource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, int v, int v1) {
        return BitmapResource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bqt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, this.bqs, v, v1, this.bqu), this.bqs);
    }

    @Override  // com.bumptech.glide.load.ResourceDecoder
    public String getId() {
        if(this.id == null) {
            this.id = "StreamBitmapDecoder.com.bumptech.glide.load.resource.bitmap" + this.bqt.getId() + this.bqu.name();
        }
        return this.id;
    }
}

