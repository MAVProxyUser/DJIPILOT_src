package com.dji.industry.pilot.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.SeekBar;

public class OffsetSeekBar extends SeekBar {
    private Rect aNW;
    private int fmJ;
    private int fmK;
    private Paint mPaint;

    public OffsetSeekBar(Context context0) {
    }

    public OffsetSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    public OffsetSeekBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    public OffsetSeekBar(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.amQ();
    }

    private void amQ() {
    }

    @Override  // android.widget.AbsSeekBar
    protected void onDraw(Canvas canvas0) {
        synchronized(this) {
            this.aNW.set(this.getThumbOffset(), this.getHeight() / 2 - this.fmJ / 2, this.getWidth() - this.getThumbOffset(), this.getHeight() / 2 + this.fmJ / 2);
            this.mPaint.setColor(0);
            canvas0.drawRect(this.aNW, this.mPaint);
            if(this.getProgress() > this.getMax() / 2) {
                this.aNW.set(this.getWidth() / 2, this.getHeight() / 2 - this.fmJ / 2, this.getThumb().getBounds().left, this.getHeight() / 2 + this.fmJ / 2);
                this.mPaint.setColor(this.fmK);
                canvas0.drawRect(this.aNW, this.mPaint);
            }
            if(this.getProgress() < this.getMax() / 2) {
                this.aNW.set(this.getThumb().getBounds().left, this.getHeight() / 2 - this.fmJ / 2, this.getWidth() / 2, this.getHeight() / 2 + this.fmJ / 2);
                this.mPaint.setColor(this.fmK);
                canvas0.drawRect(this.aNW, this.mPaint);
            }
            super.onDraw(canvas0);
        }
    }

    @Override  // android.widget.AbsSeekBar
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }
}

