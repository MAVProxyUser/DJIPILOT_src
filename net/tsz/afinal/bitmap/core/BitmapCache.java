package net.tsz.afinal.bitmap.core;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import net.tsz.afinal.utils.Utils;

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
        }

        public ImageCacheParams(String s) {
        }

        private static int getMemoryClass(Context context0) {
        }

        public void setDiskCacheCount(int v) {
        }

        public void setDiskCacheSize(int v) {
            this.diskCacheSize = v;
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
    private DiskCache nJA;
    private IMemoryCache nJB;
    private ImageCacheParams nJC;

    public BitmapCache(ImageCacheParams bitmapCache$ImageCacheParams0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmapCache$ImageCacheParams0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageCacheParams bitmapCache$ImageCacheParams0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, BytesBuffer bytesBufferPool$BytesBuffer0) {
    }

    public void addToDiskCache(String s, byte[] arr_b) {
        if(this.nJA != null && s != null && arr_b != null) {
            byte[] arr_b1 = Utils.makeKey(s);
            long v = Utils.crc64Long(arr_b1);
            ByteBuffer byteBuffer0 = ByteBuffer.allocate(arr_b1.length + arr_b.length);
            byteBuffer0.put(arr_b1);
            byteBuffer0.put(arr_b);
            DiskCache diskCache0 = this.nJA;
            __monitor_enter(diskCache0);
            try {
                this.nJA.insert(v, byteBuffer0.array());
                goto label_10;
            }
            catch(IOException unused_ex) {
                try {
                label_10:
                    __monitor_exit(diskCache0);
                    return;
                label_14:
                    __monitor_exit(diskCache0);
                    throw throwable0;
                }
                catch(Throwable throwable0) {
                    goto label_14;
                }
            }
            catch(Throwable throwable0) {
                goto label_14;
            }
        }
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
        this.addToDiskCache(s, new byte[0]);
    }

    public void clearMemoryCache() {
        IMemoryCache iMemoryCache0 = this.nJB;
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
}

