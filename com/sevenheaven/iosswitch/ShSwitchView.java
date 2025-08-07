package com.sevenheaven.iosswitch;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

public class ShSwitchView extends View {
    public interface OnSwitchStateChangeListener {
        void oP(boolean arg1);
    }

    private static final int backgroundColor;
    private int centerX;
    private int centerY;
    private float cornerRadius;
    private static final int foregroundColor;
    private GestureDetector gestureDetector;
    private int height;
    private boolean izA;
    private RectF izB;
    private float izC;
    private float izD;
    private float izE;
    private int izF;
    private int izG;
    private RectF izH;
    private Path izI;
    private RectF izJ;
    private boolean izK;
    private boolean izL;
    private OnSwitchStateChangeListener izM;
    private static final long izl;
    private ValueAnimator izm;
    private ValueAnimator izn;
    private ValueAnimator izo;
    private GestureDetector.SimpleOnGestureListener izp;
    private static final int izq;
    private static final int izr;
    private Drawable izs;
    private RectF izt;
    private float izu;
    private float izv;
    private float izw;
    private float izx;
    private boolean izy;
    private boolean izz;
    private int outerStrokeWidth;
    private Paint paint;
    private int shadowSpace;
    private int tintColor;
    private int width;

    public ShSwitchView(Context context0) {
        this(context0, null);
    }

    public ShSwitchView(Context context0, AttributeSet attributeSet0) {
    }

    public ShSwitchView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Www(boolean z, boolean z1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
    }

    static OnSwitchStateChangeListener Wwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
    }

    static ValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
        return shSwitchView0.izo;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
        return shSwitchView0.izA;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
    }

    static ValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
        return shSwitchView0.izn;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v, int v1) {
    }

    static ValueAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0, boolean z) {
        shSwitchView0.izy = z;
        return z;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4, Canvas canvas0, Paint paint0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShSwitchView shSwitchView0, boolean z) {
    }

    private void cFf() {

        class com.sevenheaven.iosswitch.ShSwitchView.2 implements ValueAnimator.AnimatorUpdateListener {
            final ShSwitchView izN;

            com.sevenheaven.iosswitch.ShSwitchView.2(ShSwitchView shSwitchView0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }


        class com.sevenheaven.iosswitch.ShSwitchView.3 implements ValueAnimator.AnimatorUpdateListener {
            final ShSwitchView izN;

            com.sevenheaven.iosswitch.ShSwitchView.3(ShSwitchView shSwitchView0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                float f = (float)(((Float)valueAnimator0.getAnimatedValue()));
                this.izN.setKnobExpandRate(f);
            }
        }


        class com.sevenheaven.iosswitch.ShSwitchView.4 implements ValueAnimator.AnimatorUpdateListener {
            final ShSwitchView izN;

            com.sevenheaven.iosswitch.ShSwitchView.4(ShSwitchView shSwitchView0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    public boolean cFg() {
    }

    float getInnerContentRate() {
    }

    float getKnobExpandRate() {
    }

    float getKnobMoveRate() {
    }

    public OnSwitchStateChangeListener getOnSwitchStateChangeListener() {
    }

    public int getTintColor() {
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        float f = this.izD / 2.0f * this.izC;
        float f1 = this.izE / 2.0f * this.izC;
        this.izB.left = ((float)this.centerX) - f;
        this.izB.top = ((float)this.centerY) - f1;
        this.izB.right = ((float)this.centerX) + f;
        this.izB.bottom = ((float)this.centerY) + f1;
        float f2 = this.izv + (this.izu - this.izv) * this.izw;
        if((this.izt.left + this.izt.width() / 2.0f > ((float)this.centerX))) {
            this.izt.left = this.izt.right - f2;
        }
        else {
            this.izt.right = this.izt.left + f2;
        }
        float f3 = this.izt.width();
        this.izG = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.izx, 0xFFCCCCCC, this.tintColor);
        this.izt.left = ((float)(this.shadowSpace + this.outerStrokeWidth)) + (((float)this.width) - f3 - ((float)((this.shadowSpace + this.outerStrokeWidth) * 2))) * this.izx;
        this.izt.right = this.izt.left + f3;
        this.paint.setColor(this.izG);
        this.paint.setStyle(Paint.Style.FILL);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((float)this.shadowSpace), ((float)this.shadowSpace), ((float)(this.width - this.shadowSpace)), ((float)(this.height - this.shadowSpace)), this.cornerRadius, canvas0, this.paint);
        this.paint.setColor(0xFFF5F5F5);
        canvas0.drawRoundRect(this.izB, this.izB.height() / 2.0f, this.izB.height() / 2.0f, this.paint);
        this.paint.setShadowLayer(2.0f, 0.0f, ((float)(this.shadowSpace / 2)), (this.isEnabled() ? 0x20000000 : 0x10000000));
        canvas0.drawRoundRect(this.izt, this.cornerRadius - ((float)this.outerStrokeWidth), this.cornerRadius - ((float)this.outerStrokeWidth), this.paint);
        this.paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        this.paint.setColor(0xFFCCCCCC);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(1.0f);
        canvas0.drawRoundRect(this.izt, this.cornerRadius - ((float)this.outerStrokeWidth), this.cornerRadius - ((float)this.outerStrokeWidth), this.paint);
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    void setInnerContentRate(float f) {
        this.izC = f;
        this.invalidate();
    }

    void setKnobExpandRate(float f) {
    }

    void setKnobMoveRate(float f) {
    }

    public void setOn(boolean z) {
    }

    public void setOnSwitchStateChangeListener(OnSwitchStateChangeListener shSwitchView$OnSwitchStateChangeListener0) {
    }

    public void setTintColor(int v) {
    }

    class com.sevenheaven.iosswitch.ShSwitchView.1 extends GestureDetector.SimpleOnGestureListener {
        final ShSwitchView izN;

        com.sevenheaven.iosswitch.ShSwitchView.1(ShSwitchView shSwitchView0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public void onShowPress(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent0) {
        }
    }

}

