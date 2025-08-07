package me.zhanghai.android.materialprogressbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable.ConstantState;

public class IndeterminateCircularProgressDrawable extends BaseIndeterminateProgressDrawable implements MaterialProgressDrawable {
    static class RingPathTransform {
        public float mTrimPathEnd;
        public float mTrimPathOffset;
        public float mTrimPathStart;

        private RingPathTransform() {
        }

        RingPathTransform(me.zhanghai.android.materialprogressbar.IndeterminateCircularProgressDrawable.1 indeterminateCircularProgressDrawable$10) {
        }

        public void setTrimPathEnd(float f) {
        }

        public void setTrimPathOffset(float f) {
        }

        public void setTrimPathStart(float f) {
        }
    }

    static class RingRotation {
        private float mRotation;

        private RingRotation() {
        }

        RingRotation(me.zhanghai.android.materialprogressbar.IndeterminateCircularProgressDrawable.1 indeterminateCircularProgressDrawable$10) {
        }

        static float access$200(RingRotation indeterminateCircularProgressDrawable$RingRotation0) {
        }

        public void setRotation(float f) {
            this.mRotation = f;
        }
    }

    private static final int PADDED_INTRINSIC_SIZE_DP;
    private static final int PROGRESS_INTRINSIC_SIZE_DP;
    private static final RectF RECT_BOUND;
    private static final RectF RECT_PADDED_BOUND;
    private static final RectF RECT_PROGRESS;
    private int mPaddedIntrinsicSize;
    private int mProgressIntrinsicSize;
    private RingPathTransform mRingPathTransform;
    private RingRotation mRingRotation;

    static {
        IndeterminateCircularProgressDrawable.RECT_BOUND = new RectF(-21.0f, -21.0f, 21.0f, 21.0f);
        IndeterminateCircularProgressDrawable.RECT_PADDED_BOUND = new RectF(-24.0f, -24.0f, 24.0f, 24.0f);
        IndeterminateCircularProgressDrawable.RECT_PROGRESS = new RectF(-19.0f, -19.0f, 19.0f, 19.0f);
    }

    public IndeterminateCircularProgressDrawable(Context context0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable
    public void draw(Canvas canvas0) {
    }

    private void drawRing(Canvas canvas0, Paint paint0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public int getAlpha() {
        return super.getAlpha();
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public ColorFilter getColorFilter() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public Drawable.ConstantState getConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    private int getIntrinsicSize() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public int getOpacity() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseProgressDrawable
    public boolean getUseIntrinsicPadding() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable
    public boolean isRunning() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public boolean isStateful() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onDraw(Canvas canvas0, int v, int v1, Paint paint0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onPreparePaint(Paint paint0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void setAlpha(int v) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void setTint(int v) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseProgressDrawable
    public void setUseIntrinsicPadding(boolean z) {
        super.setUseIntrinsicPadding(z);
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable
    public void start() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable
    public void stop() {
    }

    class me.zhanghai.android.materialprogressbar.IndeterminateCircularProgressDrawable.1 {
    }

}

