package com.mikepenz.iconics.context;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater.Factory2;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import kotlin.jvm.internal.Intrinsics;

public final class IconicsLayoutInflater2 implements LayoutInflater.Factory2 {
    private final AppCompatDelegate ivo;

    public IconicsLayoutInflater2(AppCompatDelegate appCompatDelegate0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(appCompatDelegate0, "appCompatDelegate");
        super();
        this.ivo = appCompatDelegate0;
    }

    @Override  // android.view.LayoutInflater$Factory2
    public View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.LayoutInflater$Factory
    public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "name");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(attributeSet0, "attrs");
        return IconicsFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ivo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, s, context0, attributeSet0), context0, attributeSet0);
    }
}

