package kotlin;

import kotlin.jvm.functions.Function0;

class PreconditionsKt__PreconditionsKt extends PreconditionsKt__AssertionsJVMKt {
    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function0 function00) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Function0 function00) {
        if(z) {
            return;
        }
        throw new IllegalStateException(function00.invoke().toString());
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function0 function00) {
        if(object0 != null) {
            return object0;
        }
        throw new IllegalArgumentException(function00.invoke().toString());
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Function0 function00) {
    }

    private static final Object checkNotNull(Object object0) {
    }

    private static final Object gk(Object object0) {
        if(object0 != null) {
            return object0;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private static final Void gl(Object object0) {
    }

    private static final void xn(boolean z) {
        if(z) {
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final void xo(boolean z) {
        if(z) {
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}

