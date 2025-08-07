package kotlin.collections;

import java.util.Comparator;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public class MapsKt__MapsJVMKt extends MapsKt__MapWithDefaultKt {
    private static final int nxc;

    public static final Map Kkkkkkkkkkkkkkkkkk(Map map0) {
    }

    private static final Map Kkkkkkkkkkkkkkkkkkk(Map map0) {
    }

    private static final Properties Kkkkkkkkkkkkkkkkkkkk(Map map0) {
    }

    public static final SortedMap Kkkkkkkkkkkkkkkkkkkkk(Map map0) {
    }

    public static final Map Kkkkkkkkkkkkkkkkkkkkkk(Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "builder");
        return ((MapBuilder)map0).cMM();
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwww(int v, Function1 function10) {
    }

    private static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function1 function10) {
    }

    public static final SortedMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair[] arr_pair) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair pair0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConcurrentMap concurrentMap0, Object object0, Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(concurrentMap0, "$this$getOrPut");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function00, "defaultValue");
        Object object1 = concurrentMap0.get(object0);
        if(object1 == null) {
            Object object2 = function00.invoke();
            Object object3 = concurrentMap0.putIfAbsent(object0, object2);
            return object3 == null ? object2 : object3;
        }
        return object1;
    }

    public static final SortedMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, Pair[] arr_pair) {
    }

    public static final SortedMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0) {
    }

    public static final Map XW(int v) {
    }

    public static final int XX(int v) {
    }

    public static final Map eoY() {
    }
}

