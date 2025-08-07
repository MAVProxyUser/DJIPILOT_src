package kotlin.coroutines.intrinsics;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

public class IntrinsicsKt__IntrinsicsJvmKt {
    public static final Continuation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function1 function10, Continuation continuation0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "$this$createCoroutineUnintercepted");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(continuation0, "completion");
        Continuation continuation1 = DebugProbesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(continuation0);
        if((function10 instanceof BaseContinuationImpl)) {
            return ((BaseContinuationImpl)function10).create(continuation1);
        }
        CoroutineContext coroutineContext0 = continuation1.getContext();
        if(coroutineContext0 == EmptyCoroutineContext.INSTANCE) {
            if(continuation1 != null) {
                return new IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted..inlined.createCoroutineFromSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt.1(continuation1, continuation1, function10);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }
        if(continuation1 != null) {
            return new IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted..inlined.createCoroutineFromSuspendFunction.IntrinsicsKt__IntrinsicsJvmKt.2(continuation1, coroutineContext0, continuation1, coroutineContext0, function10);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function1 function10, Continuation continuation0) {
    }

    public static final Continuation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function2 function20, Object object0, Continuation continuation0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function2 function20, Object object0, Continuation continuation0) {
    }

    public static final Continuation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Continuation continuation0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function3 function30, Object object0, Object object1, Continuation continuation0) {
        if(function30 != null) {
            return ((Function3)TypeIntrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(function30, 3)).invoke(object0, object1, continuation0);
        }
        throw new NullPointerException("null cannot be cast to non-null type (R, P, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }

    private static final Continuation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Continuation continuation0, Function1 function10) {
    }
}

