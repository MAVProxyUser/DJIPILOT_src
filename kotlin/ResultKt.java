package kotlin;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class ResultKt {
    private static final Object Wwwwww(Function0 function00) {
        try {
            return Result.constructor-impl(function00.invoke());
        }
        catch(Throwable throwable0) {
            return Result.constructor-impl(ResultKt.az(throwable0));
        }
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
        if(Result.isSuccess-impl(object0)) {
            function10.invoke(object0);
        }
        return object0;
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
        Throwable throwable0 = Result.exceptionOrNull-impl(object0);
        if(throwable0 != null) {
            function10.invoke(throwable0);
        }
        return object0;
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
        if(Result.isSuccess-impl(object0)) {
            try {
                return Result.constructor-impl(function10.invoke(object0));
            }
            catch(Throwable throwable0) {
                return Result.constructor-impl(ResultKt.az(throwable0));
            }
        }
        return Result.constructor-impl(object0);
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function1 function10, Function1 function11) {
    }

    public static final Object az(Throwable throwable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(throwable0, "exception");
        return new Failure(throwable0);
    }

    private static final Object getOrDefault(Object object0, Object object1) {
    }

    public static final void go(Object object0) {
    }

    private static final Object gp(Object object0) {
    }
}

