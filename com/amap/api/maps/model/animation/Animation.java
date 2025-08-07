package com.amap.api.maps.model.animation;

import android.view.animation.Interpolator;
import com.autonavi.amap.mapcore.animation.GLAnimation;

public abstract class Animation {
    public interface AnimationListener {
        void onAnimationEnd();

        void onAnimationStart();
    }

    public static final int FILL_MODE_BACKWARDS;
    public static final int FILL_MODE_FORWARDS;
    public static final int INFINITE;
    public static final int RESTART;
    public static final int REVERSE;
    private int a;
    public GLAnimation glAnimation;

    private void a(boolean z) {
        GLAnimation gLAnimation0 = this.glAnimation;
        if(gLAnimation0 != null) {
            gLAnimation0.setFillEnabled(z);
        }
    }

    private void b(boolean z) {
    }

    private void c(boolean z) {
    }

    public int getFillMode() {
    }

    public int getRepeatCount() {
        return this.glAnimation == null ? 0 : this.glAnimation.getRepeatCount();
    }

    public int getRepeatMode() {
    }

    public void setAnimationListener(AnimationListener animation$AnimationListener0) {
    }

    public abstract void setDuration(long arg1);

    public void setFillMode(int v) {
        this.a = v;
        if(this.a == 0) {
            this.b(true);
            this.c(false);
            this.a(false);
            return;
        }
        this.b(false);
        this.a(true);
        this.c(true);
    }

    public abstract void setInterpolator(Interpolator arg1);

    public void setRepeatCount(int v) {
    }

    public void setRepeatMode(int v) {
    }
}

