package androidx.core.util;

import android.util.SparseArray;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class SparseArrayKt {
    public static final Iterator Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) {
    }

    public static final IntIterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseArray0, "$this$keyIterator");
        return new SparseArrayKt.keyIterator.1(sparseArray0);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, int v, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, SparseArray sparseArray1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseArray0, "$this$putAll");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseArray1, "other");
        int v = sparseArray1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            sparseArray0.put(sparseArray1.keyAt(v1), sparseArray1.valueAt(v1));
        }
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, int v) {
    }

    public static final SparseArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, SparseArray sparseArray1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseArray0, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseArray1, "other");
        SparseArray sparseArray2 = new SparseArray(sparseArray0.size() + sparseArray1.size());
        SparseArrayKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sparseArray2, sparseArray0);
        SparseArrayKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sparseArray2, sparseArray1);
        return sparseArray2;
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, int v, Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseArray0, "$this$getOrElse");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "defaultValue");
        Object object0 = sparseArray0.get(v);
        return object0 == null ? function00.invoke() : object0;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, Function2 function20) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, int v) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, Object object0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(sparseArray0, "$this$containsValue");
        return sparseArray0.indexOfValue(object0) >= 0;
    }
}

