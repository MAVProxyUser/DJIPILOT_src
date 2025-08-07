package com.mikepenz.iconics.view;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.jvm.internal.DefaultConstructorMarker;

public class IconicsImageButton extends IconicsImageView {
    public IconicsImageButton(Context context0) {
    }

    public IconicsImageButton(Context context0, AttributeSet attributeSet0) {
    }

    public IconicsImageButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public IconicsImageButton(Context context0, AttributeSet attributeSet0, int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
        if((v1 & 2) != 0) {
            attributeSet0 = (AttributeSet)0;
        }
        if((v1 & 4) != 0) {
            v = 0x1010048;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // android.widget.ImageView
    public CharSequence getAccessibilityClassName() {
    }

    @Override  // android.view.View
    protected boolean onSetAlpha(int v) {
    }
}

