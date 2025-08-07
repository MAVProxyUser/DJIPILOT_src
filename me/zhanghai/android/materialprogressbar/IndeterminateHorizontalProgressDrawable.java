package me.zhanghai.android.materialprogressbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable.ConstantState;

public class IndeterminateHorizontalProgressDrawable extends BaseIndeterminateProgressDrawable implements MaterialProgressDrawable, ShowBackgroundDrawable {
    static class RectTransformX {
        public float mScaleX;
        public float mTranslateX;

        public RectTransformX(float f, float f1) {
        }

        public RectTransformX(RectTransformX indeterminateHorizontalProgressDrawable$RectTransformX0) {
        }

        public void setScaleX(float f) {
        }

        public void setTranslateX(float f) {
        }
    }

    private static final int PADDED_INTRINSIC_HEIGHT_DP;
    private static final int PROGRESS_INTRINSIC_HEIGHT_DP;
    private static final RectTransformX RECT_1_TRANSFORM_X;
    private static final RectTransformX RECT_2_TRANSFORM_X;
    private static final RectF RECT_BOUND;
    private static final RectF RECT_PADDED_BOUND;
    private static final RectF RECT_PROGRESS;
    private float mBackgroundAlpha;
    private int mPaddedIntrinsicHeight;
    private int mProgressIntrinsicHeight;
    private RectTransformX mRect1TransformX;
    private RectTransformX mRect2TransformX;
    private boolean mShowBackground;

    static {
        IndeterminateHorizontalProgressDrawable.RECT_BOUND = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);
        IndeterminateHorizontalProgressDrawable.RECT_PADDED_BOUND = new RectF(-180.0f, -4.0f, 180.0f, 4.0f);
        IndeterminateHorizontalProgressDrawable.RECT_PROGRESS = new RectF(-144.0f, -1.0f, 144.0f, 1.0f);
        IndeterminateHorizontalProgressDrawable.RECT_1_TRANSFORM_X = new RectTransformX(-522.599976f, 0.1f);
        IndeterminateHorizontalProgressDrawable.RECT_2_TRANSFORM_X = new RectTransformX(-197.600006f, 0.1f);
    }

    public IndeterminateHorizontalProgressDrawable(Context context0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseIndeterminateProgressDrawable
    public void draw(Canvas canvas0) {
    }

    private static void drawBackgroundRect(Canvas canvas0, Paint paint0) {
    }

    private static void drawProgressRect(Canvas canvas0, RectTransformX indeterminateHorizontalProgressDrawable$RectTransformX0, Paint paint0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public int getAlpha() {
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

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public int getOpacity() {
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public boolean getShowBackground() {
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
        paint0.setStyle(Paint.Style.FILL);
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void setAlpha(int v) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void setColorFilter(ColorFilter colorFilter0) {
        super.setColorFilter(colorFilter0);
    }

    @Override  // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public void setShowBackground(boolean z) {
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
}

