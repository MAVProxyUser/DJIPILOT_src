package com.google.android.material.card;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;

class MaterialCardViewHelper {
    private static final int DEFAULT_STROKE_VALUE;
    private final MaterialCardView materialCardView;
    private int strokeColor;
    private int strokeWidth;

    public MaterialCardViewHelper(MaterialCardView materialCardView0) {
        this.materialCardView = materialCardView0;
    }

    private void adjustContentPadding() {
    }

    private Drawable createForegroundDrawable() {
    }

    int getStrokeColor() {
    }

    int getStrokeWidth() {
    }

    public void loadFromAttributes(TypedArray typedArray0) {
    }

    void setStrokeColor(int v) {
    }

    void setStrokeWidth(int v) {
    }

    void updateForeground() {
        Drawable drawable0 = this.createForegroundDrawable();
        this.materialCardView.setForeground(drawable0);
    }
}

