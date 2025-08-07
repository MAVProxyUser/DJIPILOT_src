package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class AbstractList extends AbstractCollection implements List, KMappedMarker {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final void IIllllll(int v, int v1, int v2) {
        }

        public final void IIlllllll(int v, int v1, int v2) {
        }

        public final int Kkkkkkkkkkkkkkkkkkkkkkkk(Collection collection0) {
        }

        public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
        }

        public final void eb(int v, int v1) {
        }

        public final void ec(int v, int v1) {
        }
    }

    class IteratorImpl implements Iterator, KMappedMarker {
        private int index;
        final AbstractList nwh;

        public IteratorImpl(AbstractList abstractList0) {
        }

        protected final int getIndex() {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        @Override
        public void remove() {
        }

        protected final void setIndex(int v) {
        }
    }

    class ListIteratorImpl extends IteratorImpl implements ListIterator, KMappedMarker {
        final AbstractList nwh;

        public ListIteratorImpl(AbstractList abstractList0, int v) {
        }

        @Override
        public void add(Object object0) {
        }

        @Override
        public boolean hasPrevious() {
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
        public void set(Object object0) {
        }
    }

    static final class SubList extends AbstractList implements RandomAccess {
        private int _size;
        private final int fromIndex;
        private final AbstractList nwi;

        public SubList(AbstractList abstractList0, int v, int v1) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(abstractList0, "list");
            super();
            this.nwi = abstractList0;
            this.fromIndex = v;
            AbstractList.nwg.IIlllllll(this.fromIndex, v1, this.nwi.size());
            this._size = v1 - this.fromIndex;
        }

        @Override  // kotlin.collections.AbstractList
        public Object get(int v) {
        }

        @Override  // kotlin.collections.AbstractList
        public int getSize() {
        }
    }

    public static final Companion nwg;

    static {
        AbstractList.nwg = new Companion(null);
    }

    @Override
    public void add(int v, Object object0) {
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return (object0 instanceof List) ? AbstractList.nwg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, ((Collection)object0)) : false;
    }

    @Override
    public abstract Object get(int arg1);

    @Override  // kotlin.collections.AbstractCollection
    public abstract int getSize();

    @Override
    public int hashCode() {
    }

    @Override
    public int indexOf(Object object0) {
        int v = 0;
        for(Object object1: this) {
            if(!Intrinsics.areEqual(object1, object0)) {
                ++v;
                continue;
            }
            return v;
        }
        return -1;
    }

    @Override  // kotlin.collections.AbstractCollection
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
    public Object remove(int v) {
    }

    @Override
    public Object set(int v, Object object0) {
    }

    @Override
    public List subList(int v, int v1) {
    }
}

