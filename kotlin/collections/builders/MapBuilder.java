package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap.Entry;
import kotlin.jvm.internal.markers.KMutableMap;

public final class MapBuilder implements Map, KMutableMap {
    static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Companion mapBuilder$Companion0, int v) {
            return mapBuilder$Companion0.Yi(v);
        }

        private final int Yi(int v) {
        }

        private final int Yj(int v) {
        }
    }

    public static final class EntriesItr extends Itr implements Iterator, KMutableIterator {
        public EntriesItr(MapBuilder mapBuilder0) {
        }

        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0) {
        }

        public EntryRef epA() {
        }

        public final int epB() {
        }

        @Override
        public Object next() {
            return this.epA();
        }
    }

    public static final class EntryRef implements Map.Entry, Entry {
        private final int index;
        private final MapBuilder nxF;

        public EntryRef(MapBuilder mapBuilder0, int v) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Object getKey() {
        }

        @Override
        public Object getValue() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public Object setValue(Object object0) {
            this.nxF.epv();
            Object[] arr_object = MapBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nxF);
            Object object1 = arr_object[this.index];
            arr_object[this.index] = object0;
            return object1;
        }

        @Override
        public String toString() {
        }
    }

    public static class Itr {
        private int index;
        private int lastIndex;
        private final MapBuilder nxF;

        public Itr(MapBuilder mapBuilder0) {
        }

        public final void Yk(int v) {
        }

        public final void Yl(int v) {
        }

        public final int epC() {
        }

        public final int epD() {
        }

        public final void epE() {
            while(true) {
            label_0:
                int v = MapBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nxF);
                if(this.index >= v) {
                    return;
                }
                int v1 = this.index;
                if(MapBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nxF)[v1] < 0) {
                    this.index = v1 + 1;
                    goto label_0;
                }
                return;
            }
        }

        public final MapBuilder epF() {
            return this.nxF;
        }

        public final boolean hasNext() {
        }

        public final void remove() {
        }
    }

    public static final class KeysItr extends Itr implements Iterator, KMutableIterator {
        public KeysItr(MapBuilder mapBuilder0) {
        }

        @Override
        public Object next() {
        }
    }

    public static final class ValuesItr extends Itr implements Iterator, KMutableIterator {
        public ValuesItr(MapBuilder mapBuilder0) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(mapBuilder0, "map");
            super(mapBuilder0);
        }

        @Override
        public Object next() {
        }
    }

    private static final int INITIAL_CAPACITY;
    private boolean isReadOnly;
    private int length;
    private int nxA;
    private static final int nxB;
    private static final int nxC;
    private static final int nxD;
    private static final Companion nxE;
    private int nxs;
    private MapBuilderKeys nxt;
    private MapBuilderValues nxu;
    private MapBuilderEntries nxv;
    private Object[] nxw;
    private Object[] nxx;
    private int[] nxy;
    private int[] nxz;
    private int size;

    static {
    }

    public MapBuilder() {
    }

    public MapBuilder(int v) {
    }

    private MapBuilder(Object[] arr_object, Object[] arr_object1, int[] arr_v, int[] arr_v1, int v, int v1) {
        this.nxw = arr_object;
        this.nxx = arr_object1;
        this.nxy = arr_v;
        this.nxz = arr_v1;
        this.nxA = v;
        this.length = v1;
        int v2 = this.epu();
        this.nxs = MapBuilder.nxE.Yj(v2);
    }

    private final boolean Illlllllllllllllllllllllllll(Collection collection0) {
    }

    public final boolean Illllllllllllllllllllllllllll(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "m");
        for(Object object0: collection0) {
            if(object0 != null) {
                try {
                    boolean z = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Map.Entry)object0));
                    if(z) {
                        continue;
                    }
                }
                catch(ClassCastException unused_ex) {
                }
            }
            return false;
        }
        return true;
    }

    private final boolean Kkkk(Map map0) {
    }

    public final boolean Wwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
    }

    private final boolean Wwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0) {
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0) {
        return mapBuilder0.nxw;
    }

    public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0, int v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0, Object[] arr_object) {
    }

    public static final int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0, int v) {
        mapBuilder0.length = v;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0, int[] arr_v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapBuilder mapBuilder0, Object[] arr_object) {
    }

    private final void Yb(int v) {
    }

    private final void Ye(int v) {
        if(this.length > this.size()) {
            this.compact();
        }
        int v1 = 0;
        if(v == this.epu()) {
            ArraysKt.fill(this.nxz, 0, 0, this.epu());
        }
        else {
            this.nxz = new int[v];
            this.nxs = MapBuilder.nxE.Yj(v);
        }
        while(v1 < this.length) {
            if(this.Yf(v1)) {
                ++v1;
                continue;
            }
            throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
        }
    }

    private final boolean Yf(int v) {
    }

    private final void Yg(int v) {
    }

    private final void Yh(int v) {
    }

    public Collection bd() {
    }

    public final Map cMM() {
    }

    @Override
    public void clear() {
    }

    private final void compact() {
        int v2;
        Object[] arr_object = this.nxx;
        int v1 = 0;
        for(int v = 0; true; ++v) {
            v2 = this.length;
            if(v >= v2) {
                break;
            }
            if(this.nxy[v] >= 0) {
                this.nxw[v1] = this.nxw[v];
                if(arr_object != null) {
                    arr_object[v1] = arr_object[v];
                }
                ++v1;
            }
        }
        ListBuilderKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nxw, v1, v2);
        if(arr_object != null) {
            ListBuilderKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, v1, this.length);
        }
        this.length = v1;
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.gB(object0) >= 0;
    }

    @Override
    public boolean containsValue(Object object0) {
    }

    private final void ensureCapacity(int v) {
    }

    @Override
    public final Set entrySet() {
        return this.eoE();
    }

    public Set eoE() {
        MapBuilderEntries mapBuilderEntries0 = this.nxv;
        if(mapBuilderEntries0 == null) {
            MapBuilderEntries mapBuilderEntries1 = new MapBuilderEntries(this);
            this.nxv = mapBuilderEntries1;
            return mapBuilderEntries1;
        }
        return mapBuilderEntries0;
    }

    private final int epu() {
    }

    public final void epv() {
    }

    private final Object[] epw() {
    }

    public final KeysItr epx() {
    }

    public final ValuesItr epy() {
    }

    public final EntriesItr epz() {
        return new EntriesItr(this);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 == this || ((object0 instanceof Map)) && (this.Kkkk(((Map)object0)));
    }

    private final int gB(Object object0) {
    }

    private final int gC(Object object0) {
    }

    public final int gD(Object object0) {
    }

    public final int gE(Object object0) {
    }

    public final boolean gF(Object object0) {
    }

    @Override
    public Object get(Object object0) {
    }

    private final int getCapacity() {
        return this.nxw.length;
    }

    public Set getKeys() {
    }

    public int getSize() {
    }

    private final int gh(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public final Set keySet() {
        return this.getKeys();
    }

    @Override
    public Object put(Object object0, Object object1) {
    }

    @Override
    public void putAll(Map map0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "from");
        this.epv();
        this.Illlllllllllllllllllllllllll(map0.entrySet());
    }

    @Override
    public Object remove(Object object0) {
        int v = this.gE(object0);
        if(v < 0) {
            return null;
        }
        Object[] arr_object = this.nxx;
        Intrinsics.checkNotNull(arr_object);
        Object object1 = arr_object[v];
        ListBuilderKt.Wwwwwwwwwwwwwwwwwww(arr_object, v);
        return object1;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public String toString() {
    }

    @Override
    public final Collection values() {
    }
}

