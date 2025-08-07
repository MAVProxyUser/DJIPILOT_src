package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.DeprecationLevel;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.comparisons.ComparisonsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt.compareBy.2;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt.compareByDescending.1;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;

public class CollectionsKt___CollectionsKt extends CollectionsKt___CollectionsJvmKt {
    public static final double Illlllllllll(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$sum");
        double f = 0.0;
        for(Object object0: iterable0) {
            f += ((Number)object0).doubleValue();
        }
        return f;
    }

    public static final float Illllllllllll(Iterable iterable0) {
    }

    public static final long Illlllllllllll(Iterable iterable0) {
    }

    public static final int Illllllllllllll(Iterable iterable0) {
    }

    public static final int Illlllllllllllll(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$sum");
        int v = 0;
        for(Object object0: iterable0) {
            v += ((Number)object0).shortValue();
        }
        return v;
    }

    public static final int Illllllllllllllll(Iterable iterable0) {
    }

    public static final double Illlllllllllllllll(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$average");
        double f = 0.0;
        int v = 0;
        for(Object object0: iterable0) {
            f += ((Number)object0).doubleValue();
            ++v;
            if(v >= 0) {
                continue;
            }
            CollectionsKt.eoT();
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double Illllllllllllllllll(Iterable iterable0) {
    }

    public static final double Illlllllllllllllllll(Iterable iterable0) {
    }

    public static final double Illllllllllllllllllll(Iterable iterable0) {
    }

    public static final double Illlllllllllllllllllll(Iterable iterable0) {
    }

    public static final double Illllllllllllllllllllll(Iterable iterable0) {
    }

    public static final Sequence Illlllllllllllllllllllll(Iterable iterable0) {
    }

    private static final Iterable Illllllllllllllllllllllll(Iterable iterable0) {
    }

    public static final List Illlllllllllllllllllllllll(Iterable iterable0) {
    }

    public static final Iterable Illllllllllllllllllllllllll(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$requireNoNulls");
        for(Object object0: iterable0) {
            if(object0 != null) {
                continue;
            }
            throw new IllegalArgumentException("null element found in " + iterable0 + '.');
        }
        return iterable0;
    }

    public static final Pair Illllllllllllllllllllllllll(Iterable iterable0, Function1 function10) {
    }

    private static final long Illlllllllllllllllllllllllll(Iterable iterable0, Function1 function10) {
    }

    public static final boolean Illlllllllllllllllllllllllll(Iterable iterable0) {
    }

    private static final int Illllllllllllllllllllllllllll(Iterable iterable0, Function1 function10) {
    }

    public static final Comparable Illllllllllllllllllllllllllll(Iterable iterable0) {
    }

    private static final long Kk(Iterable iterable0, Function1 function10) {
    }

    public static final Float Kk(Iterable iterable0) {
    }

    private static final int Kkk(Iterable iterable0, Function1 function10) {
    }

    public static final Double Kkk(Iterable iterable0) {
    }

    private static final double Kkkk(Iterable iterable0, Function1 function10) {
    }

    public static final Comparable Kkkk(Iterable iterable0) {
    }

    public static final double Kkkkk(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$sumByDouble");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        double f = 0.0;
        for(Object object0: iterable0) {
            f += ((Number)function10.invoke(object0)).doubleValue();
        }
        return f;
    }

    public static final Float Kkkkk(Iterable iterable0) {
    }

    public static final int Kkkkkk(Iterable iterable0, Function1 function10) {
    }

    private static final int Kkkkkk(Collection collection0) {
    }

    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Double Kkkkkk(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$min");
        return CollectionsKt.Kkk(iterable0);
    }

    public static final Comparable Kkkkkkk(Iterable iterable0) {
    }

    public static final Iterable Kkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final List Kkkkkkk(Collection collection0) {
    }

    public static final Float Kkkkkkkk(Iterable iterable0) {
    }

    public static final boolean Kkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final short[] Kkkkkkkk(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$toShortArray");
        short[] arr_v = new short[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_v[v] = ((Number)object0).shortValue();
            ++v;
        }
        return arr_v;
    }

    private static final Comparable Kkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final Double Kkkkkkkkk(Iterable iterable0) {
    }

    public static final long[] Kkkkkkkkk(Collection collection0) {
    }

    @Deprecated(message = "Use maxOrNull instead.", replaceWith = @ReplaceWith(expression = "maxOrNull()", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Comparable Kkkkkkkkkk(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$max");
        return CollectionsKt.Kkkkkkk(iterable0);
    }

    private static final Float Kkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final float[] Kkkkkkkkkk(Collection collection0) {
    }

    private static final Double Kkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final Float Kkkkkkkkkkk(Iterable iterable0) {
    }

    public static final double[] Kkkkkkkkkkk(Collection collection0) {
    }

    private static final Comparable Kkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final Double Kkkkkkkkkkkk(Iterable iterable0) {
    }

    public static final char[] Kkkkkkkkkkkk(Collection collection0) {
    }

    private static final float Kkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final int Kkkkkkkkkkkkk(Iterable iterable0) {
    }

    public static final byte[] Kkkkkkkkkkkkk(Collection collection0) {
    }

    private static final double Kkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final boolean Kkkkkkkkkkkkkk(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$any");
        return (iterable0 instanceof Collection) ? ((Collection)iterable0).isEmpty() ^ 1 : iterable0.iterator().hasNext();
    }

    public static final boolean[] Kkkkkkkkkkkkkk(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$toBooleanArray");
        boolean[] arr_z = new boolean[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_z[v] = ((Boolean)object0).booleanValue();
            ++v;
        }
        return arr_z;
    }

    public static final Object Kkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$minByOrNull");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        if(!iterator0.hasNext()) {
            return object0;
        }
        Comparable comparable0 = (Comparable)function10.invoke(object0);
        do {
            Object object1 = iterator0.next();
            Comparable comparable1 = (Comparable)function10.invoke(object1);
            if(comparable0.compareTo(comparable1) > 0) {
                object0 = object1;
                comparable0 = comparable1;
            }
        }
        while(iterator0.hasNext());
        return object0;
    }

    private static final Object Kkkkkkkkkkkkkkk(Collection collection0) {
    }

    public static final Set Kkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    public static final Object Kkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    private static final Object Kkkkkkkkkkkkkkkk(Collection collection0) {
    }

    public static final List Kkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    private static final Comparable Kkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final Iterable Kkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    private static final Float Kkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        float f;
        for(f = ((Number)function10.invoke(object0)).floatValue(); iterator0.hasNext(); f = Math.max(f, ((Number)function10.invoke(object1)).floatValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static final List Kkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    private static final Double Kkkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final HashSet Kkkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    private static final Comparable Kkkkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final List Kkkkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    private static final float Kkkkkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final List Kkkkkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    private static final double Kkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final List Kkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    public static final Object Kkkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final List Kkkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    public static final Object Kkkkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final List Kkkkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    public static final List Kkkkkkkkkkkkkkkkkkkkkkkk(List list0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$takeLast");
        if(v >= 0) {
            if(v == 0) {
                return CollectionsKt.emptyList();
            }
            int v1 = list0.size();
            if(v >= v1) {
                return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0);
            }
            if(v == 1) {
                return CollectionsKt.listOf(CollectionsKt.gW(list0));
            }
            ArrayList arrayList0 = new ArrayList(v);
            if((list0 instanceof RandomAccess)) {
                for(int v2 = v1 - v; v2 < v1; ++v2) {
                    arrayList0.add(list0.get(v2));
                }
            }
            else {
                Iterator iterator0 = list0.listIterator(v1 - v);
                while(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    arrayList0.add(object0);
                }
            }
            return arrayList0;
        }
        throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
    }

    public static final Object Kkkkkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    public static final List Kkkkkkkkkkkkkkkkkkkkkkkkk(List list0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$dropLast");
        if(v >= 0) {
            return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, RangesKt.eA(list0.size() - v, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
    }

    public static final void Kkkkkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final int Kkkkkkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0, Function1 function10) {
    }

    public static final Object Kkkkkkkkkkkkkkkkkkkkkkkkkk(Iterable iterable0) {
    }

    public static final Object Kkkkkkkkkkkkkkkkkkkkkkkkkk(List list0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$getOrNull");
        return v < 0 || v > CollectionsKt.gG(list0) ? null : list0.get(v);
    }

    public static final Object Www(Iterable iterable0) {
    }

    private static final Object Www(List list0, int v) {
        return CollectionsKt.Kkkkkkkkkkkkkkkkkkkkkkkkkk(list0, v);
    }

    public static final boolean Www(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$any");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        if(((iterable0 instanceof Collection)) && (((Collection)iterable0).isEmpty())) {
            return false;
        }
        for(Object object0: iterable0) {
            if(!((Boolean)function10.invoke(object0)).booleanValue()) {
                continue;
            }
            return true;
        }
        return false;
    }

    public static final Object Wwww(Iterable iterable0) {
    }

    private static final Object Wwww(List list0, int v) {
        return list0.get(v);
    }

    public static final boolean Wwww(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$all");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        if(((iterable0 instanceof Collection)) && (((Collection)iterable0).isEmpty())) {
            return true;
        }
        for(Object object0: iterable0) {
            if(((Boolean)function10.invoke(object0)).booleanValue()) {
                continue;
            }
            return false;
        }
        return true;
    }

    public static final Object Wwwww(Iterable iterable0) {
    }

    public static final List Wwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Object Wwwwww(Iterable iterable0) {
    }

    public static final List Wwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final List Wwwwwww(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$map");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        Collection collection0 = new ArrayList(CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, 10));
        for(Object object0: iterable0) {
            collection0.add(function10.invoke(object0));
        }
        return (List)collection0;
    }

    public static final Grouping Wwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Map Wwwwwwwww(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$groupBy");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "keySelector");
        Map map0 = new LinkedHashMap();
        for(Object object0: iterable0) {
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

    public static final List Wwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final List Wwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$sortedByDescending");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, new ComparisonsKt__ComparisonsKt.compareByDescending.1(function10));
    }

    public static final List Wwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$sortedBy");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, new ComparisonsKt__ComparisonsKt.compareBy.2(function10));
    }

    public static final List Wwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$takeWhile");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!((Boolean)function10.invoke(object0)).booleanValue()) {
                return arrayList0;
            }
            arrayList0.add(object0);
        }
        return arrayList0;
    }

    public static final List Wwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$filter");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!((Boolean)function10.invoke(object0)).booleanValue()) {
                continue;
            }
            collection0.add(object0);
        }
        return (List)collection0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$runningReduce");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return CollectionsKt.emptyList();
        }
        Object object0 = iterator0.next();
        ArrayList arrayList0 = new ArrayList(CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, 10));
        arrayList0.add(object0);
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            object0 = function20.invoke(object0, object1);
            arrayList0.add(object0);
        }
        return arrayList0;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$indexOfFirst");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        int v = 0;
        for(Object object0: iterable0) {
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

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$reduce");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(iterator0.hasNext()) {
            Object object0;
            for(object0 = iterator0.next(); iterator0.hasNext(); object0 = function20.invoke(object0, object1)) {
                Object object1 = iterator0.next();
            }
            return object0;
        }
        throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final Iterable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Iterable iterable1) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v) {
        ArrayList arrayList0;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$drop");
        int v1 = 0;
        if(v >= 0) {
            if(v == 0) {
                return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0);
            }
            if((iterable0 instanceof Collection)) {
                int v2 = ((Collection)iterable0).size() - v;
                if(v2 <= 0) {
                    return CollectionsKt.emptyList();
                }
                if(v2 == 1) {
                    return CollectionsKt.listOf(CollectionsKt.Wwww(iterable0));
                }
                arrayList0 = new ArrayList(v2);
                if(!(iterable0 instanceof List)) {
                    goto label_26;
                }
                if((iterable0 instanceof RandomAccess)) {
                    int v3 = ((Collection)iterable0).size();
                    while(v < v3) {
                        arrayList0.add(((List)iterable0).get(v));
                        ++v;
                    }
                }
                else {
                    Iterator iterator0 = ((List)iterable0).listIterator(v);
                    while(iterator0.hasNext()) {
                        Object object0 = iterator0.next();
                        arrayList0.add(object0);
                    }
                }
                return arrayList0;
            }
            arrayList0 = new ArrayList();
        label_26:
            for(Object object1: iterable0) {
                if(v1 >= v) {
                    arrayList0.add(object1);
                    continue;
                }
                ++v1;
            }
            return CollectionsKt.gI(arrayList0);
        }
        throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Iterable iterable1) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Iterable iterable0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Sequence sequence0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object[] arr_object) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$elementAtOrNull");
        if((iterable0 instanceof List)) {
            return CollectionsKt.Kkkkkkkkkkkkkkkkkkkkkkkkkk(((List)iterable0), v);
        }
        if(v < 0) {
            return null;
        }
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v == v1) {
                return object0;
            }
            ++v1;
        }
        return null;
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10) {
        for(Object object0: iterable0) {
            if(!((Boolean)function10.invoke(object0)).booleanValue()) {
                continue;
            }
            return object0;
        }
        return null;
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$mapIndexedTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "transform");
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
                    CollectionsKt.eoS();
                    goto label_12;
                }
                throw new ArithmeticException("Index overflow has happened.");
            }
        label_12:
            collection0.add(function20.invoke(Integer.valueOf(v), object0));
            ++v;
        }
        return collection0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Iterable iterable1) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0) {
        return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, object0);
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$minus");
        ArrayList arrayList0 = new ArrayList(CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, 10));
        int v = 0;
        for(Object object1: iterable0) {
            int v1 = 1;
            if(v == 0 && (Intrinsics.areEqual(object1, object0))) {
                v = 1;
                v1 = 0;
            }
            if(v1 == 0) {
                continue;
            }
            arrayList0.add(object1);
        }
        return arrayList0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use runningReduceIndexed instead.", replaceWith = @ReplaceWith(expression = "runningReduceIndexed(operation)", imports = {}))
    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$scanReduceIndexed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function30, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return CollectionsKt.emptyList();
        }
        Object object0 = iterator0.next();
        ArrayList arrayList0 = new ArrayList(CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, 10));
        arrayList0.add(object0);
        Object object1 = object0;
        int v = 1;
        while(iterator0.hasNext()) {
            Integer integer0 = v;
            ++v;
            Object object2 = iterator0.next();
            object1 = function30.invoke(integer0, object1, object2);
            arrayList0.add(object1);
        }
        return arrayList0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Object object0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Map map0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$groupByTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "keySelector");
        for(Object object0: iterable0) {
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

    public static final Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Iterable iterable1) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$indexOf");
        return list0.indexOf(object0);
    }

    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "maxWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$maxWith");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparator0, "comparator");
        return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, comparator0);
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0, Function1 function10) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function2 function20) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$flatMapTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        for(Object object0: iterable0) {
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function10.invoke(object0)));
        }
        return collection0;
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$scan");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "operation");
        int v = CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, 9);
        if(v == 0) {
            return CollectionsKt.listOf(object0);
        }
        ArrayList arrayList0 = new ArrayList(v + 1);
        arrayList0.add(object0);
        for(Object object1: iterable0) {
            object0 = function20.invoke(object0, object1);
            arrayList0.add(object0);
        }
        return arrayList0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0, Function3 function30) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object[] arr_object) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Map map0, Function1 function10) {
    }

    public static final Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public static final Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Iterable iterable1) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0, Function1 function10) {
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        Object object1 = function10.invoke(object0);
        while(iterator0.hasNext()) {
            Object object2 = iterator0.next();
            Object object3 = function10.invoke(object2);
            if(comparator0.compare(object1, object3) >= 0) {
                continue;
            }
            object1 = object3;
        }
        return object1;
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function3 function30) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Random random0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$reduceRight");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "operation");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        if(listIterator0.hasPrevious()) {
            Object object0;
            for(object0 = listIterator0.previous(); listIterator0.hasPrevious(); object0 = function20.invoke(listIterator0.previous(), object0)) {
            }
            return object0;
        }
        throw new UnsupportedOperationException("Empty list can\'t be reduced.");
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$reduceRightIndexedOrNull");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function30, "operation");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        if(!listIterator0.hasPrevious()) {
            return null;
        }
        Object object0;
        for(object0 = listIterator0.previous(); listIterator0.hasPrevious(); object0 = function30.invoke(Integer.valueOf(listIterator0.previousIndex()), listIterator0.previous(), object0)) {
        }
        return object0;
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$filterTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        for(Object object0: iterable0) {
            if(!((Boolean)function10.invoke(object0)).booleanValue()) {
                continue;
            }
            collection0.add(object0);
        }
        return collection0;
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Sequence sequence0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object[] arr_object) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Map map0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Map map0, Function1 function10, Function1 function11) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10, Function1 function11) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$groupBy");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "keySelector");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function11, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(Object object0: iterable0) {
            Object object1 = function10.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = new ArrayList();
                map0.put(object1, object2);
            }
            ((List)object2).add(function11.invoke(object0));
        }
        return map0;
    }

    public static final Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Iterable iterable1) {
    }

    public static final Appendable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, Function1 function10) {
    }

    public static Appendable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, Function1 function10, int v1, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$elementAtOrElse");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "defaultValue");
        if((iterable0 instanceof List)) {
            return v < 0 || v > CollectionsKt.gG(((List)iterable0)) ? function10.invoke(Integer.valueOf(v)) : ((List)iterable0).get(v);
        }
        if(v < 0) {
            return function10.invoke(Integer.valueOf(v));
        }
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v == v1) {
                return object0;
            }
            ++v1;
        }
        return function10.invoke(Integer.valueOf(v));
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$fold");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "operation");
        for(Object object1: iterable0) {
            object0 = function20.invoke(object0, object1);
        }
        return object0;
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Comparator comparator0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$reduceIndexed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function30, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            int v = 1;
            while(iterator0.hasNext()) {
                if(v < 0) {
                    if(PlatformImplementationsKt.O0000000000(1, 3, 0)) {
                        CollectionsKt.eoS();
                        goto label_12;
                    }
                    throw new ArithmeticException("Index overflow has happened.");
                }
            label_12:
                Object object1 = iterator0.next();
                object0 = function30.invoke(Integer.valueOf(v), object0, object1);
                ++v;
            }
            return object0;
        }
        throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Random random0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "$this$random");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(random0, "random");
        if(!collection0.isEmpty()) {
            return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, random0.nextInt(collection0.size()));
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, Function1 function10) {
        return v < 0 || v > CollectionsKt.gG(list0) ? function10.invoke(Integer.valueOf(v)) : list0.get(v);
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Object object0, Function3 function30) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$reduceRightIndexed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function30, "operation");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        if(listIterator0.hasPrevious()) {
            Object object0;
            for(object0 = listIterator0.previous(); listIterator0.hasPrevious(); object0 = function30.invoke(Integer.valueOf(listIterator0.previousIndex()), listIterator0.previous(), object0)) {
            }
            return object0;
        }
        throw new UnsupportedOperationException("Empty list can\'t be reduced.");
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, Function1 function10) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, Function1 function10, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        if((v1 & 2) != 0) {
            charSequence1 = "";
        }
        if((v1 & 4) != 0) {
            charSequence2 = "";
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            function10 = (Function1)0;
        }
        return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, charSequence0, charSequence1, charSequence2, ((v1 & 8) == 0 ? v : -1), charSequence3, function10);
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Collection collection0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v, int v1, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$windowed");
        SlidingWindowKt.eh(v, v1);
        if(((iterable0 instanceof RandomAccess)) && ((iterable0 instanceof List))) {
            int v2 = ((List)iterable0).size();
            ArrayList arrayList0 = new ArrayList(v2 / v1 + (v2 % v1 == 0 ? 0 : 1));
            for(int v3 = 0; v3 >= 0 && v2 > v3; v3 += v1) {
                int v4 = RangesKt.eB(v, v2 - v3);
                if(v4 < v && !z) {
                    return arrayList0;
                }
                ArrayList arrayList1 = new ArrayList(v4);
                for(int v5 = 0; v5 < v4; ++v5) {
                    arrayList1.add(((List)iterable0).get(v5 + v3));
                }
                arrayList0.add(arrayList1);
            }
            return arrayList0;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator iterator0 = SlidingWindowKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0.iterator(), v, v1, z, false);
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            arrayList2.add(((List)object0));
        }
        return arrayList2;
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v, int v1, boolean z, int v2, Object object0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v, int v1, boolean z, Function1 function10) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, int v, int v1, boolean z, Function1 function10, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 1;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        return CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, v, v1, z, function10);
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Iterable iterable1, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$filterIndexed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "predicate");
        Collection collection0 = new ArrayList();
        int v = 0;
        for(Object object0: iterable0) {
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
        return (List)collection0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Sequence sequence0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object[] arr_object) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object[] arr_object, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$zip");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_object, "other");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "transform");
        ArrayList arrayList0 = new ArrayList(Math.min(CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, 10), arr_object.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_object.length) {
                return arrayList0;
            }
            arrayList0.add(function20.invoke(object0, arr_object[v]));
            ++v;
        }
        return arrayList0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$slice");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "indices");
        int v = CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, 10);
        if(v == 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList0 = new ArrayList(v);
        for(Object object0: iterable0) {
            arrayList0.add(list0.get(((Number)object0).intValue()));
        }
        return arrayList0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, IntRange intRange0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Map map0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Map map0, Function1 function10, Function1 function11) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function1 function10, Function1 function11) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Random random0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Object object0) {
    }

    private static final Object gP(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$component1");
        return list0.get(0);
    }

    private static final Object gQ(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$component2");
        return list0.get(1);
    }

    private static final Object gR(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$component3");
        return list0.get(2);
    }

    private static final Object gS(List list0) {
    }

    private static final Object gT(List list0) {
    }

    public static final Object gU(List list0) {
    }

    public static final Object gV(List list0) {
    }

    public static final Object gW(List list0) {
    }

    public static final Object gX(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$lastOrNull");
        return list0.isEmpty() ? null : list0.get(list0.size() - 1);
    }

    public static final Object gY(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$single");
        switch(list0.size()) {
            case 0: {
                throw new NoSuchElementException("List is empty.");
            }
            case 1: {
                return list0.get(0);
            }
            default: {
                throw new IllegalArgumentException("List has more than one element.");
            }
        }
    }

    public static final Object gZ(List list0) {
    }

    public static final void ha(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$sortDescending");
        CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, ComparisonsKt.reverseOrder());
    }

    public static final List hb(List list0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(list0, "$this$requireNoNulls");
        for(Object object0: list0) {
            if(object0 != null) {
                continue;
            }
            throw new IllegalArgumentException("null element found in " + list0 + '.');
        }
        return list0;
    }

    public static final int[] toIntArray(Collection collection0) {
    }
}

