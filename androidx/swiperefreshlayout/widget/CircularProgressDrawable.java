package androidx.swiperefreshlayout.widget;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;

public class CircularProgressDrawable extends Drawable implements Animatable {
    public @interface ProgressDrawableSize {
    }

    static class Ring {
        int SM;
        final RectF aKK;
        final Paint aKL;
        final Paint aKM;
        float aKN;
        float aKO;
        int aKP;
        float aKQ;
        float aKR;
        float aKS;
        Path aKT;
        float aKU;
        float aKV;
        int aKW;
        int aKX;
        int mAlpha;
        int[] mColors;
        final Paint mPaint;
        float mRotation;
        boolean mShowArrow;
        float mStrokeWidth;

        Ring() {
            this.aKK = new RectF();
            this.mPaint = new Paint();
            this.aKL = new Paint();
            this.aKM = new Paint();
            this.aKN = 0.0f;
            this.aKO = 0.0f;
            this.mRotation = 0.0f;
            this.mStrokeWidth = 5.0f;
            this.aKU = 1.0f;
            this.mAlpha = 0xFF;
            this.mPaint.setStrokeCap(Paint.Cap.SQUARE);
            this.mPaint.setAntiAlias(true);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.aKL.setStyle(Paint.Style.FILL);
            this.aKL.setAntiAlias(true);
            this.aKM.setColor(0);
        }

        void Illllllllllllllllll(float f) {
        }

        void Illlllllllllllllllll(float f) {
        }

        void Illlllllllllllllllllll(float f) {
            if(f != this.aKU) {
                this.aKU = f;
            }
        }

        void Illllllllllllllllllllll(float f) {
        }

        void OO0(boolean z) {
        }

        void Wwwwwwwwwwwww(float f, float f1) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, RectF rectF0) {
        }

        void draw(Canvas canvas0, Rect rect0) {
        }

        int getAlpha() {
        }

        float getArrowHeight() {
        }

        float getArrowWidth() {
        }

        int getBackgroundColor() {
        }

        int[] getColors() {
        }

        float getRotation() {
        }

        Paint.Cap getStrokeCap() {
            return this.mPaint.getStrokeCap();
        }

        float getStrokeWidth() {
        }

        float pX() {
            return this.aKV;
        }

        float pZ() {
            return this.aKU;
        }

        float qa() {
        }

        float qb() {
        }

        int qf() {
        }

        int qg() {
        }

        void qh() {
        }

        float qi() {
            return this.aKQ;
        }

        float qj() {
        }

        int qk() {
        }

        boolean ql() {
        }

        float qm() {
        }

        void qn() {
        }

        void qo() {
        }

        void setAlpha(int v) {
        }

        void setBackgroundColor(int v) {
        }

        void setColor(int v) {
        }

        void setColorFilter(ColorFilter colorFilter0) {
            this.mPaint.setColorFilter(colorFilter0);
        }

        void setColorIndex(int v) {
        }

        void setColors(int[] arr_v) {
        }

        void setRotation(float f) {
        }

        void setStrokeCap(Paint.Cap paint$Cap0) {
        }

