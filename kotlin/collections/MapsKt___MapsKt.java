package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

class MapsKt___MapsKt extends MapsKt__MapsKt {
    public static final Sequence Kkkkk(Map map0) {
    }

    private static final Iterable Kkkkkk(Map map0) {
    }

    public static final boolean Kkkkkkk(Map map0) {
    }

    private static final int Kkkkkkkk(Map map0) {
        return map0.size();
    }

    public static final boolean Kkkkkkkkk(Map map0) {
    }

    public static final List Kkkkkkkkkk(Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$toList");
        if(map0.size() == 0) {
            return CollectionsKt.emptyList();
        }
        Iterator iterator0 = map0.entrySet().iterator();
        if(!iterator0.hasNext()) {
            return CollectionsKt.emptyList();
        }
        Object object0 = iterator0.next();
        if(!iterator0.hasNext()) {
            return CollectionsKt.listOf(new Pair(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue()));
        }
        ArrayList arrayList0 = new ArrayList(map0.size());
        arrayList0.add(new Pair(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue()));
        do {
            Object object1 = iterator0.next();
            arrayList0.add(new Pair(((Map.Entry)object1).getKey(), ((Map.Entry)object1).getValue()));
        }
        while(iterator0.hasNext());
        return arrayList0;
    }

    public static final Map Kkkkkkkkkkkkkkkkkkkkkkkk(Map map0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$onEach");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "action");
        for(Object object0: map0.entrySet()) {
            function10.invoke(((Map.Entry)object0));
        }
        return map0;
    }

    public static final boolean Kkkkkkkkkkkkkkkkkkkkkkkkk(Map map0, Function1 function10) {
    }

    private static final Comparable Kkkkkkkkkkkkkkkkkkkkkkkkkk(Map map0, Function1 function10) {
    }

    private static final Float Www(Map map0, Function1 function10) {
    }

    private static final Double Wwww(Map map0, Function1 function10) {
    }

    private static final Comparable Wwwww(Map map0, Function1 function10) {
    }

    private static final float Wwwwww(Map map0, Function1 function10) {
    }

    private static final double Wwwwwww(Map map0, Function1 function10) {
    }

    private static final Map.Entry Wwwwwwww(Map map0, Function1 function10) {
        Iterator iterator0 = map0.entrySet().iterator();
        if(!iterator0.hasNext()) {
            return (Map.Entry)null;
        }
        Object object0 = iterator0.next();
        if(iterator0.hasNext()) {
            Comparable comparable0 = (Comparable)function10.invoke(object0);
            do {
            label_6:
                Object object1 = iterator0.next();
                Comparable comparable1 = (Comparable)function10.invoke(object1);
                if(comparable0.compareTo(comparable1) > 0) {
                    object0 = object1;
                    comparable0 = comparable1;
                }
                if(iterator0.hasNext()) {
                    goto label_6;
                }
                return (Map.Entry)object0;
            }
            while(true);
        }
        return (Map.Entry)object0;
    }

    public static final Map.Entry Wwwwwwwww(Map map0, Function1 function10) {
    }

    private static final Comparable Wwwwwwwwww(Map map0, Function1 function10) {
    }

    private static final Float Wwwwwwwwwww(Map map0, Function1 function10) {
        Iterator iterator0 = map0.entrySet().iterator();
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

    private static final Double Wwwwwwwwwwww(Map map0, Function1 function10) {
    }

    private static final Comparable Wwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    private static final float Wwwwwwwwwwwwww(Map map0, Function1 function10) {
        Iterator iterator0 = map0.entrySet().iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            float f;
            for(f = ((Number)function10.invoke(object0)).floatValue(); iterator0.hasNext(); f = Math.max(f, ((Number)function10.invoke(object1)).floatValue())) {
                Object object1 = iterator0.next();
            }
            return f;
        }
        throw new NoSuchElementException();
    }

    private static final double Wwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    private static final Map.Entry Wwwwwwwwwwwwwwww(Map map0, Function1 function10) {
        Iterator iterator0 = map0.entrySet().iterator();
        if(!iterator0.hasNext()) {
            return (Map.Entry)null;
        }
        Object object0 = iterator0.next();
        if(iterator0.hasNext()) {
            Comparable comparable0 = (Comparable)function10.invoke(object0);
            do {
            label_6:
                Object object1 = iterator0.next();
                Comparable comparable1 = (Comparable)function10.invoke(object1);
                if(comparable0.compareTo(comparable1) < 0) {
                    object0 = object1;
                    comparable0 = comparable1;
                }
                if(iterator0.hasNext()) {
                    goto label_6;
                }
                return (Map.Entry)object0;
            }
            while(true);
        }
        return (Map.Entry)object0;
    }

    private static final Map.Entry Wwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final int Wwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "$this$flatMap");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        Collection collection0 = new ArrayList();
        for(Object object0: map0.entrySet()) {
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function10.invoke(((Map.Entry)object0))));
        }
        return (List)collection0;
    }

    private static final Map.Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Collection collection0, Function1 function10) {
    }

    public static final Map.Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Collection collection0, Function1 function10) {
    }

    private static final Map.Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Collection collection0, Function1 function10) {
    }

    private static final Map.Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Comparator comparator0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Collection collection0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Function2 function20) {
    }
}

