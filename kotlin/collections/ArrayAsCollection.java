package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

final class ArrayAsCollection implements Collection, KMappedMarker {
    private final boolean nwo;
    private final Object[] values;

    public ArrayAsCollection(Object[] arr_object, boolean z) {
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
    }

    public final boolean eoF() {
    }

    public int getSize() {
    }

    public final Object[] getValues() {
        return this.values;
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }

    @Override
    public final int size() {
    }

    @Override
    public final Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }
}

