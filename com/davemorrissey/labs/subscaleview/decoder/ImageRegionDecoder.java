package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;

public interface ImageRegionDecoder {
    Bitmap decodeRegion(Rect arg1, int arg2);

    Point init(Context arg1, Uri arg2) throws Exception;

    boolean isReady();

    void recycle();
}

