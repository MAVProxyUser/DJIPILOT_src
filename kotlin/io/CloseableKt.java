package kotlin.io;

import java.io.Closeable;
import kotlin.jvm.functions.Function1;

public final class CloseableKt {
    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Closeable closeable0, Function1 function10) {
        Object object0;
        try {
            object0 = function10.invoke(closeable0);
        }
        catch(Throwable throwable0) {
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                CloseableKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(closeable0, throwable0);
                throw throwable1;
            }
        }
        CloseableKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(closeable0, ((Throwable)0));
        return object0;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Closeable closeable0, Throwable throwable0) {
    }
}

