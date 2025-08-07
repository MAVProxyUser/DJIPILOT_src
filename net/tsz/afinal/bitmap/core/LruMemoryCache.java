package net.tsz.afinal.bitmap.core;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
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
        this.trimToSize(-1);
    }

    public final int evictionCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.evictionCount;
    }

    public final Object get(Object object0) {
        if(object0 != null) {
            synchronized(this) {
                Object object1 = this.map.get(object0);
                if(object1 != null) {
                    ++this.hitCount;
                    return object1;
                }
                ++this.missCount;
                return null;
            }
        }
        throw new NullPointerException("key == null");
    }

    public final int hitCount() {
    }

    public final int maxSize() {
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
        while(true) {
        label_0:
            synchronized(this) {
                if(this.size >= 0 && (!this.map.isEmpty() || this.size == 0)) {
                    if(this.size > v && !this.map.isEmpty()) {
                        Object object0 = this.map.entrySet().iterator().next();
                        Object object1 = ((Map.Entry)object0).getKey();
                        Object object2 = ((Map.Entry)object0).getValue();
                        this.map.remove(object1);
                        this.size -= this.safeSizeOf(object1, object2);
                        ++this.evictionCount;
                        goto label_0;
                    }
                    return;
                }
                throw new IllegalStateException(this.getClass().getName() + ".sizeOf() is reporting inconsistent results!");
            }
        }
        throw throwable0;
    }
}

