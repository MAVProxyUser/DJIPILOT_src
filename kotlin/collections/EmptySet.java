package kotlin.collections;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class EmptySet implements Serializable, Set, KMappedMarker {
    public static final EmptySet INSTANCE;
    private static final long serialVersionUID;

    static {
    }

    @Override
    public boolean add(Object object0) {
    }

    public boolean add(Void void0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public final boolean contains(Object object0) {
    }

    public boolean contains(Void void0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "elements");
        return collection0.isEmpty();
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof Set)) && (((Set)object0).isEmpty());
    }

    public int getSize() {
        return 0;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
    }

    private final Object readResolve() {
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
        return 0;
    }

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }

    @Override
    public String toString() {
    }
}

