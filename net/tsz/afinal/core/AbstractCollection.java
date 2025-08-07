package net.tsz.afinal.core;

import java.util.Collection;
import java.util.Iterator;

public abstract class AbstractCollection implements Collection {
    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(Collection collection0) {
        boolean z = false;
        for(Object object0: collection0) {
            if(!this.add(object0)) {
                continue;
            }
            z = true;
        }
        return z;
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
        boolean z = false;
        Iterator iterator0 = this.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(collection0.contains(object0)) {
                continue;
            }
            iterator0.remove();
            z = true;
        }
        return z;
    }

    @Override
    public abstract int size();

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

