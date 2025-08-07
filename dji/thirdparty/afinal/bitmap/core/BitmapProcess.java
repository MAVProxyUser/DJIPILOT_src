package dji.thirdparty.afinal.bitmap.core;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import dji.thirdparty.afinal.bitmap.download.Downloader;

public class BitmapProcess {
    private static final int BYTESBUFFER_SIZE;
    private static final int BYTESBUFFE_POOL_SIZE;
    private BitmapCache mCache;
    private Downloader mDownloader;
    private static final BytesBufferPool sMicroThumbBufferPool;

    static {
    }

    public BitmapProcess(Downloader downloader0, BitmapCache bitmapCache0) {
    }

    public Bitmap getBitmap(String s, BitmapDisplayConfig bitmapDisplayConfig0) {
        Bitmap bitmap0 = this.getFromDisk(s, bitmapDisplayConfig0);
        if(bitmap0 == null) {
            byte[] arr_b = this.mDownloader.download(s);
            if(arr_b != null && arr_b.length > 0) {
                if(bitmapDisplayConfig0 != null) {
                    this.mCache.addToDiskCache(s, arr_b);
                    return BitmapDecoder.decodeSampledBitmapFromByteArray(arr_b, 0, arr_b.length, bitmapDisplayConfig0.getBitmapWidth(), bitmapDisplayConfig0.getBitmapHeight());
                }
                return BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length);
            }
        }
        return bitmap0;
    }

    public Bitmap getFromDisk(String s, BitmapDisplayConfig bitmapDisplayConfig0) {
    }
}

