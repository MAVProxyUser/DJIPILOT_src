package androidx.core.transition;

import android.transition.Transition.TransitionListener;
import android.transition.Transition;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class TransitionKt.doOnResume..inlined.addListener.1 implements Transition.TransitionListener {
    final Function1 Ja;

    public TransitionKt.doOnResume..inlined.addListener.1(Function1 function10) {
        this.Ja = function10;
        super();
    }

    @Override  // android.transition.Transition$TransitionListener
    public void onTransitionCancel(Transition transition0) {
    }

    @Override  // android.transition.Transition$TransitionListener
    public void onTransitionEnd(Transition transition0) {
    }

    @Override  // android.transition.Transition$TransitionListener
    public void onTransitionPause(Transition transition0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(transition0, "transition");
    }

    @Override  // android.transition.Transition$TransitionListener
    public void onTransitionResume(Transition transition0) {
    }

    @Override  // android.transition.Transition$TransitionListener
    public void onTransitionStart(Transition transition0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(transition0, "transition");
    }
}

