package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import java.io.File;
import java.io.FileFilter;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReadWriteLock;

public class SkiaPooledImageRegionDecoder implements ImageRegionDecoder {
    static class DecoderPool {
        private final Semaphore available;
        private final Map decoders;

        private DecoderPool() {
        }

        DecoderPool(com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder.1 skiaPooledImageRegionDecoder$10) {
        }

        static void access$1000(DecoderPool skiaPooledImageRegionDecoder$DecoderPool0) {
        }

        static int access$200(DecoderPool skiaPooledImageRegionDecoder$DecoderPool0) {
        }

        static void access$600(DecoderPool skiaPooledImageRegionDecoder$DecoderPool0, BitmapRegionDecoder bitmapRegionDecoder0) {
            skiaPooledImageRegionDecoder$DecoderPool0.add(bitmapRegionDecoder0);
        }

        static BitmapRegionDecoder access$700(DecoderPool skiaPooledImageRegionDecoder$DecoderPool0) {
            return skiaPooledImageRegionDecoder$DecoderPool0.acquire();
        }

        static void access$800(DecoderPool skiaPooledImageRegionDecoder$DecoderPool0, BitmapRegionDecoder bitmapRegionDecoder0) {
        }

        static boolean access$900(DecoderPool skiaPooledImageRegionDecoder$DecoderPool0) {
            return skiaPooledImageRegionDecoder$DecoderPool0.isEmpty();
        }

        private BitmapRegionDecoder acquire() {
        }

        private void add(BitmapRegionDecoder bitmapRegionDecoder0) {
            synchronized(this) {
                this.decoders.put(bitmapRegionDecoder0, Boolean.valueOf(false));
                this.available.release();
            }
        }

        private BitmapRegionDecoder getNextAvailable() {
        }

        private boolean isEmpty() {
            __monitor_enter(this);
            __monitor_exit(this);
            return this.decoders.isEmpty();
        }

        private boolean markAsUnused(BitmapRegionDecoder bitmapRegionDecoder0) {
        }

        private void recycle() {
        }

        private void release(BitmapRegionDecoder bitmapRegionDecoder0) {
        }

        private int size() {
            __monitor_enter(this);
            __monitor_exit(this);
            return this.decoders.size();
        }
    }

    private static final String ASSET_PREFIX;
    private static final String FILE_PREFIX;
    private static final String RESOURCE_PREFIX;
    private static final String TAG;
    private final Bitmap.Config bitmapConfig;
    private Context context;
    private static boolean debug;
    private final ReadWriteLock decoderLock;
    private DecoderPool decoderPool;
    private long fileLength;
    private final Point imageDimensions;
    private final AtomicBoolean lazyInited;
    private Uri uri;

    static {
    }

    public SkiaPooledImageRegionDecoder() {
        this(null);
    }

    public SkiaPooledImageRegionDecoder(Bitmap.Config bitmap$Config0) {
    }

    static DecoderPool access$100(SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder0) {
        return skiaPooledImageRegionDecoder0.decoderPool;
    }

    static long access$300(SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder0) {
    }

    static void access$400(SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder0, String s) {
    }

    static void access$500(SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder0) throws Exception {
    }

    protected boolean allowAdditionalDecoder(int v, long v1) {
    }

    private void debug(String s) {
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public Bitmap decodeRegion(Rect rect0, int v) {
    }

    private int getNumCoresOldPhones() {
        class 1CpuFilter implements FileFilter {
            1CpuFilter(SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder0) {
            }

            @Override
            public boolean accept(File file0) {
            }
        }

    }

    private int getNumberOfCores() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public Point init(Context context0, Uri uri0) throws Exception {
    }

    private void initialiseDecoder() throws Exception {
    }

    private boolean isLowMemory() {
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public boolean isReady() {
    }

    private void lazyInit() {

        class com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder.1 extends Thread {
            com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder.1() {
                SkiaPooledImageRegionDecoder.this = skiaPooledImageRegionDecoder0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder
    public void recycle() {
        synchronized(this) {
            this.decoderLock.writeLock().lock();
        }
        try {
            if(this.decoderPool != null) {
                DecoderPool.access$1000(this.decoderPool);
                this.decoderPool = null;
                this.context = null;
                this.uri = null;
            }
            goto label_11;
        }
        catch(Throwable throwable1) {
        }
        try {
            this.decoderLock.writeLock().unlock();
            throw throwable1;
        label_11:
            this.decoderLock.writeLock().unlock();
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    public static void setDebug(boolean z) {
    }
}

