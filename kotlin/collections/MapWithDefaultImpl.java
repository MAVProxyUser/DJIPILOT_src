package kotlin.collections;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

final class MapWithDefaultImpl implements MapWithDefault {
    private final Map map;
    private final Function1 nxb;

    public MapWithDefaultImpl(Map map0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "map");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "default");
        super();
        this.map = map0;
        this.nxb = function10;
    }

    public Collection bd() {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.getMap().containsKey(object0);
    }

    @Override
    public boolean containsValue(Object object0) {
    }

    @Override
    public final Set entrySet() {
    }

    public Set eoE() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public Object get(Object object0) {
    }

    public Set getKeys() {
    }

    @Override  // kotlin.collections.MapWithDefault
    public Map getMap() {
    }

    public int getSize() {
        return this.getMap().size();
    }

    @Override  // kotlin.collections.MapWithDefault
    public Object gx(Object object0) {
        Map map0 = this.getMap();
        Object object1 = map0.get(object0);
        return object1 != null || (map0.containsKey(object0)) ? object1 : this.nxb.invoke(object0);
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

    @Override
    public Object remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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

