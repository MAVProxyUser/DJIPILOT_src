package kotlin.collections;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

final class EmptyMap implements Serializable, Map, KMappedMarker {
    public static final EmptyMap nwZ;
    private static final long serialVersionUID;

    static {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Void void0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(void0, "value");
        return false;
    }

    public Void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Void void0) {
    }

    public Collection bd() {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean containsKey(Object object0) {
    }

    @Override
    public final boolean containsValue(Object object0) {
    }

    @Override
    public final Set entrySet() {
    }

    public Set eoE() {
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof Map)) && (((Map)object0).isEmpty());
    }

    @Override
    public final Object get(Object object0) {
        return null;
    }

    public Set getKeys() {
        return EmptySet.INSTANCE;
    }

    public int getSize() {
    }

    public Void gw(Object object0) {
        return null;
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
    }

    private final Object readResolve() {
    }

    @Override
    public Object remove(Object object0) {
    }

    @Override
    public final int size() {
    }

    @Override
    public String toString() {
        return "{}";
    }

    @Override
    public final Collection values() {
    }
}

