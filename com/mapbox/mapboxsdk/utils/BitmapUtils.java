package com.mapbox.mapboxsdk.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.Arrays;

public class BitmapUtils {
    public static Drawable Illlllllllllllllllllllllllll(Context context0, int v) {
    }

    public static byte[] Illlllllllllllllllllllllllll(Drawable drawable0) {
    }

    public static Bitmap Kkkkkkkkkk(Drawable drawable0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Bitmap bitmap1) {
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(bitmap0.getHeight() * bitmap0.getRowBytes());
        bitmap0.copyPixelsToBuffer(byteBuffer0);
        ByteBuffer byteBuffer1 = ByteBuffer.allocate(bitmap1.getHeight() * bitmap1.getRowBytes());
        bitmap1.copyPixelsToBuffer(byteBuffer1);
        return Arrays.equals(byteBuffer0.array(), byteBuffer1.array());
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Bitmap bitmap1) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Bitmap bitmap1, float f, float f1) {
        Bitmap bitmap2 = Bitmap.createBitmap(bitmap0.getWidth(), bitmap0.getHeight(), bitmap0.getConfig());
        Canvas canvas0 = new Canvas(bitmap2);
        canvas0.drawBitmap(bitmap0, 0.0f, 0.0f, null);
        canvas0.drawBitmap(bitmap1, f, f1, null);
        return bitmap2;
    }

    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Integer integer0) {
        Drawable drawable0 = context0.getResources().getDrawable(v);
        if(drawable0 == null) {
            return null;
        }
        if(integer0 == null) {
            return drawable0;
        }
        if(Build.VERSION.SDK_INT >= 21) {
            drawable0.setTint(integer0.intValue());
            return drawable0;
        }
        drawable0.mutate().setColorFilter(integer0.intValue(), PorterDuff.Mode.SRC_IN);
        return drawable0;
    }

    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, byte[] arr_b) {
    }

    public static Bitmap bS(View view0) {
    }
}

