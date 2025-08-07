package androidx.core.util;

import android.util.Range;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;

public final class RangeKt {
    public static final Range Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Range range0, Range range1) {
    }

    public static final Range Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Range range0, Range range1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(range0, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(range1, "other");
        Range range2 = range0.extend(range1);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(range2, "extend(other)");
        return range2;
    }

    public static final Range Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Range range0, Comparable comparable0) {
    }

    public static final Range Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparable comparable0, Comparable comparable1) {
    }

    public static final Range Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClosedRange closedRange0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(closedRange0, "$this$toRange");
        return new Range(closedRange0.hf(), closedRange0.he());
    }

    public static final ClosedRange Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Range range0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(range0, "$this$toClosedRange");
        return new RangeKt.toClosedRange.1(range0);
    }
}

