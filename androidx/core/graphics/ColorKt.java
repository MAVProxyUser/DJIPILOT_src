package androidx.core.graphics;

import android.graphics.Color;
import android.graphics.ColorSpace.Named;
import android.graphics.ColorSpace;
import kotlin.jvm.internal.Intrinsics;

public final class ColorKt {
    public static final int Wwww(String s) {
    }

    public static final ColorSpace Wwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwww(long v) {
        return Color.toArgb(v);
    }

    public static final Color Wwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwww(long v) {
        return Color.red(v);
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color color0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(color0, "$this$component4");
        return color0.getComponent(3);
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color color0) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color color0) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color color0) {
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ColorSpace.Named colorSpace$Named0) {
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ColorSpace colorSpace0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(colorSpace0, "colorSpace");
        return Color.convert(v, colorSpace0);
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, ColorSpace.Named colorSpace$Named0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(colorSpace$Named0, "colorSpace");
        return Color.convert(v, ColorSpace.get(colorSpace$Named0));
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, ColorSpace colorSpace0) {
    }

    public static final Color Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color color0, Color color1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(color0, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(color1, "c");
        Color color2 = ColorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(color1, color0);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(color2, "ColorUtils.compositeColors(c, this)");
        return color2;
    }

    public static final Color Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color color0, ColorSpace.Named colorSpace$Named0) {
    }

    public static final Color Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color color0, ColorSpace colorSpace0) {
    }

    public static final int Xx(int v) {
    }

    public static final int Xxx(int v) {
    }

    public static final int Xxxx(int v) {
    }

    public static final int Xxxxx(int v) {
        return v >> 16 & 0xFF;
    }

    public static final int Xxxxxx(int v) {
    }

    public static final long Zzzzzz(int v) {
    }

    public static final Color Zzzzzzz(int v) {
        Color color0 = Color.valueOf(v);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(color0, "Color.valueOf(this)");
        return color0;
    }

    public static final float Zzzzzzzz(int v) {
    }

    public static final int Zzzzzzzzz(int v) {
        return v & 0xFF;
    }

    public static final int Zzzzzzzzzz(int v) {
    }

    public static final int Zzzzzzzzzzz(int v) {
        return v >> 16 & 0xFF;
    }

    public static final boolean isSrgb(long v) {
    }

    public static final boolean isWideGamut(long v) {
    }
}

