package com.bumptech.glide.request.animation;

import android.content.Context;
import android.view.animation.Animation;

public class DrawableCrossFadeFactory implements GlideAnimationFactory {
    static class DefaultAnimationFactory implements AnimationFactory {
        private final int duration;

        DefaultAnimationFactory(int v) {
        }

        @Override  // com.bumptech.glide.request.animation.ViewAnimation$AnimationFactory
        public Animation DG() {
        }
    }

    private static final int bBe;
    private final ViewAnimationFactory bBf;
    private DrawableCrossFadeViewAnimation bBg;
    private DrawableCrossFadeViewAnimation bBh;
    private final int duration;

    public DrawableCrossFadeFactory() {
    }

    public DrawableCrossFadeFactory(int v) {
    }

    public DrawableCrossFadeFactory(Context context0, int v, int v1) {
    }

    public DrawableCrossFadeFactory(Animation animation0, int v) {
    }

    DrawableCrossFadeFactory(ViewAnimationFactory viewAnimationFactory0, int v) {
    }

    private GlideAnimation DE() {
    }

    private GlideAnimation DF() {
    }

    @Override  // com.bumptech.glide.request.animation.GlideAnimationFactory
    public GlideAnimation Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }
}

