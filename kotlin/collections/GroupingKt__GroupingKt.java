package kotlin.collections;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

class GroupingKt__GroupingKt extends GroupingKt__GroupingJVMKt {
    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Object object0, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Map map0) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Map map0, Object object0, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Map map0, Function2 function20, Function3 function30) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Map map0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(grouping0, "$this$reduceTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function30, "operation");
        Iterator iterator0 = grouping0.eoK();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = grouping0.gu(object0);
            Object object2 = map0.get(object1);
            if(object2 != null || (map0.containsKey(object1))) {
                object0 = function30.invoke(object1, object2, object0);
            }
            map0.put(object1, object0);
        }
        return map0;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Map map0, Function4 function40) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Function2 function20, Function3 function30) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(grouping0, "$this$reduce");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function30, "operation");
        Map map0 = new LinkedHashMap();
        Iterator iterator0 = grouping0.eoK();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = grouping0.gu(object0);
            Object object2 = map0.get(object1);
            if(object2 != null || (map0.containsKey(object1))) {
                object0 = function30.invoke(object1, object2, object0);
            }
            map0.put(object1, object0);
        }
        return map0;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Grouping grouping0, Function4 function40) {
    }
}

