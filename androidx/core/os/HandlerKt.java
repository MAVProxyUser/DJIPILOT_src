package androidx.core.os;

import android.os.Handler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class HandlerKt {
    public static final Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Handler handler0, long v, Object object0, Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(handler0, "$this$postAtTime");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "action");
        Runnable runnable0 = new HandlerKt.postAtTime.runnable.1(function00);
        handler0.postAtTime(runnable0, object0, v);
        return runnable0;
    }

    public static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Handler handler0, long v, Object object0, Function0 function00, int v1, Object object1) {
        if((v1 & 2) != 0) {
            object0 = null;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(handler0, "$this$postAtTime");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "action");
        Runnable runnable0 = new HandlerKt.postAtTime.runnable.1(function00);
        handler0.postAtTime(runnable0, object0, v);
        return runnable0;
    }

    public static final Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Handler handler0, long v, Object object0, Function0 function00) {
    }

    public static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Handler handler0, long v, Object object0, Function0 function00, int v1, Object object1) {
        if((v1 & 2) != 0) {
            object0 = null;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(handler0, "$this$postDelayed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "action");
        Runnable runnable0 = new HandlerKt.postDelayed.runnable.1(function00);
        if(object0 == null) {
            handler0.postDelayed(runnable0, v);
            return runnable0;
        }
        HandlerCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(handler0, runnable0, object0, v);
        return runnable0;
    }
}

