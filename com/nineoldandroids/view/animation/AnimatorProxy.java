package com.nineoldandroids.view.animation;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

public final class AnimatorProxy extends Animation {
    private final Matrix Pr;
    private final WeakReference YL;
    private float aNg;
    private float aNh;
    private float aNj;
    private float aNk;
    private float aNl;
    private float aNm;
    private final Camera hVr;
    public static final boolean izg;
    private static final WeakHashMap izh;
    private boolean izi;
    private final RectF izj;
    private final RectF izk;
    private float mAlpha;
    private float mPivotX;
    private float mPivotY;
    private float mScaleX;

    static {
    }

    private AnimatorProxy(View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Matrix matrix0, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, View view0) {
        rectF0.set(0.0f, 0.0f, ((float)view0.getWidth()), ((float)view0.getHeight()));
        this.Pr.reset();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Pr, view0);
        this.Pr.mapRect(rectF0);
        rectF0.offset(((float)view0.getLeft()), ((float)view0.getTop()));
        if((rectF0.right < rectF0.left)) {
            float f = rectF0.right;
            rectF0.right = rectF0.left;
            rectF0.left = f;
        }
        if((rectF0.bottom < rectF0.top)) {
            float f1 = rectF0.top;
            rectF0.top = rectF0.bottom;
            rectF0.bottom = f1;
        }
    }

    @Override  // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation0) {
    }

    private void cFd() {
        View view0 = (View)this.YL.get();
        if(view0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.izj, view0);
        }
    }

    private void cFe() {
        View view0 = (View)this.YL.get();
        if(view0 != null && view0.getParent() != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.izk, view0);
            this.izk.union(this.izj);
            ((View)view0.getParent()).invalidate(((int)Math.floor(this.izk.left)), ((int)Math.floor(this.izk.top)), ((int)Math.ceil(this.izk.right)), ((int)Math.ceil(this.izk.bottom)));
        }
    }

    public static AnimatorProxy cb(View view0) {
    }

    public float getAlpha() {
    }

    public float getPivotX() {
    }

    public float getPivotY() {
    }

    public float getRotation() {
        return this.aNm;
    }

    public float getRotationX() {
    }

    public float getRotationY() {
    }

    public float getScaleX() {
    }

    public float getScaleY() {
    }

    public int getScrollX() {
    }

    public int getScrollY() {
        View view0 = (View)this.YL.get();
        return view0 == null ? 0 : view0.getScrollY();
    }

    public float getTranslationX() {
        return this.aNg;
    }

    public float getTranslationY() {
    }

    public float getX() {
    }

    public float getY() {
    }

    public void setAlpha(float f) {
    }

    public void setPivotX(float f) {
        if(!this.izi || this.mPivotX != f) {
            this.cFd();
            this.izi = true;
            this.mPivotX = f;
            this.cFe();
        }
    }

    public void setPivotY(float f) {
    }

    public void setRotation(float f) {
    }

    public void setRotationX(float f) {
        if(this.aNk != f) {
            this.cFd();
            this.aNk = f;
            this.cFe();
        }
    }

    public void setRotationY(float f) {
        if(this.aNl != f) {
            this.cFd();
            this.aNl = f;
            this.cFe();
        }
    }

    public void setScaleX(float f) {
        if(this.mScaleX != f) {
            this.cFd();
            this.mScaleX = f;
            this.cFe();
        }
    }

    public void setScaleY(float f) {
    }

    public void setScrollX(int v) {
        View view0 = (View)this.YL.get();
        if(view0 != null) {
            view0.scrollTo(v, view0.getScrollY());
        }
    }

    public void setScrollY(int v) {
    }

    public void setTranslationX(float f) {
        if(this.aNg != f) {
            this.cFd();
            this.aNg = f;
            this.cFe();
        }
    }

    public void setTranslationY(float f) {
    }

    public void setX(float f) {
    }

    public void setY(float f) {
    }
}

