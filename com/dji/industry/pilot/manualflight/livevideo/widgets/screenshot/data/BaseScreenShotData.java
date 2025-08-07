package com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.data;

import android.graphics.Bitmap;
import android.graphics.RectF;

public abstract class BaseScreenShotData {
    public abstract RectF E(int arg1, int arg2);

    public abstract Bitmap getBitmap();

    public abstract int getHeight();

    public abstract int getWidth();
}

