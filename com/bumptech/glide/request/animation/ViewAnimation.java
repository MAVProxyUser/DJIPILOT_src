package com.bumptech.glide.request.animation;

import android.view.View;
import android.view.animation.Animation;

public class ViewAnimation implements GlideAnimation {
    interface AnimationFactory {
        Animation DG();
    }

    private final AnimationFactory bBl;

    ViewAnimation(AnimationFactory viewAnimation$AnimationFactory0) {
    }

    @Override  // com.bumptech.glide.request.animation.GlideAnimation
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ViewAdapter glideAnimation$ViewAdapter0) {
        View view0 = glideAnimation$ViewAdapter0.getView();
        if(view0 != null) {
            view0.clearAnimation();
            view0.startAnimation(this.bBl.DG());
        }
        return false;
    }
}

