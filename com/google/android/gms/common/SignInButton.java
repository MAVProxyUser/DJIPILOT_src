package com.google.android.gms.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;

public final class SignInButton extends FrameLayout implements View.OnClickListener {
    public @interface ButtonSize {
    }

    public @interface ColorScheme {
    }

    public static final int COLOR_AUTO;
    public static final int COLOR_DARK;
    public static final int COLOR_LIGHT;
    public static final int SIZE_ICON_ONLY;
    public static final int SIZE_STANDARD;
    public static final int SIZE_WIDE;
    private int mColor;
    private int mSize;
    private View zaas;
    private View.OnClickListener zaat;

    public SignInButton(Context context0) {
    }

    public SignInButton(Context context0, AttributeSet attributeSet0) {
    }

    public SignInButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        View.OnClickListener view$OnClickListener0 = this.zaat;
        if(view$OnClickListener0 != null && view0 == this.zaas) {
            view$OnClickListener0.onClick(this);
        }
    }

    public final void setColorScheme(int v) {
    }

    @Override  // android.view.View
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        this.zaas.setEnabled(z);
    }

    @Override  // android.view.View
    public final void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.zaat = view$OnClickListener0;
        View view0 = this.zaas;
        if(view0 != null) {
            view0.setOnClickListener(this);
        }
    }

    public final void setScopes(Scope[] arr_scope) {
    }

    public final void setSize(int v) {
        this.setStyle(v, this.mColor);
    }

    public final void setStyle(int v, int v1) {
    }

    public final void setStyle(int v, int v1, Scope[] arr_scope) {
    }
}

