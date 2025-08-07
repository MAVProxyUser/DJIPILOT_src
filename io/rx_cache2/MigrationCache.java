package io.rx_cache2;

public final class MigrationCache {
    private final Class[] nqH;
    private final int version;

    public MigrationCache(int v, Class[] arr_class) {
        this.version = v;
        this.nqH = arr_class;
    }

    public Class[] evictClasses() {
    }

    public int version() {
        return this.version;
    }
}

