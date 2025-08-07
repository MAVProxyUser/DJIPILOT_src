package com.google.android.material.card;

import android.content.Context;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;

public class MaterialCardView extends CardView {
    private final MaterialCardViewHelper cardViewHelper;

    public MaterialCardView(Context context0) {
    }

    public MaterialCardView(Context context0, AttributeSet attributeSet0) {
    }

    public MaterialCardView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public int getStrokeColor() {
    }

    public int getStrokeWidth() {
        return this.cardViewHelper.getStrokeWidth();
    }

    @Override  // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.cardViewHelper.updateForeground();
    }

    public void setStrokeColor(int v) {
        this.cardViewHelper.setStrokeColor(v);
    }

    public void setStrokeWidth(int v) {
        this.cardViewHelper.setStrokeWidth(v);
    }
}

