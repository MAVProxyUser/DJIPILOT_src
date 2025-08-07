package dji.thirdparty.afinal.bitmap.core;

import android.graphics.Bitmap;

public interface IMemoryCache {
    void evictAll();

    Bitmap get(String arg1);

    void put(String arg1, Bitmap arg2);

    void remove(String arg1);
}

