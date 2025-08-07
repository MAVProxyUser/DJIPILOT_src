package me.zhanghai.android.materialprogressbar;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;

abstract class BaseIndeterminateProgressDrawable extends BaseProgressDrawable implements Animatable {
    protected Animator[] mAnimators;

    public BaseIndeterminateProgressDrawable(Context context0) {
    }

    @Override  // me.zhanghai.android.materialprogressbar.BaseDrawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Animator[] arr_animator = this.mAnimators;
        for(int v = 0; v < arr_animator.length; ++v) {
            if(arr_animator[v].isRunning()) {
                return true;
            }
        }
        return false;
    }

    private boolean isStarted() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        Animator[] arr_animator = this.mAnimators;
        for(int v = 0; v < arr_animator.length; ++v) {
            arr_animator[v].end();
        }
    }
}

