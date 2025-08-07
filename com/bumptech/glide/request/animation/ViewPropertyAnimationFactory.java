package com.bumptech.glide.request.animation;

public class ViewPropertyAnimationFactory implements GlideAnimationFactory {
    private final Animator bBo;
    private ViewPropertyAnimation bBp;

    public ViewPropertyAnimationFactory(Animator viewPropertyAnimation$Animator0) {
    }

    @Override  // com.bumptech.glide.request.animation.GlideAnimationFactory
    public GlideAnimation Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
        if(!z && (z1)) {
            if(this.bBp == null) {
                this.bBp = new ViewPropertyAnimation(this.bBo);
            }
            return this.bBp;
        }
        return NoAnimation.DI();
    }
}

