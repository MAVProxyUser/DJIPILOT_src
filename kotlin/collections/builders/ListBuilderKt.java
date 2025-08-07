package kotlin.collections.builders;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ListBuilderKt {
    public static final void Wwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1) {
        StringBuilder stringBuilder0 = new StringBuilder(v1 * 3 + 2);
        stringBuilder0.append("[");
        for(int v2 = 0; v2 < v1; ++v2) {
            if(v2 > 0) {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(arr_object[v + v2]);
        }
        stringBuilder0.append("]");
        String s = stringBuilder0.toString();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "sb.toString()");
        return s;
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1, List list0) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, int v1, List list0) {
    }

    public static final Object[] Yd(int v) {
        if(v >= 0) {
            return new Object[v];
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }
}

