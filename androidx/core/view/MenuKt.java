package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

public final class MenuKt {
    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
    }

    public static final Iterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(menu0, "$this$iterator");
        return new MenuKt.iterator.1(menu0);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(menu0, "$this$isNotEmpty");
        return menu0.size() != 0;
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(menu0, "$this$isEmpty");
        return menu0.size() == 0;
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, MenuItem menuItem0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(menu0, "$this$minusAssign");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(menuItem0, "item");
        menu0.removeItem(menuItem0.getItemId());
    }

    public static final MenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, int v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(menu0, "$this$forEach");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "action");
        int v = menu0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            MenuItem menuItem0 = menu0.getItem(v1);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(menuItem0, "getItem(index)");
            function10.invoke(menuItem0);
        }
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(menu0, "$this$forEachIndexed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function20, "action");
        int v = menu0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            MenuItem menuItem0 = menu0.getItem(v1);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(menuItem0, "getItem(index)");
            function20.invoke(Integer.valueOf(v1), menuItem0);
        }
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, MenuItem menuItem0) {
    }
}

