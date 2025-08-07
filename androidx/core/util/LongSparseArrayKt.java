package androidx.core.util;

import android.util.LongSparseArray;
import java.util.Iterator;
import kotlin.collections.LongIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class LongSparseArrayKt {
    public static final Iterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0) {
    }

    public static final LongIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, long v, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, long v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, LongSparseArray longSparseArray1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, long v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(longSparseArray0, "$this$size");
        return longSparseArray0.size();
    }

    public static final LongSparseArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, LongSparseArray longSparseArray1) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, long v, Function0 function00) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, long v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(longSparseArray0, "$this$forEach");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function20, "action");
        int v = longSparseArray0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            function20.invoke(Long.valueOf(longSparseArray0.keyAt(v1)), longSparseArray0.valueAt(v1));
        }
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, long v) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0, Object object0) {
    }
}

