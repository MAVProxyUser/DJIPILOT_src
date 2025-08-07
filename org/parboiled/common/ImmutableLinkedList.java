package org.parboiled.common;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

public class ImmutableLinkedList extends AbstractSequentialList {
    static class IllIterator implements ListIterator {
        private ImmutableLinkedList current;
        private int nextIndex;
        private final ImmutableLinkedList start;

        private IllIterator(ImmutableLinkedList immutableLinkedList0) {
        }

        IllIterator(ImmutableLinkedList immutableLinkedList0, org.parboiled.common.ImmutableLinkedList.1 immutableLinkedList$10) {
            this(immutableLinkedList0);
        }

        @Override
        public void add(Object object0) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public boolean hasPrevious() {
        }

        @Override
        public Object next() {
        }

        @Override
        public int nextIndex() {
        }

        @Override
        public Object previous() {
        }

        @Override
        public int previousIndex() {
        }

        @Override
        public void remove() {
        }

        @Override
        public void set(Object object0) {
        }
    }

    private static final ImmutableLinkedList NIL;
    private final Object head;
    private final ImmutableLinkedList tail;

    static {
    }

    private ImmutableLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public ImmutableLinkedList(Object object0, ImmutableLinkedList immutableLinkedList0) {
    }

    ImmutableLinkedList(org.parboiled.common.ImmutableLinkedList.1 immutableLinkedList$10) {
    }

    static ImmutableLinkedList access$200() {
    }

    static ImmutableLinkedList access$300(ImmutableLinkedList immutableLinkedList0) {
    }

    static Object access$400(ImmutableLinkedList immutableLinkedList0) {
    }

    public static boolean equal(ImmutableLinkedList immutableLinkedList0, ImmutableLinkedList immutableLinkedList1) {
    }

    public static int hashCode(ImmutableLinkedList immutableLinkedList0) {
    }

    public Object head() {
        return this.head;
    }

    @Override
    public boolean isEmpty() {
    }

    public Object last() {
    }

    @Override
    public ListIterator listIterator(int v) {
    }

    public static ImmutableLinkedList nil() {
    }

    public ImmutableLinkedList prepend(Object object0) {
        return new ImmutableLinkedList(object0, this);
    }

    public ImmutableLinkedList reverse() {
    }

    @Override
    public int size() {
        int v = 0;
        for(ImmutableLinkedList immutableLinkedList0 = this; !immutableLinkedList0.isEmpty(); immutableLinkedList0 = immutableLinkedList0.tail()) {
            ++v;
        }
        return v;
    }

    public ImmutableLinkedList tail() {
        return this.tail;
    }

    final class org.parboiled.common.ImmutableLinkedList.1 extends ImmutableLinkedList {
        private final ListIterator iterator;

        @Override  // org.parboiled.common.ImmutableLinkedList
        public Object head() {
            throw new UnsupportedOperationException("head of empty list");
        }

        @Override  // org.parboiled.common.ImmutableLinkedList
        public Object last() {
        }

        @Override  // org.parboiled.common.ImmutableLinkedList
        public ListIterator listIterator(int v) {
        }

        @Override  // org.parboiled.common.ImmutableLinkedList
        public ImmutableLinkedList tail() {
        }
    }

}

