package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

public class VisibilityAwareImageButton extends ImageButton {
    private int userSetVisibility;

    public VisibilityAwareImageButton(Context context0) {
        this(context0, null);
    }

    public VisibilityAwareImageButton(Context context0, AttributeSet attributeSet0) {
    }

    public VisibilityAwareImageButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public final int getUserSetVisibility() {
        return this.userSetVisibility;
    }

    public final void internalSetVisibility(int v, boolean z) {
    }

    @Override  // android.widget.ImageView
    public void setVisibility(int v) {
        this.internalSetVisibility(v, true);
    }
}

