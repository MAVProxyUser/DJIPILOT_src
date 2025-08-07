package com.google.protobuf;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class MapFieldLite extends LinkedHashMap {
    private static final MapFieldLite EMPTY_MAP_FIELD;
    private boolean isMutable;

    static {
    }

    private MapFieldLite() {
        this.isMutable = true;
    }

    private MapFieldLite(Map map0) {
    }

    static int calculateHashCodeForMap(Map map0) {
    }

    private static int calculateHashCodeForObject(Object object0) {
        if((object0 instanceof byte[])) {
            return Internal.hashCode(((byte[])object0));
        }
        if(!(object0 instanceof EnumLite)) {
            return object0.hashCode();
        }
        throw new UnsupportedOperationException();
    }

    private static void checkForNullKeysAndValues(Map map0) {
        for(Object object0: map0.keySet()) {
            Internal.checkNotNull(object0);
            Internal.checkNotNull(map0.get(object0));
        }
    }

    @Override
    public void clear() {
    }

    private static Object copy(Object object0) {
    }

    static Map copy(Map map0) {
    }

    public static MapFieldLite emptyMapField() {
    }

    private void ensureMutable() {
    }

    @Override
    public Set entrySet() {
    }

    private static boolean equals(Object object0, Object object1) {
    }

    static boolean equals(Map map0, Map map1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return MapFieldLite.calculateHashCodeForMap(this);
    }

    public boolean isMutable() {
        return this.isMutable;
    }

    public void makeImmutable() {
        this.isMutable = false;
    }

    public void mergeFrom(MapFieldLite mapFieldLite0) {
    }

    public MapFieldLite mutableCopy() {
    }

    @Override
    public Object put(Object object0, Object object1) {
        this.ensureMutable();
        Internal.checkNotNull(object0);
        Internal.checkNotNull(object1);
        return super.put(object0, object1);
    }

    public Object put(Map.Entry map$Entry0) {
        return this.put(map$Entry0.getKey(), map$Entry0.getValue());
    }

    @Override
    public void putAll(Map map0) {
    }

    @Override
    public Object remove(Object object0) {
    }
}

