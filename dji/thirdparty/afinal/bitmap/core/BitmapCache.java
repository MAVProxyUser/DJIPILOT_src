package dji.thirdparty.afinal.bitmap.core;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;

public class BitmapCache {
    public static class ImageCacheParams {
        public int diskCacheCount;
        public File diskCacheDir;
        public boolean diskCacheEnabled;
        public int diskCacheSize;
        public int memCacheSize;
        public boolean memoryCacheEnabled;
        public boolean recycleImmediately;

        public ImageCacheParams(File file0) {
            this.memCacheSize = 0x800000;
            this.diskCacheSize = 0x3200000;
            this.diskCacheCount = 10000;
            this.memoryCacheEnabled = true;
            this.diskCacheEnabled = true;
            this.recycleImmediately = true;
            this.diskCacheDir = file0;
        }

        public ImageCacheParams(String s) {
        }

        private static int getMemoryClass(Context context0) {
            return ((ActivityManager)context0.getSystemService("activity")).getMemoryClass();
        }

        public void setDiskCacheCount(int v) {
        }

        public void setDiskCacheSize(int v) {
        }

        public void setMemCacheSize(int v) {
        }

        public void setMemCacheSizePercent(Context context0, float f) {
            if(f >= 0.05f && f <= 0.8f) {
                this.memCacheSize = Math.round(f * ((float)ImageCacheParams.getMemoryClass(context0)) * 1024.0f * 1024.0f);
                return;
            }
            throw new IllegalArgumentException("setMemCacheSizePercent - percent must be between 0.05 and 0.8 (inclusive)");
        }

        public void setRecycleImmediately(boolean z) {
        }
    }

    private static final int DEFAULT_DISK_CACHE_COUNT;
    private static final boolean DEFAULT_DISK_CACHE_ENABLED;
    private static final int DEFAULT_DISK_CACHE_SIZE;
    private static final boolean DEFAULT_MEM_CACHE_ENABLED;
    private static final int DEFAULT_MEM_CACHE_SIZE;
    private ImageCacheParams mCacheParams;
    private DiskCache mDiskCache;
    private IMemoryCache mMemoryCache;

    public BitmapCache(ImageCacheParams bitmapCache$ImageCacheParams0) {
    }

    public void addToDiskCache(String s, byte[] arr_b) {
    }

    public void addToMemoryCache(String s, Bitmap bitmap0) {
    }

    public void clearCache() {
    }

    public void clearCache(String s) {
    }

    public void clearDiskCache() {
    }

    public void clearDiskCache(String s) {
    }

    public void clearMemoryCache() {
        IMemoryCache iMemoryCache0 = this.mMemoryCache;
        if(iMemoryCache0 != null) {
            iMemoryCache0.evictAll();
        }
    }

    public void clearMemoryCache(String s) {
    }

    public void close() {
    }

    public Bitmap getBitmapFromMemoryCache(String s) {
    }

    public boolean getImageData(String s, BytesBuffer bytesBufferPool$BytesBuffer0) {
    }

    private void init(ImageCacheParams bitmapCache$ImageCacheParams0) {
    }
}

