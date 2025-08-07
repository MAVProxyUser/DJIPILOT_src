package androidx.core.text;

import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;

public final class SpannedStringKt {
    public static final Spanned Kkkkkkkkkkkkkkkk(CharSequence charSequence0) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spanned spanned0, int v, int v1) {
    }

    public static Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spanned spanned0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = spanned0.length();
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(spanned0, "$this$getSpans");
        Intrinsics.Kkkkkkk(4, "T");
        Object[] arr_object = spanned0.getSpans(v, v1, Object.class);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, "getSpans(start, end, T::class.java)");
        return arr_object;
    }
}

