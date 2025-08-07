package androidx.core.transition;

import android.transition.Transition.TransitionListener;
import android.transition.Transition;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class TransitionKt.addListener.listener.1 implements Transition.TransitionListener {
    final Function1 IW;
    final Function1 IX;
    final Function1 IY;
    final Function1 IZ;
    final Function1 Ja;

    public TransitionKt.addListener.listener.1(Function1 function10, Function1 function11, Function1 function12, Function1 function13, Function1 function14) {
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
        this.IZ.invoke(transition0);
    }

    @Override  // android.transition.Transition$TransitionListener
    public void onTransitionResume(Transition transition0) {
    }

    @Override  // android.transition.Transition$TransitionListener
    public void onTransitionStart(Transition transition0) {
    }
}

