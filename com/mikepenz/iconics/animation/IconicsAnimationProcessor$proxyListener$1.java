package com.mikepenz.iconics.animation;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class IconicsAnimationProcessor.proxyListener.1 implements Animator.AnimatorListener {
    IconicsAnimationProcessor.proxyListener.1(IconicsAnimationProcessor iconicsAnimationProcessor0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(animator0, "animation");
        List list0 = IconicsAnimationProcessor.access$getListeners$p(IconicsAnimationProcessor.this);
        if(list0 != null) {
            for(Object object0: list0) {
                ((IconicsAnimationListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsAnimationProcessor.this);
            }
        }
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0, boolean z) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0, boolean z) {
    }
}

