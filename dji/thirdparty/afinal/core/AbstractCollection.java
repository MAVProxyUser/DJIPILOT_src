package dji.thirdparty.afinal.core;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

public abstract class AbstractCollection implements Collection {
    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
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
    public abstract int size();

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        int v = this.size();
        if(v > arr_object.length) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
        }
        int v1 = 0;
        for(Object object0: this) {
            arr_object[v1] = object0;
            ++v1;
        }
        if(v1 < arr_object.length) {
            arr_object[v1] = null;
        }
        return arr_object;
    }

    @Override
    public String toString() {
    }
}

