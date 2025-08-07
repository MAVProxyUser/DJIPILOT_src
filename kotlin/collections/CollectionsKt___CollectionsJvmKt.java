package kotlin.collections;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.SortedSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public class CollectionsKt___CollectionsJvmKt extends CollectionsKt__ReversedViewsKt {
    public static final SortedSet Wwwwwww(Iterable iterable0) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
        BigDecimal bigDecimal0 = BigDecimal.valueOf(0L);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigDecimal0, "BigDecimal.valueOf(this.toLong())");
        for(Object object0: iterable0) {
            bigDecimal0 = bigDecimal0.add(((BigDecimal)function10.invoke(object0)));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(bigDecimal0, "this.add(other)");
        }
        return bigDecimal0;
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Class class0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Class class0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$filterIsInstance");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(class0, "klass");
        return (List)CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, new ArrayList(), class0);
    }

    public static final SortedSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0) {
    }

    public static final void reverse(List list0) {
    }
}

