package kotlin.jdk7;

import kotlin.jvm.functions.Function1;

public final class AutoCloseableKt {
    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoCloseable autoCloseable0, Function1 function10) {
        Object object0;
        try {
            object0 = function10.invoke(autoCloseable0);
        }
        catch(Throwable throwable0) {
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                AutoCloseableKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(autoCloseable0, throwable0);
                throw throwable1;
            }
        }
        AutoCloseableKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(autoCloseable0, ((Throwable)0));
        return object0;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoCloseable autoCloseable0, Throwable throwable0) {
    }
}

