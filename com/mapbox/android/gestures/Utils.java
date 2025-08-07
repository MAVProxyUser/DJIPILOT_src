package com.mapbox.android.gestures;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.view.MotionEvent;

public class Utils {
    public static PointF Wwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, int v) {
        float f = motionEvent0.getRawY() - motionEvent0.getY();
        return v >= motionEvent0.getPointerCount() ? 0.0f : motionEvent0.getY(v) + f;
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, int v) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Context context0) {
    }

    public static float aR(float f) {
        return f * Resources.getSystem().getDisplayMetrics().density;
    }

    public static float aS(float f) {
        return f / Resources.getSystem().getDisplayMetrics().density;
    }
}

