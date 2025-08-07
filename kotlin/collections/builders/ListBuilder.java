package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractMutableList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;

public final class ListBuilder extends AbstractMutableList implements List, RandomAccess, KMutableList {
    static final class Itr implements ListIterator, KMutableListIterator {
        private int index;
        private int lastIndex;
        private final ListBuilder nxr;

        public Itr(ListBuilder listBuilder0, int v) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(listBuilder0, "list");
            super();
            this.nxr = listBuilder0;
            this.index = v;
            this.lastIndex = -1;
        }

        @Override
        public void add(Object object0) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public boolean hasPrevious() {
            return this.index > 0;
        }

        @Override
        public Object next() {
            if(this.index < ListBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nxr)) {
                int v = this.index;
                this.index = v + 1;
                this.lastIndex = v;
                return ListBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nxr)[ListBuilder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nxr) + this.lastIndex];
            }
            throw new NoSuchElementException();
        }

        @Override
        public int nextIndex() {
            return this.index;
        }

        @Override
        public Object previous() {
        }

        @Override
        public int previousIndex() {
        }

        @Override
        public void remove() {
            if(this.lastIndex != -1) {
                this.nxr.remove(this.lastIndex);
                this.index = this.lastIndex;
                this.lastIndex = -1;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        }

        @Override
        public void set(Object object0) {
        }
    }

    private Object[] array;
    private boolean isReadOnly;
    private int length;
    private final ListBuilder nxp;
    private final ListBuilder nxq;
    private int offset;

    public ListBuilder() {
    }

    public ListBuilder(int v) {
    }

    private ListBuilder(Object[] arr_object, int v, int v1, boolean z, ListBuilder listBuilder0, ListBuilder listBuilder1) {
        this.array = arr_object;
        this.offset = v;
        this.length = v1;
        this.isReadOnly = z;
        this.nxp = listBuilder0;
        this.nxq = listBuilder1;
    }

    private final void Wwwwwwwwwwwwwwwwww(int v, Object object0) {
        ListBuilder listBuilder0 = this.nxp;
        if(listBuilder0 != null) {
            listBuilder0.Wwwwwwwwwwwwwwwwww(v, object0);
            this.array = this.nxp.array;
            ++this.length;
            return;
        }
        this.ei(v, 1);
        this.array[v] = object0;
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBuilder listBuilder0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBuilder listBuilder0, int v) {
        listBuilder0.offset = v;
    }

    public static final Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBuilder listBuilder0) {
    }

    private final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Collection collection0, boolean z) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBuilder listBuilder0) {
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Collection collection0, int v1) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBuilder listBuilder0, int v) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBuilder listBuilder0, Object[] arr_object) {
    }

    private final void Yb(int v) {
    }

    private final Object Yc(int v) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public void add(int v, Object object0) {
    }

    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    public final List build() {
    }

    @Override
    public void clear() {
    }

    private final void ei(int v, int v1) {
    }

    private final void ej(int v, int v1) {
    }

    private final void ensureCapacity(int v) {
    }

    private final void ept() {
        if(!this.isReadOnly && (this.nxq == null || !this.nxq.isReadOnly)) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean equals(Object object0) {
        return object0 == this || ((object0 instanceof List)) && (this.hc(((List)object0)));
    }

    @Override
    public Object get(int v) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public int getSize() {
        return this.length;
    }

    @Override
    public int hashCode() {
    }

    private final boolean hc(List list0) {
    }

    @Override
    public int indexOf(Object object0) {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public int lastIndexOf(Object object0) {
    }

    @Override
    public ListIterator listIterator() {
    }

    @Override
    public ListIterator listIterator(int v) {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public Object removeAt(int v) {
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }

    @Override  // kotlin.collections.AbstractMutableList
    public Object set(int v, Object object0) {
        this.ept();
        AbstractList.nwg.eb(v, this.length);
        Object[] arr_object = this.array;
        int v1 = this.offset;
        Object object1 = arr_object[v1 + v];
        arr_object[v1 + v] = object0;
        return object1;
    }

    @Override
    public List subList(int v, int v1) {
    }

    @Override
    public String toString() {
    }
}

