package kotlin.sequences;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

class SequencesKt___SequencesJvmKt extends SequencesKt__SequencesKt {
    public static final SortedSet Wwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    private static final BigInteger Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    private static final BigDecimal Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Class class0) {
    }

    public static final SortedSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$toSortedSet");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparator0, "comparator");
        return (SortedSet)SequencesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequence0, new TreeSet(comparator0));
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Class class0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$filterIsInstance");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(class0, "klass");
        Sequence sequence1 = SequencesKt.Wwwwwwwwwwwwwwwwwwww(sequence0, new SequencesKt___SequencesJvmKt.filterIsInstance.1(class0));
        if(sequence1 != null) {
            return sequence1;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.sequences.Sequence<R>");
    }
}

