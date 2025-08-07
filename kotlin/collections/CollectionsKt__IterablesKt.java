package kotlin.collections;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public class CollectionsKt__IterablesKt extends CollectionsKt__CollectionsKt {
    private static final boolean Kkkkkkkkkkkkkkkkkk(Collection collection0) {
    }

    private static final Iterable Wwww(Function0 function00) {
    }

    public static final Pair Wwwwwwww(Iterable iterable0) {
    }

    public static final List Wwwwwwwww(Iterable iterable0) {
    }

    public static final Collection Wwwwwwwwww(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$convertToSetForSetOperation");
        if((iterable0 instanceof Set)) {
            return (Collection)iterable0;
        }
        if((iterable0 instanceof Collection)) {
            return CollectionsKt__IterablesKt.Kkkkkkkkkkkkkkkkkk(((Collection)iterable0)) ? CollectionsKt.Kkkkkkkkkkkkkkkkkkk(iterable0) : ((Collection)iterable0);
        }
        return CollectionsKt.Kkkkkkkkkkkkkkkkkkk(iterable0);
    }

    public static final Integer Wwwwwwwwwww(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$collectionSizeOrNull");
        return (iterable0 instanceof Collection) ? ((Collection)iterable0).size() : null;
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$collectionSizeOrDefault");
        return (iterable0 instanceof Collection) ? ((Collection)iterable0).size() : v;
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Iterable iterable1) {
    }
}

