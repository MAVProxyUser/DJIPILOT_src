package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;

public class BatteryVerticalProgressBar extends ProgressBar {
    private int dOX;
    private int dOY;
    private int dOZ;
    private int dPa;

    public BatteryVerticalProgressBar(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.widget.ProgressBar
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.widget.ProgressBar
    protected void onMeasure(int v, int v1) {
        synchronized(this) {
            super.onMeasure(v, v1);
        }
    }

    @Override  // android.widget.ProgressBar
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.ProgressBar
    public void setProgress(int v) {
    }

    @Override  // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable0) {
    }
}

