package com.mikepenz.iconics.utils;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build.VERSION;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.LayoutInflaterCompat;
import com.mikepenz.iconics.Iconics.Builder;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.context.IconicsLayoutInflater2;
import com.mikepenz.iconics.context.IconicsLayoutInflater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class IconicsExtensionsKt {
    public static final String Illllllllllllllll(CharSequence charSequence0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(textView0, "$this$buildIconics");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "block");
        Builder iconics$Builder0 = new Builder();
        function10.invoke(iconics$Builder0);
        iconics$Builder0.Wwwwwwwwwwww(textView0).build();
    }

    public static final Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spanned spanned0, Function1 function10) {
    }

    public static Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spanned spanned0, Function1 function10, int v, Object object0) {
    }

    public static final Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10, int v, Object object0) {
    }

    public static final Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    public static Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10, int v, Object object0) {
    }

    public static final Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, Function1 function10) {
    }

    public static Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, Function1 function10, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LayoutInflater layoutInflater0, AppCompatDelegate appCompatDelegate0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(layoutInflater0, "$this$setIconicsFactory");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(appCompatDelegate0, "appCompatDelegate");
        if(Build.VERSION.SDK_INT >= 26) {
            LayoutInflaterCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(layoutInflater0, new IconicsLayoutInflater2(appCompatDelegate0));
            return;
        }
        LayoutInflaterCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(layoutInflater0, new IconicsLayoutInflater(appCompatDelegate0));
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, Context context0, int v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, Context context0, int v, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, Context context0, int v, boolean z, int v1, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuInflater menuInflater0, Context context0, int v, Menu menu0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuInflater menuInflater0, Context context0, int v, Menu menu0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuInflater menuInflater0, Context context0, int v, Menu menu0, boolean z, int v1, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Button button0, Function1 function10) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Button button0, Function1 function10, int v, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Function1 function10, int v, Object object0) {
    }

    public static final IconicsDrawable[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, Function1 function10) {
    }

    public static final void bW(View view0) {
    }

    public static final ContextWrapper cm(Context context0) {
    }

    public static final String sG(String s) {
    }

    public static final String sH(String s) {
    }
}

