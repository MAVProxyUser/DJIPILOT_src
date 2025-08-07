package com.autonavi.amap.mapcore.animation;

import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import com.amap.api.maps.model.animation.Animation.AnimationListener;

public class GLAnimation implements Cloneable {
    public static final int ABSOLUTE;
    public static final int INFINITE;
    public static final int RELATIVE_TO_PARENT;
    public static final int RELATIVE_TO_SELF;
    public static final int RESTART;
    public static final int REVERSE;
    public static final int START_ON_FIRST_FRAME;
    public static final int ZORDER_BOTTOM;
    public static final int ZORDER_NORMAL;
    public static final int ZORDER_TOP;
    private int mBackgroundColor;
    boolean mCycleFlip;
    private boolean mDetachWallpaper;
    long mDuration;
    boolean mEnded;
    boolean mFillAfter;
    boolean mFillBefore;
    boolean mFillEnabled;
    boolean mInitialized;
    Interpolator mInterpolator;
    AnimationListener mListener;
    private Handler mListenerHandler;
    private boolean mMore;
    private Runnable mOnEnd;
    private Runnable mOnStart;
    private boolean mOneMoreTime;
    RectF mPreviousRegion;
    GLTransformation mPreviousTransformation;
    RectF mRegion;
    int mRepeatCount;
    int mRepeatMode;
    int mRepeated;
    private float mScaleFactor;
    long mStartOffset;
    long mStartTime;
    boolean mStarted;
    private int mZAdjustment;

    protected void applyTransformation(float f, GLTransformation gLTransformation0) {
    }

    public void cancel() {
        if((this.mStarted) && !this.mEnded) {
            this.fireAnimationEnd();
            this.mEnded = true;
        }
        this.mStartTime = 0x8000000000000000L;
        this.mOneMoreTime = false;
        this.mMore = false;
    }

    public GLAnimation clone() throws CloneNotSupportedException {
        GLAnimation gLAnimation0 = (GLAnimation)super.clone();
        gLAnimation0.mPreviousRegion = new RectF();
        gLAnimation0.mRegion = new RectF();
        gLAnimation0.mPreviousTransformation = new GLTransformation();
        return gLAnimation0;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public long computeDurationHint() {
    }

    public void detach() {
    }

    protected void ensureInterpolator() {
    }

    private void fireAnimationEnd() {
    }

    private void fireAnimationRepeat() {
    }

    private void fireAnimationStart() {
    }

    public int getBackgroundColor() {
    }

    public boolean getDetachWallpaper() {
        return this.mDetachWallpaper;
    }

    public long getDuration() {
    }

    public boolean getFillAfter() {
    }

    public boolean getFillBefore() {
        return this.mFillBefore;
    }

    public Interpolator getInterpolator() {
    }

    public void getInvalidateRegion(int v, int v1, int v2, int v3, RectF rectF0, Transformation transformation0) {
        RectF rectF1 = this.mRegion;
        RectF rectF2 = this.mPreviousRegion;
        rectF0.set(((float)v), ((float)v1), ((float)v2), ((float)v3));
        transformation0.getMatrix().mapRect(rectF0);
        rectF0.inset(-1.0f, -1.0f);
        rectF1.set(rectF0);
        rectF0.union(rectF2);
        rectF2.set(rectF1);
    }

    public int getRepeatCount() {
        return this.mRepeatCount;
    }

    public int getRepeatMode() {
        return this.mRepeatMode;
    }

    protected float getScaleFactor() {
        return this.mScaleFactor;
    }

    public long getStartOffset() {
    }

    public long getStartTime() {
        return this.mStartTime;
    }

    public boolean getTransformation(long v, GLTransformation gLTransformation0) {
    }

    public boolean getTransformation(long v, GLTransformation gLTransformation0, float f) {
    }

    public int getZAdjustment() {
        return this.mZAdjustment;
    }

    public boolean hasAlpha() {
    }

    public boolean hasEnded() {
    }

    protected boolean hasStarted() {
    }

    public void initialize() {
    }

    public void initializeInvalidateRegion(int v, int v1, int v2, int v3) {
    }

    public boolean isFillEnabled() {
    }

    public boolean isInitialized() {
    }

    public void reset() {
    }

    protected float resolveSize(int v, float f, int v1, int v2) {
    }

    public void restrictDuration(long v) {
    }

    public void scaleCurrentDuration(float f) {
    }

    public void setAnimationListener(AnimationListener animation$AnimationListener0) {
    }

    public void setBackgroundColor(int v) {
    }

    public void setDetachWallpaper(boolean z) {
    }

    public void setDuration(long v) {
    }

    public void setFillAfter(boolean z) {
    }

    public void setFillBefore(boolean z) {
    }

    public void setFillEnabled(boolean z) {
    }

    public void setInterpolator(Context context0, int v) {
    }

    public void setInterpolator(Interpolator interpolator0) {
    }

    public void setListenerHandler(Handler handler0) {

        class com.autonavi.amap.mapcore.animation.GLAnimation.1 implements Runnable {
            com.autonavi.amap.mapcore.animation.GLAnimation.1(GLAnimation gLAnimation0) {
            }

            @Override
            public void run() {
            }
        }


        class com.autonavi.amap.mapcore.animation.GLAnimation.2 implements Runnable {
            com.autonavi.amap.mapcore.animation.GLAnimation.2(GLAnimation gLAnimation0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void setRepeatCount(int v) {
    }

    public void setRepeatMode(int v) {
    }

    public void setStartOffset(long v) {
    }

    public void setStartTime(long v) {
        this.mStartTime = v;
        this.mEnded = false;
        this.mStarted = false;
        this.mCycleFlip = false;
        this.mRepeated = 0;
        this.mMore = true;
    }

    public void setZAdjustment(int v) {
    }

    public void start() {
    }

    public void startNow() {
    }

    public boolean willChangeBounds() {
    }

    public boolean willChangeTransformationMatrix() {
    }
}

