package kotlin.collections;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;

public class CollectionsKt__MutableCollectionsKt extends CollectionsKt__MutableCollectionsJVMKt {
    private static final boolean Kkkkkkkkkkkkkkkkk(Collection collection0) {
        collection0.clear();
        return collection0.isEmpty() ^ 1;
    }

    private static final Object Wwwwwwwww(List list0, int v) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
        if(collection0 != null) {
            return TypeIntrinsics.gX(collection0).removeAll(collection1);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Iterable iterable0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Sequence sequence0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object[] arr_object) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Iterable iterable0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Sequence sequence0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object[] arr_object) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object object0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$minusAssign");
        collection0.remove(object0);
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object[] arr_object) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$addAll");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "elements");
        if((iterable0 instanceof Collection)) {
            return collection0.addAll(((Collection)iterable0));
        }
        boolean z = false;
        for(Object object0: iterable0) {
            if(!collection0.add(object0)) {
                continue;
            }
            z = true;
        }
        return z;
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Sequence sequence0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$minusAssign");
        CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, iterable0);
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object object0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$plusAssign");
        collection0.add(object0);
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Sequence sequence0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object[] arr_object) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$plusAssign");
        CollectionsKt.addAll(collection0, arr_object);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Iterable iterable0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Sequence sequence0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10, boolean z) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object object0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10, boolean z) {
    }

    public static final boolean addAll(Collection collection0, Object[] arr_object) {
    }

    public static final Object gJ(List list0) {
    }

    public static final Object gK(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$removeFirstOrNull");
        return list0.isEmpty() ? null : list0.remove(0);
    }

    public static final Object gL(List list0) {
    }

    public static final Object gM(List list0) {
    }
}

