package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.IOException;

public class VideoBitmapDecoder implements BitmapDecoder {
    static class MediaMetadataRetrieverFactory {
        public MediaMetadataRetriever CM() {
        }
    }

    private static final MediaMetadataRetrieverFactory byM;
    private static final int byN;
    private MediaMetadataRetrieverFactory byO;
    private int frame;

    static {
        VideoBitmapDecoder.byM = new MediaMetadataRetrieverFactory();
    }

    public VideoBitmapDecoder() {
        this(VideoBitmapDecoder.byM, -1);
    }

    public VideoBitmapDecoder(int v) {
    }

    VideoBitmapDecoder(MediaMetadataRetrieverFactory videoBitmapDecoder$MediaMetadataRetrieverFactory0) {
    }

    VideoBitmapDecoder(MediaMetadataRetrieverFactory videoBitmapDecoder$MediaMetadataRetrieverFactory0, int v) {
    }

    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParcelFileDescriptor parcelFileDescriptor0, BitmapPool bitmapPool0, int v, int v1, DecodeFormat decodeFormat0) throws IOException {
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.BitmapDecoder
    public Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, BitmapPool bitmapPool0, int v, int v1, DecodeFormat decodeFormat0) throws Exception {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ParcelFileDescriptor)object0), bitmapPool0, v, v1, decodeFormat0);
    }

    private static int eh(int v) {
        if(v >= 0) {
            return v;
        }
        throw new IllegalArgumentException("Requested frame must be non-negative");
    }

    @Override  // com.bumptech.glide.load.resource.bitmap.BitmapDecoder
    public String getId() {
    }
}

