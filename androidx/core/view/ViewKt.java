package androidx.core.view;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class ViewKt {
    public static final boolean OO0(View view0) {
    }

    public static final boolean OO00(View view0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(view0, "$this$isVisible");
        return view0.getVisibility() == 0;
    }

    public static final int QQOOO(View view0) {
    }

    public static final int QQOOOO(View view0) {
    }

    public static final int QQOOOOO(View view0) {
    }

    public static final int QQOOOOOO(View view0) {
    }

    public static final int QQOOOOOOO(View view0) {
    }

    public static final int QQOOOOOOOO(View view0) {
    }

    public static final boolean QQOOOOOOOOO(View view0) {
    }

    public static final void Wwwwwwwwww(View view0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(view0, "$this$setPadding");
        view0.setPadding(v, v, v, v);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Function1 function10) {
    }

    public static final OneShotPreDrawListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(view0, "$this$doOnPreDraw");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "action");
        OneShotPreDrawListener oneShotPreDrawListener0 = OneShotPreDrawListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, new ViewKt.doOnPreDraw.1(view0, function10));
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(oneShotPreDrawListener0, "OneShotPreDrawListener.add(this) { action(this) }");
        return oneShotPreDrawListener0;
    }

    public static final Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, long v, Function0 function00) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = view0.getPaddingLeft();
        }
        if((v4 & 2) != 0) {
            v1 = view0.getPaddingTop();
        }
        if((v4 & 4) != 0) {
            v2 = view0.getPaddingRight();
        }
        if((v4 & 8) != 0) {
            v3 = view0.getPaddingBottom();
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(view0, "$this$updatePadding");
        view0.setPadding(v, v1, v2, v3);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Function1 function10) {
    }

    public static final Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Bitmap.Config bitmap$Config0) {
    }

    public static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Bitmap.Config bitmap$Config0, int v, Object object0) {
    }

    public static final Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, long v, Function0 function00) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3, int v4, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(view0, "$this$doOnNextLayout");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "action");
        view0.addOnLayoutChangeListener(new ViewKt.doOnNextLayout.1(function10));
    }
}

