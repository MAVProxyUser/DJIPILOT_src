package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.graphics.Region;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class RegionKt {
    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Rect rect0) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Region region1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(region0, "$this$xor");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(region1, "r");
        Region region2 = new Region(region0);
        region2.op(region1, Region.Op.XOR);
        return region2;
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Rect rect0) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Region region1) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Rect rect0) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Region region1) {
    }

    public static final Iterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(region0, "$this$iterator");
        return new RegionKt.iterator.1(region0);
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Rect rect0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(region0, "$this$minus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(rect0, "r");
        Region region1 = new Region(region0);
        region1.op(rect0, Region.Op.DIFFERENCE);
        return region1;
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Region region1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(region0, "$this$minus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(region1, "r");
        Region region2 = new Region(region0);
        region2.op(region1, Region.Op.DIFFERENCE);
        return region2;
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Rect rect0) {
    }

    public static final Region Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Region region1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Function1 function10) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Region region0, Point point0) {
    }
}

