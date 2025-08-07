package androidx.core.graphics;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.PointF;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class BitmapKt {
    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(bitmap0, "$this$get");
        return bitmap0.getPixel(v, v1);
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0, int v2, Object object0) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap.Config bitmap$Config0, boolean z, ColorSpace colorSpace0, int v2, Object object0) {
    }

    public static final Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, int v, int v1, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(bitmap0, "$this$scale");
        Bitmap bitmap1 = Bitmap.createScaledBitmap(bitmap0, v, v1, z);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(bitmap1, "Bitmap.createScaledBitma…s, width, height, filter)");
        return bitmap1;
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 4) != 0) {
            z = true;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(bitmap0, "$this$scale");
        Bitmap bitmap1 = Bitmap.createScaledBitmap(bitmap0, v, v1, z);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(bitmap1, "Bitmap.createScaledBitma…s, width, height, filter)");
        return bitmap1;
    }

    public static final Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, int v, int v1, int v2) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, Point point0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, PointF pointF0) {
    }

    public static final Bitmap createBitmap(int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    public static final Bitmap createBitmap(int v, int v1, Bitmap.Config bitmap$Config0, boolean z, ColorSpace colorSpace0) {
    }
}

