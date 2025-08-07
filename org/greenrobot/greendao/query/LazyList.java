package org.greenrobot.greendao.query;

import android.database.Cursor;
import java.io.Closeable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.locks.ReentrantLock;
import org.greenrobot.greendao.InternalQueryDaoAccess;

public class LazyList implements Closeable, List {
    public class LazyIterator implements CloseableListIterator {
        private final boolean closeWhenDone;
        private int index;

        public LazyIterator(LazyList lazyList0, int v, boolean z) {
        }

        @Override
        public void add(Object object0) {
        }

        @Override
        public void close() {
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
            return this.index;
        }

        @Override
        public Object previous() {
        }

        @Override
        public int previousIndex() {
            return this.index - 1;
        }

        @Override
        public void remove() {
        }

        @Override
        public void set(Object object0) {
        }
    }

    private final Cursor cursor;
    private final InternalQueryDaoAccess daoAccess;
    private final List entities;
    private volatile int loadedCount;
    private final ReentrantLock lock;
    private final int size;

    LazyList(InternalQueryDaoAccess internalQueryDaoAccess0, Cursor cursor0, boolean z) {
    }

    static int access$000(LazyList lazyList0) {
    }

    @Override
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
        throw new UnsupportedOperationException();
    }

    protected void checkCached() {
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void close() {
    }

    @Override
    public boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
        this.loadRemaining();
        return this.entities.containsAll(collection0);
    }

    @Override
    public Object get(int v) {
        Object object1;
        List list0 = this.entities;
        if(list0 != null) {
            Object object0 = list0.get(v);
            if(object0 == null) {
                this.lock.lock();
                try {
                    object0 = this.entities.get(v);
                    if(object0 == null) {
                        object0 = this.loadEntity(v);
                        this.entities.set(v, object0);
                        ++this.loadedCount;
                        if(this.loadedCount == this.size) {
                            this.cursor.close();
                        }
                    }
                }
                catch(Throwable throwable0) {
                    this.lock.unlock();
                    throw throwable0;
                }
                this.lock.unlock();
                return object0;
            }
            return object0;
        }
        this.lock.lock();
        try {
            object1 = this.loadEntity(v);
        }
        catch(Throwable throwable1) {
            this.lock.unlock();
            throw throwable1;
        }
        this.lock.unlock();
        return object1;
    }

    public int getLoadedCount() {
    }

    @Override
    public int indexOf(Object object0) {
    }

    public boolean isClosed() {
        return this.cursor.isClosed();
    }

    @Override
    public boolean isEmpty() {
    }

    public boolean isLoadedCompletely() {
        return this.loadedCount == this.size;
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
        return new LazyIterator(this, v, false);
    }

    public CloseableListIterator listIterator() {
    }

    public CloseableListIterator listIteratorAutoClose() {
    }

    protected Object loadEntity(int v) {
    }

    public void loadRemaining() {
    }

    public Object peek(int v) {
    }

    @Override
    public Object remove(int v) {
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
        throw new UnsupportedOperationException();
    }

    @Override
    public int size() {
        return this.size;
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
}

