package dji.thirdparty.afinal.bitmap.core;

import java.util.LinkedHashMap;
import java.util.Map;

public class LruMemoryCache {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final LinkedHashMap map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public LruMemoryCache(int v) {
    }

    protected Object create(Object object0) {
        return null;
    }

    public final int createCount() {
    }

    protected void entryRemoved(boolean z, Object object0, Object object1, Object object2) {
    }

    public final void evictAll() {
    }

    public final int evictionCount() {
    }

    public final Object get(Object object0) {
    }

    public final int hitCount() {
    }

    public final int maxSize() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.maxSize;
    }

    public final int missCount() {
    }

    public final Object put(Object object0, Object object1) {
    }

    public final int putCount() {
    }

    public final Object remove(Object object0) {
    }

    private int safeSizeOf(Object object0, Object object1) {
        int v = this.sizeOf(object0, object1);
        if(v >= 0) {
            return v;
        }
        throw new IllegalStateException("Negative size: " + object0 + "=" + object1);
    }

    public final int size() {
    }

    protected int sizeOf(Object object0, Object object1) {
    }

    public final Map snapshot() {
        Map map0;
        synchronized(this) {
            map0 = new LinkedHashMap(this.map);
        }
        return map0;
    }

    @Override
    public final String toString() {
    }

    private void trimToSize(int v) {
    }
}

