package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SkiaImageRegionDecoder implements ImageRegionDecoder {
    private static final String ASSET_PREFIX;
    private static final String FILE_PREFIX;
    private static final String RESOURCE_PREFIX;
    private final Bitmap.Config bitmapConfig;
    private BitmapRegionDecoder decoder;
    private final ReadWriteLock decoderLock;

    public SkiaImageRegionDecoder() {
    }

    public SkiaImageRegionDecoder(Bitmap.Config bitmap$Config0) {
        this.decoderLock = new ReentrantReadWriteLock(true);
        Bitmap.Config bitmap$Config1 = SubsamplingScaleImageView.getPreferredBitmapConfig();
        if(bitmap$Config0 != null) {
            this.bitmapConfig = bitmap$Config0;
            return;
        }
        if(bitmap$Config1 != null) {
            this.bitmapConfig = bitmap$Config1;
            return;
        }
        this.bitmapConfig = Bitmap.Config.RGB_565;
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public Bitmap decodeRegion(Rect rect0, int v) {
        Bitmap bitmap0;
        this.getDecodeLock().lock();
        try {
            if(this.decoder == null || (this.decoder.isRecycled())) {
                throw new IllegalStateException("Cannot decode region after decoder has been recycled");
            }
            BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
            bitmapFactory$Options0.inSampleSize = v;
            bitmapFactory$Options0.inPreferredConfig = this.bitmapConfig;
            bitmap0 = this.decoder.decodeRegion(rect0, bitmapFactory$Options0);
        }
        catch(Throwable throwable0) {
            this.getDecodeLock().unlock();
            throw throwable0;
        }
        if(bitmap0 != null) {
            this.getDecodeLock().unlock();
            return bitmap0;
        }
        try {
            throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
        }
        catch(Throwable throwable0) {
        }
        this.getDecodeLock().unlock();
        throw throwable0;
    }

    private Lock getDecodeLock() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public Point init(Context context0, Uri uri0) throws Exception {
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public boolean isReady() {
        boolean z;
        synchronized(this) {
            z = this.decoder != null && !this.decoder.isRecycled();
        }
        return z;
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public void recycle() {
    }
}

