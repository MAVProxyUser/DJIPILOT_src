package kotlin.collections;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class EmptyList implements Serializable, List, RandomAccess, KMappedMarker {
    public static final EmptyList INSTANCE;
    private static final long serialVersionUID;

    static {
        EmptyList.INSTANCE = new EmptyList();
    }

    @Override
    public void add(int v, Object object0) {
    }

    public void add(int v, Void void0) {
    }

    @Override
    public boolean add(Object object0) {
    }

    public boolean add(Void void0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public Void get(int v) {
        throw new IndexOutOfBoundsException("Empty list doesn\'t contain element at index " + v + '.');
    }

    public int getSize() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public final int indexOf(Object object0) {
        return (object0 instanceof Void) ? this.indexOf(((Void)object0)) : -1;
    }

    public int indexOf(Void void0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(void0, "element");
        return -1;
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public final int lastIndexOf(Object object0) {
    }

    public int lastIndexOf(Void void0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(void0, "element");
        return -1;
    }

    @Override
    public ListIterator listIterator() {
    }

    @Override
    public ListIterator listIterator(int v) {
    }

    private final Object readResolve() {
    }

    @Override
    public Object remove(int v) {
    }

    public Void remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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
    public Object set(int v, Object object0) {
    }

    public Void set(int v, Void void0) {
    }

    @Override
    public final int size() {
        return 0;
    }

    @Override
    public List subList(int v, int v1) {
    }

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }

    @Override
    public String toString() {
        return "[]";
    }
}

