package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;

public class CollectionsKt__CollectionsKt extends CollectionsKt__CollectionsJVMKt {
    public static final ArrayList IIl(Object[] arr_object) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_object, "elements");
        return arr_object.length == 0 ? new ArrayList() : new ArrayList(new ArrayAsCollection(arr_object, true));
    }

    public static final List IIll(Object[] arr_object) {
    }

    public static final Collection IIlll(Object[] arr_object) {
    }

    private static final void IIlllll(int v, int v1, int v2) {
    }

    private static final Collection Kkkkkkkkkkkkkkkkkkk(Collection collection0) {
        return collection0 == null ? CollectionsKt.emptyList() : collection0;
    }

    public static final IntRange Kkkkkkkkkkkkkkkkkkkk(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$indices");
        return new IntRange(0, collection0.size() - 1);
    }

    public static final List O0000000000(Object[] arr_object) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, Function1 function10) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Function1 function10) {
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(function10.invoke(Integer.valueOf(v1)));
        }
        return arrayList0;
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Function1 function10) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function1 function10) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0) {
        return collection0.isEmpty() ^ 1;
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1, Function1 function10) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1, Function1 function10, int v2, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Comparable comparable0, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$binarySearch");
        CollectionsKt__CollectionsKt.IIlllll(list0.size(), v, v1);
        int v2 = v1 - 1;
        while(v <= v2) {
            int v3 = v + v2 >>> 1;
            int v4 = ComparisonsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Comparable)list0.get(v3)), comparable0);
            if(v4 < 0) {
                v = v3 + 1;
                continue;
            }
            if(v4 > 0) {
                v2 = v3 - 1;
                continue;
            }
            return v3;
        }
        return -(v + 1);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Comparable comparable0, int v, int v1, int v2, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Comparable comparable0, int v, int v1, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$binarySearchBy");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, v, v1, new CollectionsKt__CollectionsKt.binarySearchBy.1(function10, comparable0));
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Comparable comparable0, int v, int v1, Function1 function10, int v2, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0, Comparator comparator0, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0, Comparator comparator0, int v, int v1, int v2, Object object1) {
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = list0.size();
        }
        return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, object0, comparator0, v, v1);
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Function0 function00) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Random random0) {
    }

    public static final List emptyList() {
        return EmptyList.INSTANCE;
    }

    private static final List eoQ() {
    }

    private static final ArrayList eoR() {
    }

    public static final void eoS() {
    }

    public static final void eoT() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final int gG(List list0) {
    }

    private static final List gH(List list0) {
    }

    public static final List gI(List list0) {
    }

    public static final List gv(Object object0) {
    }

    private static final boolean isNullOrEmpty(Collection collection0) {
        return collection0 == null || (collection0.isEmpty());
    }

    private static final List listOf() {
    }

    public static final List listOf(Object[] arr_object) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_object, "elements");
        return arr_object.length <= 0 ? CollectionsKt.emptyList() : ArraysKt.asList(arr_object);
    }
}

