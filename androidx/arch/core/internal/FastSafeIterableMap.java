package androidx.arch.core.internal;

import java.util.HashMap;
import java.util.Map.Entry;

public class FastSafeIterableMap extends SafeIterableMap {
    private HashMap mHashMap;

    public FastSafeIterableMap() {
        this.mHashMap = new HashMap();
    }

    public Map.Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    @Override  // androidx.arch.core.internal.SafeIterableMap
    protected Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    public boolean contains(Object object0) {
    }

    @Override  // androidx.arch.core.internal.SafeIterableMap
    public Object putIfAbsent(Object object0, Object object1) {
    }

    @Override  // androidx.arch.core.internal.SafeIterableMap
    public Object remove(Object object0) {
        Object object1 = super.remove(object0);
        this.mHashMap.remove(object0);
        return object1;
    }
}

