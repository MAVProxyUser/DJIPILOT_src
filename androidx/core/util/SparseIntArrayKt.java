package androidx.core.util;

import android.util.SparseIntArray;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class SparseIntArrayKt {
    public static final IntIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseIntArray0, "$this$valueIterator");
        return new SparseIntArrayKt.valueIterator.1(sparseIntArray0);
    }

    public static final IntIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseIntArray0, "$this$keyIterator");
        return new SparseIntArrayKt.keyIterator.1(sparseIntArray0);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, int v) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, int v, int v1) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, int v, int v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, SparseIntArray sparseIntArray1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseIntArray0, "$this$putAll");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseIntArray1, "other");
        int v = sparseIntArray1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            sparseIntArray0.put(sparseIntArray1.keyAt(v1), sparseIntArray1.valueAt(v1));
        }
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, int v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseIntArray0, "$this$size");
        return sparseIntArray0.size();
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, int v, Function0 function00) {
    }

    public static final SparseIntArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, SparseIntArray sparseIntArray1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseIntArray0, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseIntArray1, "other");
        SparseIntArray sparseIntArray2 = new SparseIntArray(sparseIntArray0.size() + sparseIntArray1.size());
        SparseIntArrayKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sparseIntArray2, sparseIntArray0);
        SparseIntArrayKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sparseIntArray2, sparseIntArray1);
        return sparseIntArray2;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, int v, int v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, Function2 function20) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseIntArray0, "$this$contains");
        return sparseIntArray0.indexOfKey(v) >= 0;
    }
}

