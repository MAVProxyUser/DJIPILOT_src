package com.google.protobuf;

import java.util.ArrayList;
import java.util.List;

final class ProtobufArrayList extends AbstractProtobufList {
    private static final ProtobufArrayList EMPTY_LIST;
    private final List list;

    static {
        ProtobufArrayList.EMPTY_LIST = new ProtobufArrayList(new ArrayList(0));
        ProtobufArrayList.EMPTY_LIST.makeImmutable();
    }

    ProtobufArrayList() {
    }

    private ProtobufArrayList(List list0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public void add(int v, Object object0) {
    }

    public static ProtobufArrayList emptyList() {
        return ProtobufArrayList.EMPTY_LIST;
    }

    @Override
    public Object get(int v) {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public ProtobufList mutableCopyWithCapacity(int v) {
    }

    public ProtobufArrayList mutableCopyWithCapacity(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object remove(int v) {
        this.ensureIsMutable();
        Object object0 = this.list.remove(v);
        ++this.modCount;
        return object0;
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object set(int v, Object object0) {
    }

    @Override
    public int size() {
        return this.list.size();
    }
}

