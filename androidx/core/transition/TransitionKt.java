package androidx.core.transition;

import android.transition.Transition.TransitionListener;
import android.transition.Transition;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class TransitionKt {
    public static final Transition.TransitionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0, Function1 function10) {
    }

    public static final Transition.TransitionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0, Function1 function10) {
    }

    public static final Transition.TransitionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0, Function1 function10) {
    }

    public static final Transition.TransitionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(transition0, "$this$doOnStart");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "action");
        Transition.TransitionListener transition$TransitionListener0 = new TransitionKt.doOnStart..inlined.addListener.1(function10);
        transition0.addListener(transition$TransitionListener0);
        return transition$TransitionListener0;
    }

    public static final Transition.TransitionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0, Function1 function10) {
    }

    public static final Transition.TransitionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0, Function1 function10, Function1 function11, Function1 function12, Function1 function13, Function1 function14) {
    }

    public static Transition.TransitionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0, Function1 function10, Function1 function11, Function1 function12, Function1 function13, Function1 function14, int v, Object object0) {
        if((v & 1) != 0) {
            function10 = TransitionKt.addListener.1.INSTANCE;
        }
        if((v & 2) != 0) {
            function11 = TransitionKt.addListener.2.INSTANCE;
        }
        if((v & 4) != 0) {
            function12 = TransitionKt.addListener.3.INSTANCE;
        }
        if((v & 8) != 0) {
            function13 = TransitionKt.addListener.4.INSTANCE;
        }
        if((v & 16) != 0) {
            function14 = TransitionKt.addListener.5.INSTANCE;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(transition0, "$this$addListener");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "onEnd");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function11, "onStart");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function12, "onCancel");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function13, "onResume");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function14, "onPause");
        Transition.TransitionListener transition$TransitionListener0 = new TransitionKt.addListener.listener.1(function10, function13, function14, function12, function11);
        transition0.addListener(transition$TransitionListener0);
        return transition$TransitionListener0;
    }
}

