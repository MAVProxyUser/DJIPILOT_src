package androidx.core.animation;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class AnimatorKt.addListener.listener.1 implements Animator.AnimatorListener {
    final Function1 IU;
    final Function1 IW;
    final Function1 IX;
    final Function1 IY;

    public AnimatorKt.addListener.listener.1(Function1 function10, Function1 function11, Function1 function12, Function1 function13) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(animator0, "animator");
        this.IX.invoke(animator0);
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(animator0, "animator");
        this.IY.invoke(animator0);
    }
}