        void setStrokeWidth(float f) {
        }
    }

    private static final int ANIMATION_DURATION;
    public static final int DEFAULT;
    private static final float aKA;
    private static final float aKB;
    private final Ring aKC;
    private static final float aKD;
    private static final float aKE;
    private static final float aKF;
    float aKG;
    boolean aKH;
    private static final Interpolator aKn;
    private static final Interpolator aKo;
    public static final int aKp;
    private static final float aKq;
    private static final float aKr;
    private static final int aKs;
    private static final int aKt;
    private static final float aKu;
    private static final float aKv;
    private static final int aKw;
    private static final int aKx;
    private static final int[] aKy;
    private static final float aKz;
    private Animator ana;
    private Resources mResources;
    private float mRotation;

    static {
    }

    public CircularProgressDrawable(Context context0) {
    }

    public void Illllllllllllllllllll(float f) {
    }

    public void Illlllllllllllllllllll(float f) {
    }

    public void Illllllllllllllllllllll(float f) {
    }

    public void OO00(boolean z) {
    }

    public void Wwwwwwwwwwww(float f, float f1) {
    }

    public void Wwwwwwwwwwwww(float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
        float f4 = this.mResources.getDisplayMetrics().density;
        this.aKC.setStrokeWidth(f1 * f4);
        this.aKC.Illllllllllllllllllllll(f * f4);
        this.aKC.setColorIndex(0);
        this.aKC.Wwwwwwwwwwwww(f2 * f4, f3 * f4);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Ring circularProgressDrawable$Ring0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v, int v1) {
        int v2 = v >> 24 & 0xFF;
        int v3 = v >> 16 & 0xFF;
        int v4 = v >> 8 & 0xFF;
        return v2 + ((int)(((float)((v1 >> 24 & 0xFF) - v2)) * f)) << 24 | v3 + ((int)(((float)((v1 >> 16 & 0xFF) - v3)) * f)) << 16 | v4 + ((int)(((float)((v1 >> 8 & 0xFF) - v4)) * f)) << 8 | (v & 0xFF) + ((int)(f * ((float)((v1 & 0xFF) - (v & 0xFF)))));
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Ring circularProgressDrawable$Ring0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, Ring circularProgressDrawable$Ring0, boolean z) {
        float f4;
        float f3;
        if(this.aKH) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, circularProgressDrawable$Ring0);
            return;
        }
        if(((f != 1.0f)) || (z)) {
            float f1 = circularProgressDrawable$Ring0.qm();
            if((f < 0.5f)) {
                float f2 = circularProgressDrawable$Ring0.qi();
                f3 = CircularProgressDrawable.aKo.getInterpolation(f / 0.5f) * 0.79f + 0.01f + f2;
                f4 = f2;
            }
            else {
                f3 = circularProgressDrawable$Ring0.qi() + 0.79f;
                f4 = f3 - ((1.0f - CircularProgressDrawable.aKo.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f + 0.01f);
            }
            float f5 = (f + this.aKG) * 216.0f;
            circularProgressDrawable$Ring0.Illlllllllllllllllll(f4);
            circularProgressDrawable$Ring0.Illllllllllllllllll(f3);
            circularProgressDrawable$Ring0.setRotation(f1 + 0.21f * f);
            this.setRotation(f5);
        }
    }

    public void ck(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
    }

    public float getArrowHeight() {
    }

    public float getArrowWidth() {
    }

    public int getBackgroundColor() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    private float getRotation() {
    }

    public Paint.Cap getStrokeCap() {
        return this.aKC.getStrokeCap();
    }

    public float getStrokeWidth() {
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
    }

    public float pX() {
        return this.aKC.pX();
    }

    public boolean pY() {
    }

    public float pZ() {
    }

    public float qa() {
    }

    public float qb() {
    }

    public float qc() {
    }

    public int[] qd() {
        return this.aKC.getColors();
    }

    private void qe() {

        class androidx.swiperefreshlayout.widget.CircularProgressDrawable.1 implements ValueAnimator.AnimatorUpdateListener {
            final Ring aKI;
            final CircularProgressDrawable aKJ;

            androidx.swiperefreshlayout.widget.CircularProgressDrawable.1(CircularProgressDrawable circularProgressDrawable0, Ring circularProgressDrawable$Ring0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }


        class androidx.swiperefreshlayout.widget.CircularProgressDrawable.2 implements Animator.AnimatorListener {
            final Ring aKI;
            final CircularProgressDrawable aKJ;

            androidx.swiperefreshlayout.widget.CircularProgressDrawable.2(Ring circularProgressDrawable$Ring0) {
                CircularProgressDrawable.this = circularProgressDrawable0;
                this.aKI = circularProgressDrawable$Ring0;
                super();
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationRepeat(Animator animator0) {
            }

            @Override  // android.animation.Animator$AnimatorListener
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    public void setBackgroundColor(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    public void setColorSchemeColors(int[] arr_v) {
    }

    private void setRotation(float f) {
        this.mRotation = f;
    }

    public void setStrokeCap(Paint.Cap paint$Cap0) {
    }

    public void setStrokeWidth(float f) {
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
        this.ana.cancel();
        this.aKC.qn();
        if(this.aKC.qb() != this.aKC.qa()) {
            this.aKH = true;
            this.ana.setDuration(666L);
            this.ana.start();
            return;
        }
        this.aKC.setColorIndex(0);
        this.aKC.qo();
        this.ana.setDuration(0x534L);
        this.ana.start();
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        this.ana.cancel();
        this.setRotation(0.0f);
        this.aKC.OO0(false);
        this.aKC.setColorIndex(0);
        this.aKC.qo();
        this.invalidateSelf();
    }
}

