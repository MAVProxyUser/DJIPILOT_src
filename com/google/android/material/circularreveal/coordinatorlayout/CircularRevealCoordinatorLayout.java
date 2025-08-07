package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget.RevealInfo;
import com.google.android.material.circularreveal.CircularRevealWidget;

public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements CircularRevealWidget {
    private final CircularRevealHelper helper;

    public CircularRevealCoordinatorLayout(Context context0) {
    }

    public CircularRevealCoordinatorLayout(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealHelper$Delegate
    public void actualDraw(Canvas canvas0) {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealHelper$Delegate
    public boolean actualIsOpaque() {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget
    public void buildCircularRevealCache() {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget
    public void destroyCircularRevealCache() {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget, android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget
    public Drawable getCircularRevealOverlayDrawable() {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget
    public int getCircularRevealScrimColor() {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget
    public RevealInfo getRevealInfo() {
        return this.helper.getRevealInfo();
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget, android.view.View
    public boolean isOpaque() {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget
    public void setCircularRevealOverlayDrawable(Drawable drawable0) {
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget
    public void setCircularRevealScrimColor(int v) {
        this.helper.setCircularRevealScrimColor(v);
    }

    @Override  // com.google.android.material.circularreveal.CircularRevealWidget
    public void setRevealInfo(RevealInfo circularRevealWidget$RevealInfo0) {
        this.helper.setRevealInfo(circularRevealWidget$RevealInfo0);
    }
}

