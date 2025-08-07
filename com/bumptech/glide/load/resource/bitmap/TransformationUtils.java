package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.Log;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

public final class TransformationUtils {
    private static final String TAG;
    public static final int byL;

    public static int Ccc(String s) {
    }

    private static Bitmap.Config Wwwwwwwwww(Bitmap bitmap0) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bitmap bitmap0) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, int v) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Bitmap bitmap1, int v, int v1) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, BitmapPool bitmapPool0, int v) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, BitmapPool bitmapPool0, int v, int v1) {
        if(bitmap0.getWidth() == v && bitmap0.getHeight() == v1) {
            if(Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size matches input, returning input");
            }
            return bitmap0;
        }
        float f = Math.min(((float)v) / ((float)bitmap0.getWidth()), ((float)v1) / ((float)bitmap0.getHeight()));
        int v2 = (int)(((float)bitmap0.getWidth()) * f);
        int v3 = (int)(((float)bitmap0.getHeight()) * f);
        if(bitmap0.getWidth() == v2 && bitmap0.getHeight() == v3) {
            if(Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "adjusted target size matches input, returning input");
            }
            return bitmap0;
        }
        Bitmap.Config bitmap$Config0 = TransformationUtils.Wwwwwwwwww(bitmap0);
        Bitmap bitmap1 = bitmapPool0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, v3, bitmap$Config0);
        if(bitmap1 == null) {
            bitmap1 = Bitmap.createBitmap(v2, v3, bitmap$Config0);
        }
        TransformationUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmap0, bitmap1);
        if(Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "request: " + v + "x" + v1);
            Log.v("TransformationUtils", "toFit:   " + bitmap0.getWidth() + "x" + bitmap0.getHeight());
            Log.v("TransformationUtils", "toReuse: " + bitmap1.getWidth() + "x" + bitmap1.getHeight());
            Log.v("TransformationUtils", "minPct:   " + f);
        }
        Canvas canvas0 = new Canvas(bitmap1);
        Matrix matrix0 = new Matrix();
        matrix0.setScale(f, f);
        canvas0.drawBitmap(bitmap0, matrix0, new Paint(6));
        return bitmap1;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Matrix matrix0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Bitmap bitmap1) {
    }

    public static int eg(int v) {
    }
}

