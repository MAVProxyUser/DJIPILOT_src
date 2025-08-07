package com.dji.industry.pilot.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import dji.publics.widget.DJIVSeekBar;

public class OffsetVSeekBar extends DJIVSeekBar {
    private Rect aNW;
    private int fmJ;
    private int fmK;
    private Paint mPaint;

    public OffsetVSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    private void amQ() {
    }

    @Override  // dji.publics.widget.DJIVSeekBar
    public void ay(int v, int v1) {
    }

    private void bPA() {
    }

    @Override  // dji.publics.widget.DJIVSeekBar
    public void onDraw(Canvas canvas0) {
    }

    @Override  // dji.publics.widget.DJIVSeekBar
    public void setProgressDrawable(Drawable drawable0) {
    }

    @Override  // dji.publics.widget.DJIVSeekBar
    public void setThumb(Drawable drawable0) {
        super.setThumb(drawable0);
        this.bPA();
    }
}

