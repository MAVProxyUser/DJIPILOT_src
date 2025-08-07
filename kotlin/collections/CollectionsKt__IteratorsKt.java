package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

class CollectionsKt__IteratorsKt extends CollectionsKt__IteratorsJVMKt {
    public static final Iterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0) {
    }

    private static final Iterator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterator iterator0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterator0, "$this$forEach");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "operation");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            function10.invoke(object0);
        }
    }
}

