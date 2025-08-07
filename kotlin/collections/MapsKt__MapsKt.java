package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

public class MapsKt__MapsKt extends MapsKt__MapsJVMKt {
    public static final Map Illllllllll(Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iterable0, "$this$toMap");
        if((iterable0 instanceof Collection)) {
            switch(((Collection)iterable0).size()) {
                case 0: {
                    return MapsKt.emptyMap();
                }
                case 1: {
                    break;
                }
                default: {
                    return MapsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, new LinkedHashMap(MapsKt.XX(((Collection)iterable0).size())));
                }
            }
            if((iterable0 instanceof List)) {
                return MapsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Pair)((List)iterable0).get(0)));
            }
            Object object0 = iterable0.iterator().next();
            return MapsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Pair)object0));
        }
        return MapsKt.Kkkkkkkkkkk(MapsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterable0, new LinkedHashMap()));
    }

    public static final Map Kkkkkkkkkkk(Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$optimizeReadOnlyMap");
        switch(map0.size()) {
            case 0: {
                return MapsKt.emptyMap();
            }
            case 1: {
                return MapsKt.Kkkkkkkkkkkkkkkkkk(map0);
            }
            default: {
                return map0;
            }
        }
    }

    public static final Map Kkkkkkkkkkkk(Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$toMutableMap");
        return new LinkedHashMap(map0);
    }

    public static final Map Kkkkkkkkkkkkk(Map map0) {
    }

    private static final Iterator Kkkkkkkkkkkkkk(Map map0) {
    }

    private static final Iterator Kkkkkkkkkkkkkkk(Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$iterator");
        return map0.entrySet().iterator();
    }

    private static final Map Kkkkkkkkkkkkkkkk(Map map0) {
    }

    private static final boolean Kkkkkkkkkkkkkkkkk(Map map0) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwww(int v, Function1 function10) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwww(Map map0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
    }

    private static final Pair Wwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
        return new Pair(map$Entry0.getKey(), map$Entry0.getValue());
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
    }

    public static final LinkedHashMap Wwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$minusAssign");
        map0.remove(object0);
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
    }

    public static final HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Function1 function10) {
        Map map0 = MapsKt.eoY();
        function10.invoke(map0);
        return MapsKt.Kkkkkkkkkkkkkkkkkkkkkk(map0);
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_pair, "pairs");
        return arr_pair.length <= 0 ? MapsKt.emptyMap() : MapsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_pair, new LinkedHashMap(MapsKt.XX(arr_pair.length)));
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Iterable iterable0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Sequence sequence0) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Iterable iterable0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Map map1, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Sequence sequence0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Map map1) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0, Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$getOrPut");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function00, "defaultValue");
        Object object1 = map0.get(object0);
        if(object1 == null) {
            object1 = function00.invoke();
            map0.put(object0, object1);
        }
        return object1;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Map map1) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Map map1, Function1 function10) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Iterable iterable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$plusAssign");
        MapsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(map0, iterable0);
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Sequence sequence0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Pair[] arr_pair) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0, Function0 function00) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Iterable iterable0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Map map1) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Map map1, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Sequence sequence0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Pair[] arr_pair) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Pair pair0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$plusAssign");
        map0.put(pair0.getFirst(), pair0.getSecond());
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object[] arr_object) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0, Function0 function00) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function0 function00) {
        return map0.isEmpty() ? function00.invoke() : map0;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Map map0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Map map1, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$mapValuesTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map1, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        for(Object object0: map0.entrySet()) {
            map1.put(((Map.Entry)object0).getKey(), function10.invoke(object0));
        }
        return map1;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Pair pair0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object[] arr_object) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sequence sequence0, Map map0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair, Map map0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Iterable iterable0) {
    }

    private static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Object object0, Object object1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$set");
        map0.put(object0, object1);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Sequence sequence0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Pair[] arr_pair) {
    }

    public static final Map emptyMap() {
        EmptyMap emptyMap0 = EmptyMap.nwZ;
        if(emptyMap0 != null) {
            return emptyMap0;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
    }

    private static final Map eoZ() {
    }

    private static final Map epa() {
    }

    private static final HashMap epb() {
    }

    private static final LinkedHashMap epc() {
    }
}

