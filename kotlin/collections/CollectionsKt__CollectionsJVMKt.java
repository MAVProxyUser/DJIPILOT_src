package kotlin.collections;

import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Random;
import kotlin.collections.builders.ListBuilder;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public class CollectionsKt__CollectionsJVMKt {
    private static final Object[] Kkkkkkkkkkkkkkkkkkkkk(Collection collection0) {
    }

    public static final List Wwwwwwwwwwww(Iterable iterable0) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Function1 function10) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function1 function10) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, boolean z) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Random random0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$shuffled");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(random0, "random");
        List list0 = CollectionsKt.Kkkkkkkkkkkkkkkkkk(iterable0);
        Collections.shuffle(list0, random0);
        return list0;
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Enumeration enumeration0) {
    }

    private static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object[] arr_object) {
    }

    public static final List XS(int v) {
        return new ListBuilder(v);
    }

    private static final int XT(int v) {
    }

    private static final int XU(int v) {
        if(v < 0) {
            if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
                CollectionsKt.eoT();
                return v;
            }
            throw new ArithmeticException("Count overflow has happened.");
        }
        return v;
    }

    public static final List eoP() {
        return new ListBuilder();
    }

    public static final List gF(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "builder");
        return ((ListBuilder)list0).build();
    }

    public static final List listOf(Object object0) {
    }
}

