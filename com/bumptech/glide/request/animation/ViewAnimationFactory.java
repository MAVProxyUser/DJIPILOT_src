package com.bumptech.glide.request.animation;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

public class ViewAnimationFactory implements GlideAnimationFactory {
    static class ConcreteAnimationFactory implements AnimationFactory {
        private final Animation animation;

        public ConcreteAnimationFactory(Animation animation0) {
        }

        @Override  // com.bumptech.glide.request.animation.ViewAnimation$AnimationFactory
        public Animation DG() {
        }
    }

    static class ResourceAnimationFactory implements AnimationFactory {
        private final int bBn;
        private final Context context;

        public ResourceAnimationFactory(Context context0, int v) {
            this.context = context0.getApplicationContext();
            this.bBn = v;
        }

        @Override  // com.bumptech.glide.request.animation.ViewAnimation$AnimationFactory
        public Animation DG() {
            return AnimationUtils.loadAnimation(this.context, this.bBn);
        }
    }

    private final AnimationFactory bBl;
    private GlideAnimation bBm;

    public ViewAnimationFactory(Context context0, int v) {
    }

    public ViewAnimationFactory(Animation animation0) {
        this(new ConcreteAnimationFactory(animation0));
    }

    ViewAnimationFactory(AnimationFactory viewAnimation$AnimationFactory0) {
        this.bBl = viewAnimation$AnimationFactory0;
    }

    @Override  // com.bumptech.glide.request.animation.GlideAnimationFactory
    public GlideAnimation Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }
}

