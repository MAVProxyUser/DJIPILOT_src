package androidx.core.view;

import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

public final class ViewGroupKt {
    public static final Sequence Wwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public static final Iterator Wwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(viewGroup0, "$this$size");
        return viewGroup0.getChildCount();
    }

    public static final View Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(viewGroup$MarginLayoutParams0, "$this$setMargins");
        viewGroup$MarginLayoutParams0.setMargins(v, v, v, v);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1, int v2, int v3) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(viewGroup$MarginLayoutParams0, "$this$updateMarginsRelative");
        viewGroup$MarginLayoutParams0.setMarginStart(v);
        viewGroup$MarginLayoutParams0.topMargin = v1;
        viewGroup$MarginLayoutParams0.setMarginEnd(v2);
        viewGroup$MarginLayoutParams0.bottomMargin = v3;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = viewGroup$MarginLayoutParams0.getMarginStart();
        }
        if((v4 & 2) != 0) {
            v1 = viewGroup$MarginLayoutParams0.topMargin;
        }
        if((v4 & 4) != 0) {
            v2 = viewGroup$MarginLayoutParams0.getMarginEnd();
        }
        if((v4 & 8) != 0) {
            v3 = viewGroup$MarginLayoutParams0.bottomMargin;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(viewGroup$MarginLayoutParams0, "$this$updateMarginsRelative");
        viewGroup$MarginLayoutParams0.setMarginStart(v);
        viewGroup$MarginLayoutParams0.topMargin = v1;
        viewGroup$MarginLayoutParams0.setMarginEnd(v2);
        viewGroup$MarginLayoutParams0.bottomMargin = v3;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(viewGroup0, "$this$plusAssign");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(view0, "view");
        viewGroup0.addView(view0);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1, int v2, int v3) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(viewGroup$MarginLayoutParams0, "$this$updateMargins");
        viewGroup$MarginLayoutParams0.setMargins(v, v1, v2, v3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1, int v2, int v3, int v4, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Function2 function20) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, View view0) {
    }
}

