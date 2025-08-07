package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ScrimInsetsFrameLayout extends FrameLayout {
    Drawable insetForeground;
    Rect insets;
    private Rect tempRect;

    public ScrimInsetsFrameLayout(Context context0) {
    }

    public ScrimInsetsFrameLayout(Context context0, AttributeSet attributeSet0) {
    }

    public ScrimInsetsFrameLayout(Context context0, AttributeSet attributeSet0, int v) {

        class com.google.android.material.internal.ScrimInsetsFrameLayout.1 implements OnApplyWindowInsetsListener {
            com.google.android.material.internal.ScrimInsetsFrameLayout.1() {
                ScrimInsetsFrameLayout.this = scrimInsetsFrameLayout0;
                super();
            }

            @Override  // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view0, WindowInsetsCompat windowInsetsCompat0) {
                if(ScrimInsetsFrameLayout.this.insets == null) {
                    ScrimInsetsFrameLayout.this.insets = new Rect();
                }
                ScrimInsetsFrameLayout.this.insets.set(windowInsetsCompat0.getSystemWindowInsetLeft(), windowInsetsCompat0.getSystemWindowInsetTop(), windowInsetsCompat0.getSystemWindowInsetRight(), windowInsetsCompat0.getSystemWindowInsetBottom());
                ScrimInsetsFrameLayout.this.onInsetsChanged(windowInsetsCompat0);
                boolean z = !windowInsetsCompat0.hasSystemWindowInsets() || ScrimInsetsFrameLayout.this.insetForeground == null;
                ScrimInsetsFrameLayout.this.setWillNotDraw(z);
                ViewCompat.Wwww(ScrimInsetsFrameLayout.this);
                return windowInsetsCompat0.hA();
            }
        }

    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    protected void onInsetsChanged(WindowInsetsCompat windowInsetsCompat0) {
    }
}

