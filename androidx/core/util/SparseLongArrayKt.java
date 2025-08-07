package androidx.core.util;

import android.util.SparseLongArray;
import kotlin.collections.IntIterator;
import kotlin.collections.LongIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class SparseLongArrayKt {
    public static final LongIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0) {
    }

    public static final IntIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, int v, long v1) {
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, int v, long v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, SparseLongArray sparseLongArray1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, int v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseLongArray0, "$this$size");
        return sparseLongArray0.size();
    }

    public static final long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, int v, Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseLongArray0, "$this$getOrElse");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "defaultValue");
        int v1 = sparseLongArray0.indexOfKey(v);
        return v1 < 0 ? ((Number)function00.invoke()).longValue() : sparseLongArray0.valueAt(v1);
    }

    public static final SparseLongArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, SparseLongArray sparseLongArray1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, int v, long v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, Function2 function20) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseLongArray0, "$this$contains");
        return sparseLongArray0.indexOfKey(v) >= 0;
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseLongArray sparseLongArray0, long v) {
    }
}

