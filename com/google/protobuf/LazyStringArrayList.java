package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

public class LazyStringArrayList extends AbstractProtobufList implements LazyStringList, RandomAccess {
    static class ByteArrayListView extends AbstractList implements RandomAccess {
        private final LazyStringArrayList list;

        ByteArrayListView(LazyStringArrayList lazyStringArrayList0) {
        }

        @Override
        public void add(int v, Object object0) {
        }

        public void add(int v, byte[] arr_b) {
        }

        @Override
        public Object get(int v) {
        }

        public byte[] get(int v) {
            return this.list.getByteArray(v);
        }

        @Override
        public Object remove(int v) {
        }

        public byte[] remove(int v) {
            String s = this.list.remove(v);
            ++this.modCount;
            return LazyStringArrayList.access$100(s);
        }

        @Override
        public Object set(int v, Object object0) {
        }

        public byte[] set(int v, byte[] arr_b) {
        }

        @Override
        public int size() {
        }
    }

    static class ByteStringListView extends AbstractList implements RandomAccess {
        private final LazyStringArrayList list;

        ByteStringListView(LazyStringArrayList lazyStringArrayList0) {
        }

        public void add(int v, ByteString byteString0) {
        }

        @Override
        public void add(int v, Object object0) {
        }

        public ByteString get(int v) {
        }

        @Override
        public Object get(int v) {
        }

        public ByteString remove(int v) {
        }

        @Override
        public Object remove(int v) {
        }

        public ByteString set(int v, ByteString byteString0) {
        }

        @Override
        public Object set(int v, Object object0) {
            return this.set(v, ((ByteString)object0));
        }

        @Override
        public int size() {
        }
    }

    public static final LazyStringList EMPTY;
    private static final LazyStringArrayList EMPTY_LIST;
    private final List list;

    static {
    }

    public LazyStringArrayList() {
        this(10);
    }

    public LazyStringArrayList(int v) {
    }

    public LazyStringArrayList(LazyStringList lazyStringList0) {
    }

    private LazyStringArrayList(ArrayList arrayList0) {
    }

    public LazyStringArrayList(List list0) {
    }

    static Object access$000(LazyStringArrayList lazyStringArrayList0, int v, byte[] arr_b) {
        return lazyStringArrayList0.setAndReturn(v, arr_b);
    }

    static byte[] access$100(Object object0) {
    }

    static void access$200(LazyStringArrayList lazyStringArrayList0, int v, byte[] arr_b) {
        lazyStringArrayList0.add(v, arr_b);
    }

    static Object access$300(LazyStringArrayList lazyStringArrayList0, int v, ByteString byteString0) {
    }

    static ByteString access$400(Object object0) {
    }

    static void access$500(LazyStringArrayList lazyStringArrayList0, int v, ByteString byteString0) {
    }

    private void add(int v, ByteString byteString0) {
    }

    private void add(int v, byte[] arr_b) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public void add(int v, Object object0) {
    }

    public void add(int v, String s) {
        this.ensureIsMutable();
        this.list.add(v, s);
        ++this.modCount;
    }

    @Override  // com.google.protobuf.LazyStringList
    public void add(ByteString byteString0) {
        this.ensureIsMutable();
        this.list.add(byteString0);
        ++this.modCount;
    }

    @Override  // com.google.protobuf.LazyStringList
    public void add(byte[] arr_b) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean addAll(int v, Collection collection0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean addAll(Collection collection0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public boolean addAllByteArray(Collection collection0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public boolean addAllByteString(Collection collection0) {
    }

    private static byte[] asByteArray(Object object0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public List asByteArrayList() {
    }

    private static ByteString asByteString(Object object0) {
    }

    @Override  // com.google.protobuf.ProtocolStringList
    public List asByteStringList() {
    }

    private static String asString(Object object0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public void clear() {
    }

    static LazyStringArrayList emptyList() {
        return LazyStringArrayList.EMPTY_LIST;
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean equals(Object object0) {
    }

    @Override
    public Object get(int v) {
    }

    public String get(int v) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public byte[] getByteArray(int v) {
        Object object0 = this.list.get(v);
        byte[] arr_b = LazyStringArrayList.asByteArray(object0);
        if(arr_b != object0) {
            this.list.set(v, arr_b);
        }
        return arr_b;
    }

    @Override  // com.google.protobuf.LazyStringList
    public ByteString getByteString(int v) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public Object getRaw(int v) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public List getUnderlyingElements() {
    }

    @Override  // com.google.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public int hashCode() {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean isModifiable() {
    }

    @Override  // com.google.protobuf.LazyStringList
    public void mergeFrom(LazyStringList lazyStringList0) {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public ProtobufList mutableCopyWithCapacity(int v) {
    }

    public LazyStringArrayList mutableCopyWithCapacity(int v) {
        if(v >= this.size()) {
            ArrayList arrayList0 = new ArrayList(v);
            arrayList0.addAll(this.list);
            return new LazyStringArrayList(arrayList0);
        }
        throw new IllegalArgumentException();
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object remove(int v) {
    }

    public String remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean remove(Object object0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean removeAll(Collection collection0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean retainAll(Collection collection0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object set(int v, Object object0) {
        return this.set(v, ((String)object0));
    }

    public String set(int v, String s) {
        this.ensureIsMutable();
        return LazyStringArrayList.asString(this.list.set(v, s));
    }

    @Override  // com.google.protobuf.LazyStringList
    public void set(int v, ByteString byteString0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public void set(int v, byte[] arr_b) {
        this.setAndReturn(v, arr_b);
    }

    private Object setAndReturn(int v, ByteString byteString0) {
    }

    private Object setAndReturn(int v, byte[] arr_b) {
    }

    @Override
    public int size() {
    }
}

