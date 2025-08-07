package com.bumptech.glide.request.animation;

public class NoAnimation implements GlideAnimation {
    public static class NoAnimationFactory implements GlideAnimationFactory {
        @Override  // com.bumptech.glide.request.animation.GlideAnimationFactory
        public GlideAnimation Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
        }
    }

    private static final NoAnimation bBj;
    private static final GlideAnimationFactory bBk;

    static {
        NoAnimation.bBj = new NoAnimation();
        NoAnimation.bBk = new NoAnimationFactory();
    }

    public static GlideAnimationFactory DH() {
    }

    public static GlideAnimation DI() {
    }

    static NoAnimation DJ() {
    }

    @Override  // com.bumptech.glide.request.animation.GlideAnimation
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ViewAdapter glideAnimation$ViewAdapter0) {
    }
}

