package kotlin.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

final class CombinedContext.toString.1 extends Lambda implements Function2 {
    public static final CombinedContext.toString.1 nxX;

    static {
        CombinedContext.toString.1.nxX = new CombinedContext.toString.1();
    }

    public final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Element coroutineContext$Element0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "acc");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(coroutineContext$Element0, "element");
        return s.length() == 0 ? coroutineContext$Element0.toString() : s + ", " + coroutineContext$Element0;
    }

    @Override  // kotlin.jvm.functions.Function2
    public Object invoke(Object object0, Object object1) {
    }
}

