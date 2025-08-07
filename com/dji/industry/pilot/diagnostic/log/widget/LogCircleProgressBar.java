package com.dji.industry.pilot.diagnostic.log.widget;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.R.styleable;

public class LogCircleProgressBar extends View {
    private RectF cgH;
    private Paint diY;
    private Paint diZ;
    private Paint dja;
    private int djb;
    private int djc;
    private Drawable djd;
    private int dje;
    private int djf;
    private int djg;
    private int mBackgroundColor;

    public LogCircleProgressBar(Context context0) {
        this(context0, null);
    }

    public LogCircleProgressBar(Context context0, AttributeSet attributeSet0) {
    }

    public LogCircleProgressBar(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mBackgroundColor = -1;
        this.djb = 0xFFD8D8D8;
        this.djc = 0xFF199FFF;
        this.dje = 20;
        this.djf = 5;
        this.djg = 0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.LogCircleProgressBar, v, 0);
        this.mBackgroundColor = typedArray0.getColor(1, this.mBackgroundColor);
        this.djb = typedArray0.getColor(0, this.djb);
        this.djc = typedArray0.getColor(4, this.djc);
        this.dje = typedArray0.getDimensionPixelSize(5, this.QQOOOOOOOO(((float)this.dje)));
        this.djf = typedArray0.getDimensionPixelSize(3, this.QQOOOOOOOO(((float)this.djf)));
        this.djd = typedArray0.getDrawable(2);
        typedArray0.recycle();
        this.anG();
    }

    private int QQOOOOOOOO(float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCircleProgressBar logCircleProgressBar0, int v) {
    }

    private void anG() {
    }

    private int lR(int v) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    public void setProgress(int v) {

        class com.dji.industry.pilot.diagnostic.log.widget.LogCircleProgressBar.1 implements ValueAnimator.AnimatorUpdateListener {
            final LogCircleProgressBar djh;

            com.dji.industry.pilot.diagnostic.log.widget.LogCircleProgressBar.1(LogCircleProgressBar logCircleProgressBar0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }
}

