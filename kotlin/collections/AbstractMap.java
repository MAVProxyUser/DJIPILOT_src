package kotlin.collections;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class AbstractMap implements Map, KMappedMarker {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
        }

        public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
        }

        public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0, Object object0) {
        }
    }

    private volatile Set nwj;
    private volatile Collection nwk;
    public static final Companion nwl;

    static {
    }

    private final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
    }

    public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
        if(!(map$Entry0 instanceof Map.Entry)) {
            return false;
        }
        Object object0 = map$Entry0.getKey();
        Object object1 = map$Entry0.getValue();
        Object object2 = this.get(object0);
        return (Intrinsics.areEqual(object1, object2) ^ 1) != 0 ? false : object2 != null || (this.containsKey(object0));
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractMap abstractMap0, Map.Entry map$Entry0) {
    }

    public Collection bd() {
        if(this.nwk == null) {
            this.nwk = new AbstractMap.values.1(this);
        }
        Collection collection0 = this.nwk;
        Intrinsics.checkNotNull(collection0);
        return collection0;
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean containsKey(Object object0) {
    }

    @Override
    public boolean containsValue(Object object0) {
    }

    @Override
    public final Set entrySet() {
    }

    public abstract Set eoE();

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public Object get(Object object0) {
    }

    public Set getKeys() {
    }

    public int getSize() {
    }

    private final Map.Entry gs(Object object0) {
        for(Object object1: this.entrySet()) {
            if(!Intrinsics.areEqual(((Map.Entry)object1).getKey(), object0)) {
                continue;
            }
            return (Map.Entry)object1;
        }
        return (Map.Entry)null;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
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
    }

    @Override
    public Object remove(Object object0) {
    }

    @Override
    public final int size() {
    }

    private final String toString(Object object0) {
    }

    @Override
    public String toString() {
    }

    @Override
    public final Collection values() {
    }
}

