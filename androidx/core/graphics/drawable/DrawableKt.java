package androidx.core.graphics.drawable;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

public final class DrawableKt {
    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, int v1, int v2, int v3) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(drawable0, "$this$updateBounds");
        drawable0.setBounds(v, v1, v2, v3);
    }

    public static final Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, int v1, Bitmap.Config bitmap$Config0) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, int v1, Bitmap.Config bitmap$Config0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = drawable0.getIntrinsicWidth();
        }
        if((v2 & 2) != 0) {
            v1 = drawable0.getIntrinsicHeight();
        }
        if((v2 & 4) != 0) {
            bitmap$Config0 = (Bitmap.Config)0;
        }
        return DrawableKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, v, v1, bitmap$Config0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, int v1, int v2, int v3, int v4, Object object0) {
    }
}

