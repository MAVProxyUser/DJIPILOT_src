package kotlin.sequences;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.SetsKt;
import kotlin.collections.SlidingWindowKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt.compareByDescending.1;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public class SequencesKt___SequencesKt extends SequencesKt___SequencesJvmKt {
    public static final Pair Illlllllllllllllllllllllllll(Sequence sequence0, Function1 function10) {
    }

    private static final long Illllllllllllllllllllllllllll(Sequence sequence0, Function1 function10) {
    }

    public static final double Kk(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$sum");
        double f = 0.0;
        for(Object object0: sequence0) {
            f += ((Number)object0).doubleValue();
        }
        return f;
    }

    private static final int Kk(Sequence sequence0, Function1 function10) {
    }

    public static final float Kkk(Sequence sequence0) {
    }

    private static final long Kkk(Sequence sequence0, Function1 function10) {
    }

    private static final int Kkkk(Sequence sequence0, Function1 function10) {
    }

    public static final long Kkkk(Sequence sequence0) {
    }

    private static final double Kkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final int Kkkkk(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$sum");
        int v = 0;
        for(Object object0: sequence0) {
            v += ((Number)object0).intValue();
        }
        return v;
    }

    public static final double Kkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final int Kkkkkk(Sequence sequence0) {
    }

    public static final int Kkkkkkk(Sequence sequence0) {
    }

    public static final int Kkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final double Kkkkkkkk(Sequence sequence0) {
    }

    public static final Sequence Kkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final double Kkkkkkkkk(Sequence sequence0) {
    }

    public static final boolean Kkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final double Kkkkkkkkkk(Sequence sequence0) {
    }

    private static final Comparable Kkkkkkkkkk(Sequence sequence0, Function1 function10) {
        Iterator iterator0 = sequence0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        Comparable comparable0 = (Comparable)function10.invoke(object0);
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Comparable comparable1 = (Comparable)function10.invoke(object1);
            if(comparable0.compareTo(comparable1) <= 0) {
                continue;
            }
            comparable0 = comparable1;
        }
        return comparable0;
    }

    public static final double Kkkkkkkkkkk(Sequence sequence0) {
    }

    private static final Float Kkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final double Kkkkkkkkkkkk(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$average");
        double f = 0.0;
        int v = 0;
        for(Object object0: sequence0) {
            f += (double)((Number)object0).shortValue();
            ++v;
            if(v >= 0) {
                continue;
            }
            CollectionsKt.eoT();
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    private static final Double Kkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
        Iterator iterator0 = sequence0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        double f;
        for(f = ((Number)function10.invoke(object0)).doubleValue(); iterator0.hasNext(); f = Math.min(f, ((Number)function10.invoke(object1)).doubleValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static final double Kkkkkkkkkkkkk(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$average");
        double f = 0.0;
        int v = 0;
        for(Object object0: sequence0) {
            f += (double)((Number)object0).byteValue();
            ++v;
            if(v >= 0) {
                continue;
            }
            CollectionsKt.eoT();
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    private static final Comparable Kkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    private static final float Kkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    private static final Sequence Kkkkkkkkkkkkkk(Sequence sequence0) {
    }

    private static final double Kkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
        Iterator iterator0 = sequence0.iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            double f;
            for(f = ((Number)function10.invoke(object0)).doubleValue(); iterator0.hasNext(); f = Math.min(f, ((Number)function10.invoke(object1)).doubleValue())) {
                Object object1 = iterator0.next();
            }
            return f;
        }
        throw new NoSuchElementException();
    }

    public static final Iterable Kkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    public static final Object Kkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Kkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "minByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Object Kkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$minBy");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        Iterator iterator0 = sequence0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        if(iterator0.hasNext()) {
            Comparable comparable0 = (Comparable)function10.invoke(object0);
            do {
            label_8:
                Object object1 = iterator0.next();
                Comparable comparable1 = (Comparable)function10.invoke(object1);
                if(comparable0.compareTo(comparable1) > 0) {
                    object0 = object1;
                    comparable0 = comparable1;
                }
                if(iterator0.hasNext()) {
                    goto label_8;
                }
                return object0;
            }
            while(true);
        }
        return object0;
    }

    public static final Sequence Kkkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    private static final Comparable Kkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final boolean Kkkkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    public static final Comparable Kkkkkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    private static final Float Kkkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    private static final Double Kkkkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final Float Kkkkkkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    private static final Comparable Kkkkkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final Double Kkkkkkkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    private static final float Kkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final Comparable Kkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    private static final double Kkkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Float Kkkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$min");
        return SequencesKt.Kkkkkkkkkkkkkkkkkkkk(sequence0);
    }

    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Double Kkkkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$min");
        return SequencesKt.Kkkkkkkkkkkkkkkkkkkkk(sequence0);
    }

    public static final Object Kkkkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final Comparable Kkkkkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    public static final Object Kkkkkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final Float Kkkkkkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0) {
    }

    public static final void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Sequence sequence0, Function1 function10) {
    }

    public static final int Www(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$count");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        int v = 0;
        for(Object object0: sequence0) {
            if(!((Boolean)function10.invoke(object0)).booleanValue()) {
                continue;
            }
            ++v;
            if(v >= 0) {
                continue;
            }
            if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
                CollectionsKt.eoT();
                continue;
            }
            throw new ArithmeticException("Count overflow has happened.");
        }
        return v;
    }

    public static final Double Www(Sequence sequence0) {
    }

    public static final Comparable Wwww(Sequence sequence0) {
    }

    public static final boolean Wwww(Sequence sequence0, Function1 function10) {
    }

    public static final Float Wwwww(Sequence sequence0) {
    }

    public static final boolean Wwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Double Wwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwww(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$distinctBy");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        return new DistinctSequence(sequence0, function10);
    }

    public static final int Wwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwww(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$map");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        return new TransformingSequence(sequence0, function10);
    }

    public static final boolean Wwwwwwww(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$any");
        return sequence0.iterator().hasNext();
    }

    public static final Set Wwwwwwwww(Sequence sequence0) {
    }

    public static final Grouping Wwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Map Wwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwwwwwww(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$withIndex");
        return new IndexingSequence(sequence0);
    }

    public static final Sequence Wwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Set Wwwwwwwwwwww(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$toSet");
        return SetsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Set)SequencesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequence0, new LinkedHashSet())));
    }

    public static final Sequence Wwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Map Wwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Map Wwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final HashSet Wwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Map Wwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$sortedByDescending");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        return SequencesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequence0, new ComparisonsKt__ComparisonsKt.compareByDescending.1(function10));
    }

    public static final Sequence Wwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$takeWhile");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        return new TakeWhileSequence(sequence0, function10);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwww(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$filterIsInstance");
        Intrinsics.erw();
        Sequence sequence1 = SequencesKt.Wwwwwwwwwwwwwwwwwwww(sequence0, SequencesKt___SequencesKt.filterIsInstance.1.INSTANCE);
        if(sequence1 != null) {
            return sequence1;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.sequences.Sequence<R>");
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$singleOrNull");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        int v = 0;
        Object object0 = null;
        for(Object object1: sequence0) {
            if(!((Boolean)function10.invoke(object1)).booleanValue()) {
                continue;
            }
            if(v != 0) {
                return null;
            }
            v = 1;
            object0 = object1;
        }
        return v == 0 ? null : object0;
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$single");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        Object object0 = null;
        int v = 0;
        for(Object object1: sequence0) {
            if(!((Boolean)function10.invoke(object1)).booleanValue()) {
                continue;
            }
            if(v == 0) {
                object0 = object1;
                v = 1;
                continue;
            }
            throw new IllegalArgumentException("Sequence contains more than one matching element.");
        }
        if(v != 0) {
            return object0;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$first");
        Iterator iterator0 = sequence0.iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            return object0;
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$indexOfFirst");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        int v = 0;
        for(Object object0: sequence0) {
            if(v < 0) {
                if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
                    CollectionsKt.eoS();
                    goto label_11;
                }
                throw new ArithmeticException("Index overflow has happened.");
            }
        label_11:
            if(((Boolean)function10.invoke(object0)).booleanValue()) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$reduce");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "operation");
        Iterator iterator0 = sequence0.iterator();
        if(iterator0.hasNext()) {
            Object object0;
            for(object0 = iterator0.next(); iterator0.hasNext(); object0 = function20.invoke(object0, object1)) {
                Object object1 = iterator0.next();
            }
            return object0;
        }
        throw new UnsupportedOperationException("Empty sequence can\'t be reduced.");
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    private static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$first");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        for(Object object0: sequence0) {
            if(!((Boolean)function10.invoke(object0)).booleanValue()) {
                continue;
            }
            return object0;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function2 function20) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v) {
    }

    private static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Map map0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$groupByTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "keySelector");
        for(Object object0: sequence0) {
            Object object1 = function10.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = new ArrayList();
                map0.put(object1, object2);
            }
            ((List)object2).add(object0);
        }
        return map0;
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$take");
        if(v >= 0) {
            if(v == 0) {
                return SequencesKt.etj();
            }
            return (sequence0 instanceof DropTakeSequence) ? ((DropTakeSequence)sequence0).YN(v) : new TakeSequence(sequence0, v);
        }
        throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function3 function30) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Map map0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0, Function2 function20) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0, Function3 function30) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function3 function30) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Sequence sequence1) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function3 function30) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function1 function10) {
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Map map0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$associateTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        for(Object object0: sequence0) {
            Pair pair0 = (Pair)function10.invoke(object0);
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Map map0, Function1 function10, Function1 function11) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10, Function1 function11) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$plus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "elements");
        return SequencesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequencesKt.O00(new Sequence[]{sequence0, CollectionsKt.Illlllllllllllllllllllll(iterable0)}));
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0, Function2 function20) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0, Function3 function30) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$sortedWith");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparator0, "comparator");
        return new SequencesKt___SequencesKt.sortedWith.1(sequence0, comparator0);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Sequence sequence1) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object[] arr_object) {
    }

    public static final Appendable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$joinTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(appendable0, "buffer");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "separator");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence1, "prefix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence2, "postfix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v1 = 0;
        for(Object object0: sequence0) {
            ++v1;
            if(v1 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v1 > v) {
                break;
            }
            StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appendable0, object0, function10);
        }
        if(v >= 0 && v1 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static Appendable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, Function1 function10, int v1, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Comparator comparator0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function3 function30) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, Function1 function10) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, Function1 function10, int v1, Object object0) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$filterIsInstanceTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "destination");
        for(Object object0: sequence0) {
            Intrinsics.Kkkkkkk(3, "R");
            if(!(object0 instanceof Object)) {
                continue;
            }
            collection0.add(object0);
        }
        return collection0;
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Collection collection0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$filterIndexedTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "predicate");
        int v = 0;
        for(Object object0: sequence0) {
            if(v < 0) {
                if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
                    CollectionsKt.eoS();
                    goto label_12;
                }
                throw new ArithmeticException("Index overflow has happened.");
            }
        label_12:
            if(((Boolean)function20.invoke(Integer.valueOf(v), object0)).booleanValue()) {
                collection0.add(object0);
            }
            ++v;
        }
        return collection0;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Map map0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Map map0, Function1 function10, Function1 function11) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function1 function10, Function1 function11) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v, int v1, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$windowed");
        return SlidingWindowKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequence0, v, v1, z, false);
    }

    public static Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v, int v1, boolean z, int v2, Object object0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v, int v1, boolean z, Function1 function10) {
    }

    public static Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, int v, int v1, boolean z, Function1 function10, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 1;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        return SequencesKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequence0, v, v1, z, function10);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Iterable iterable0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Function2 function20) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Sequence sequence1) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Sequence sequence1, Function2 function20) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object[] arr_object) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(sequence0, "$this$minus");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_object, "elements");
        return arr_object.length == 0 ? sequence0 : new SequencesKt___SequencesKt.minus.2(sequence0, arr_object);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Object object0) {
    }
}

