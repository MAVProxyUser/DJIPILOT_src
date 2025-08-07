package com.yalantis.ucrop.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.Matrix;
import android.net.Uri;
import android.util.Log;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

public class BitmapLoadUtils {
    private static final String TAG;

    public static int EV(int v) {
    }

    public static int EW(int v) {
    }

    public static int Wwwwwwwwwwww(Context context0, Uri uri0) {
        int v = 0;
        try {
            InputStream inputStream0 = context0.getContentResolver().openInputStream(uri0);
            if(inputStream0 == null) {
                return 0;
            }
            v = new ImageHeaderParser(inputStream0).getOrientation();
            BitmapLoadUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
        }
        catch(IOException iOException0) {
            Log.e("BitmapLoadUtils", "getExifOrientation: " + uri0.toString(), iOException0);
        }
        return v;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Closeable closeable0) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Matrix matrix0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Uri uri0, Uri uri1, int v, int v1, BitmapLoadCallback bitmapLoadCallback0) {
    }

    public static int calculateInSampleSize(BitmapFactory.Options bitmapFactory$Options0, int v, int v1) {
        int v2 = bitmapFactory$Options0.outHeight;
        int v3 = bitmapFactory$Options0.outWidth;
        int v4 = 1;
        if(v2 > v1 || v3 > v) {
            while(v2 / v4 > v1 || v3 / v4 > v) {
                v4 *= 2;
            }
        }
        return v4;
    }

    public static int co(Context context0) {
    }
}

