package com.jfeinstein.jazzyviewpager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

public class OutlineContainer extends FrameLayout implements Animatable {
    private static final long ANIMATION_DURATION;
    private static final long hVA;
    private final Runnable hVB;
    private Paint hVz;
    private float mAlpha;
    private final Interpolator mInterpolator;
    private boolean mIsRunning;
    private long mStartTime;

    public OutlineContainer(Context context0) {
    }

    public OutlineContainer(Context context0, AttributeSet attributeSet0) {
    }

    public OutlineContainer(Context context0, AttributeSet attributeSet0, int v) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutlineContainer outlineContainer0) {
    }

    static Interpolator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutlineContainer outlineContainer0) {
        return outlineContainer0.mInterpolator;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutlineContainer outlineContainer0, float f) {
        outlineContainer0.mAlpha = f;
        return f;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutlineContainer outlineContainer0) {
    }

    @Override  // android.view.ViewGroup
    protected void dispatchDraw(Canvas canvas0) {
    }

    private void init() {
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
    }

    public void setOutlineAlpha(float f) {
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        if(!this.mIsRunning) {
            return;
        }
        this.mIsRunning = false;
    }

    class com.jfeinstein.jazzyviewpager.OutlineContainer.1 implements Interpolator {
        final OutlineContainer hVC;

        com.jfeinstein.jazzyviewpager.OutlineContainer.1(OutlineContainer outlineContainer0) {
        }

        @Override  // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
        }
    }


    class com.jfeinstein.jazzyviewpager.OutlineContainer.2 implements Runnable {
        final OutlineContainer hVC;

        com.jfeinstein.jazzyviewpager.OutlineContainer.2(OutlineContainer outlineContainer0) {
        }

        @Override
        public void run() {
        }
    }

}

