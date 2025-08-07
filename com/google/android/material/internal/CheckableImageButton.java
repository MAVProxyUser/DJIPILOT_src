package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

public class CheckableImageButton extends AppCompatImageButton implements Checkable {
    private static final int[] DRAWABLE_STATE_CHECKED;
    private boolean checked;

    static {
        CheckableImageButton.DRAWABLE_STATE_CHECKED = new int[]{0x10100A0};
    }

    public CheckableImageButton(Context context0) {
    }

    public CheckableImageButton(Context context0, AttributeSet attributeSet0) {
    }

    public CheckableImageButton(Context context0, AttributeSet attributeSet0, int v) {

        class com.google.android.material.internal.CheckableImageButton.1 extends AccessibilityDelegateCompat {
            com.google.android.material.internal.CheckableImageButton.1(CheckableImageButton checkableImageButton0) {
            }

            @Override  // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
            }

            @Override  // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
            }
        }

    }

    @Override  // android.widget.Checkable
    public boolean isChecked() {
    }

    @Override  // android.widget.ImageView
    public int[] onCreateDrawableState(int v) {
    }

    @Override  // android.widget.Checkable
    public void setChecked(boolean z) {
    }

    @Override  // android.widget.Checkable
    public void toggle() {
    }
}

