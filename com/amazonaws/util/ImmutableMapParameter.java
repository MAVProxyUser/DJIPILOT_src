package com.amazonaws.util;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class ImmutableMapParameter implements Map {
    public static class Builder {
        private final Map entries;

        public ImmutableMapParameter build() {
        }

        public Builder put(Object object0, Object object1) {
            ImmutableMapParameter.access$000(this.entries, object0, object1);
            return this;
        }
    }

    private static final String DUPLICATED_KEY_MESSAGE;
    private static final String UNMODIFIABLE_MESSAGE;
    private final Map map;

    private ImmutableMapParameter(Map map0) {
    }

    ImmutableMapParameter(Map map0, com.amazonaws.util.ImmutableMapParameter.1 immutableMapParameter$10) {
    }

    static void access$000(Map map0, Object object0, Object object1) {
    }

    public static Builder builder() {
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
    public Set entrySet() {
    }

    @Override
    public Object get(Object object0) {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Set keySet() {
    }

    public static ImmutableMapParameter of(Object object0, Object object1) {
    }

    public static ImmutableMapParameter of(Object object0, Object object1, Object object2, Object object3) {
    }

    public static ImmutableMapParameter of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
    }

    public static ImmutableMapParameter of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
    }

    public static ImmutableMapParameter of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        HashMap hashMap0 = new HashMap();
        ImmutableMapParameter.putAndWarnDuplicateKeys(hashMap0, object0, object1);
        ImmutableMapParameter.putAndWarnDuplicateKeys(hashMap0, object2, object3);
        ImmutableMapParameter.putAndWarnDuplicateKeys(hashMap0, object4, object5);
        ImmutableMapParameter.putAndWarnDuplicateKeys(hashMap0, object6, object7);
        ImmutableMapParameter.putAndWarnDuplicateKeys(hashMap0, object8, object9);
        return new ImmutableMapParameter(hashMap0);
    }

    @Override
    public Object put(Object object0, Object object1) {
    }

    @Override
    public void putAll(Map map0) {
    }

    private static void putAndWarnDuplicateKeys(Map map0, Object object0, Object object1) {
    }

    @Override
    public Object remove(Object object0) {
        throw new UnsupportedOperationException("This is an immutable map.");
    }

    @Override
    public int size() {
    }

    @Override
    public Collection values() {
    }

    class com.amazonaws.util.ImmutableMapParameter.1 {
    }

}

