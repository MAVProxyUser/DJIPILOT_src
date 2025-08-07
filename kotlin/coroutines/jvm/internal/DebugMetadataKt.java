package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

public final class DebugMetadataKt {
    private static final int nyi;

    public static final String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseContinuationImpl baseContinuationImpl0) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseContinuationImpl baseContinuationImpl0) {
        try {
            Field field0 = baseContinuationImpl0.getClass().getDeclaredField("label");
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(field0, "field");
            field0.setAccessible(true);
            Object object0 = field0.get(baseContinuationImpl0);
            if(!(object0 instanceof Integer)) {
                object0 = null;
            }
            if(((Integer)object0) != null) {
                return ((int)(((Integer)object0))) - 1;
            }
        }
        catch(Exception unused_ex) {
            return -1;
        }
        return -1;
    }

    private static final DebugMetadata Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseContinuationImpl baseContinuationImpl0) {
    }

    public static final StackTraceElement Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseContinuationImpl baseContinuationImpl0) {
    }

    private static final void eo(int v, int v1) {
    }
}

