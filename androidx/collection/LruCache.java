package androidx.collection;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class LruCache {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final LinkedHashMap map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public LruCache(int v) {
    }

    protected Object create(Object object0) {
    }

    public final int createCount() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.createCount;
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
        __monitor_enter(this);
        __monitor_exit(this);
        return this.missCount;
    }

    public final Object put(Object object0, Object object1) {
    }

    public final int putCount() {
    }

    public final Object remove(Object object0) {
    }

    public void resize(int v) {
    }

    private int safeSizeOf(Object object0, Object object1) {
    }

    public final int size() {
    }

    protected int sizeOf(Object object0, Object object1) {
    }

    public final Map snapshot() {
    }

    @Override
    public final String toString() {
        String s;
        synchronized(this) {
            int v = this.hitCount + this.missCount;
            s = String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", ((int)this.maxSize), ((int)this.hitCount), ((int)this.missCount), ((int)(v == 0 ? 0 : this.hitCount * 100 / v)));
        }
        return s;
    }

    public void trimToSize(int v) {
    }
}

