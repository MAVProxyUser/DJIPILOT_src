package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.markers.KMappedMarker;

public abstract class AbstractCollection implements Collection, KMappedMarker {
    @Override
    public boolean add(Object object0) {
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

    public abstract int getSize();

    @Override
    public boolean isEmpty() {
    }

    @Override
    public abstract Iterator iterator();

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
    public Object[] toArray() {
        return CollectionToArray.Illllllllllllllllllllllllll(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }

    @Override
    public String toString() {
    }
}

