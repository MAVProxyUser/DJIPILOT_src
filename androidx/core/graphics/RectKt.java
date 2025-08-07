package androidx.core.graphics;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import kotlin.jvm.internal.Intrinsics;

public final class RectKt {
    public static final Region Wwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rect0, "$this$toRegion");
        return new Region(rect0);
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rect0, "$this$component3");
        return rect0.right;
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Rect rect1) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF0, "$this$component4");
        return rectF0.bottom;
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Rect rect1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rect0, "$this$and");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rect1, "r");
        Rect rect2 = new Rect(rect0);
        rect2.intersect(rect1);
        return rect2;
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, RectF rectF1) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Rect rect1) {
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, RectF rectF1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF0, "$this$and");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF1, "r");
        RectF rectF2 = new RectF(rectF0);
        rectF2.intersect(rectF1);
        return rectF2;
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v) {
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, float f) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF0, "$this$times");
        RectF rectF1 = new RectF(rectF0);
        rectF1.top *= f;
        rectF1.left *= f;
        rectF1.right *= f;
        rectF1.bottom *= f;
        return rectF1;
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, RectF rectF1) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Rect rect1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Point point0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rect0, "$this$contains");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(point0, "p");
        return rect0.contains(point0.x, point0.y);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, PointF pointF0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF0, "$this$contains");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(pointF0, "p");
        return rectF0.contains(pointF0.x, pointF0.y);
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v) {
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Point point0) {
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Rect rect1) {
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, float f) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF0, "$this$minus");
        RectF rectF1 = new RectF(rectF0);
        float f1 = -f;
        rectF1.offset(f1, f1);
        return rectF1;
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, PointF pointF0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF0, "$this$minus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(pointF0, "xy");
        RectF rectF1 = new RectF(rectF0);
        rectF1.offset(-pointF0.x, -pointF0.y);
        return rectF1;
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, RectF rectF1) {
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v) {
    }

    public static final Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Point point0) {
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, float f) {
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF0, "$this$times");
        float f = (float)v;
        RectF rectF1 = new RectF(rectF0);
        rectF1.top *= f;
        rectF1.left *= f;
        rectF1.right *= f;
        rectF1.bottom *= f;
        return rectF1;
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, Matrix matrix0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rectF0, "$this$transform");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(matrix0, "m");
        matrix0.mapRect(rectF0);
        return rectF0;
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, PointF pointF0) {
    }

    public static final RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, RectF rectF1) {
    }
}

