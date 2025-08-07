package androidx.core.content;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class ContextKt {
    public static final Object Wwwwwwww(Context context0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "$this$getSystemService");
        Intrinsics.Kkkkkkk(4, "T");
        return ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, Object.class);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int[] arr_v, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, int v1, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "$this$withStyledAttributes");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(arr_v, "attrs");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "block");
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, arr_v, v, v1);
        function10.invoke(typedArray0);
        typedArray0.recycle();
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, int v1, Function1 function10, int v2, Object object0) {
    }
}

