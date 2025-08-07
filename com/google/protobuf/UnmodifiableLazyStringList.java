package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public class UnmodifiableLazyStringList extends AbstractList implements LazyStringList, RandomAccess {
    private final LazyStringList list;

    public UnmodifiableLazyStringList(LazyStringList lazyStringList0) {
    }

    static LazyStringList access$000(UnmodifiableLazyStringList unmodifiableLazyStringList0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public void add(ByteString byteString0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public void add(byte[] arr_b) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.protobuf.LazyStringList
    public boolean addAllByteArray(Collection collection0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public boolean addAllByteString(Collection collection0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public List asByteArrayList() {
    }

    @Override  // com.google.protobuf.ProtocolStringList
    public List asByteStringList() {
    }

    @Override
    public Object get(int v) {
    }

    public String get(int v) {
        return (String)this.list.get(v);
    }

    @Override  // com.google.protobuf.LazyStringList
    public byte[] getByteArray(int v) {
        return this.list.getByteArray(v);
    }

    @Override  // com.google.protobuf.LazyStringList
    public ByteString getByteString(int v) {
        return this.list.getByteString(v);
    }

    @Override  // com.google.protobuf.LazyStringList
    public Object getRaw(int v) {
        return this.list.getRaw(v);
    }

    @Override  // com.google.protobuf.LazyStringList
    public List getUnderlyingElements() {
    }

    @Override  // com.google.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
    }

    @Override
    public Iterator iterator() {
        return new Iterator() {
            Iterator iter;

            @Override
            public boolean hasNext() {
            }

            @Override
            public Object next() {
            }

            public String next() {
            }

            @Override
            public void remove() {
            }
        };
    }

    @Override
    public ListIterator listIterator(int v) {

        class com.google.protobuf.UnmodifiableLazyStringList.1 implements ListIterator {
            ListIterator iter;
            final int val$index;

            com.google.protobuf.UnmodifiableLazyStringList.1(UnmodifiableLazyStringList unmodifiableLazyStringList0, int v) {
            }

            @Override
            public void add(Object object0) {
                this.add(((String)object0));
            }

            public void add(String s) {
            }

            @Override
            public boolean hasNext() {
            }

            @Override
            public boolean hasPrevious() {
            }

            @Override
            public Object next() {
                return this.next();
            }

            public String next() {
                return (String)this.iter.next();
            }

            @Override
            public int nextIndex() {
                return this.iter.nextIndex();
            }

            @Override
            public Object previous() {
                return this.previous();
            }

            public String previous() {
            }

            @Override
            public int previousIndex() {
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override
            public void set(Object object0) {
            }

            public void set(String s) {
            }
        }

    }

    @Override  // com.google.protobuf.LazyStringList
    public void mergeFrom(LazyStringList lazyStringList0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.protobuf.LazyStringList
    public void set(int v, ByteString byteString0) {
    }

    @Override  // com.google.protobuf.LazyStringList
    public void set(int v, byte[] arr_b) {
    }

    @Override
    public int size() {
    }
}

