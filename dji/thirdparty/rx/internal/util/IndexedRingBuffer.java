package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Func1;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class IndexedRingBuffer implements Subscription {
    static class ElementSection {
        final AtomicReferenceArray array;
        final AtomicReference next;

        ElementSection() {
            this.array = new AtomicReferenceArray(IndexedRingBuffer.SIZE);
            this.next = new AtomicReference();
        }

        ElementSection getNext() {
        }
    }

    static class IndexSection {
        private final AtomicReference _next;
        private final AtomicIntegerArray unsafeArray;

        public int getAndSet(int v, int v1) {
        }

        IndexSection getNext() {
        }

        public void set(int v, int v1) {
            this.unsafeArray.set(v, v1);
        }
    }

    private static final ObjectPool POOL;
    static final int SIZE;
    static int _size;
    private final ElementSection elements;
    final AtomicInteger index;
    private final IndexSection removed;
    final AtomicInteger removedIndex;

    static {
        IndexedRingBuffer.POOL = new ObjectPool() {
            protected IndexedRingBuffer createObject() {
            }

            @Override  // dji.thirdparty.rx.internal.util.ObjectPool
            protected Object createObject() {
            }
        };
        IndexedRingBuffer._size = 0x100;
        IndexedRingBuffer._size = 8;
        String s = System.getProperty("rx.indexed-ring-buffer.size");
        if(s != null) {
            try {
                IndexedRingBuffer._size = Integer.parseInt(s);
            }
            catch(Exception exception0) {
                System.err.println("Failed to set \'rx.indexed-ring-buffer.size\' with value " + s + " => " + exception0.getMessage());
            }
        }
        IndexedRingBuffer.SIZE = IndexedRingBuffer._size;
    }

    IndexedRingBuffer() {
        this.elements = new ElementSection();
        this.removed = new IndexSection();
        this.index = new AtomicInteger();
        this.removedIndex = new AtomicInteger();
    }

    public int add(Object object0) {
    }

    private int forEach(Func1 func10, int v, int v1) {
    }

    public int forEach(Func1 func10) {
    }

    public int forEach(Func1 func10, int v) {
    }

    private ElementSection getElementSection(int v) {
        int v1 = IndexedRingBuffer.SIZE;
        if(v < v1) {
            return this.elements;
        }
        ElementSection indexedRingBuffer$ElementSection0 = this.elements;
        for(int v2 = 0; v2 < v / v1; ++v2) {
            indexedRingBuffer$ElementSection0 = indexedRingBuffer$ElementSection0.getNext();
        }
        return indexedRingBuffer$ElementSection0;
    }

    private int getIndexForAdd() {
    }

    private int getIndexFromPreviouslyRemoved() {
        int v;
        synchronized(this) {
            do {
                v = this.removedIndex.get();
                if(v <= 0) {
                    return -1;
                }
            }
            while(!this.removedIndex.compareAndSet(v, v - 1));
        }
        return v - 1;
    }

    private IndexSection getIndexSection(int v) {
    }

    public static IndexedRingBuffer getInstance() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    private void pushRemovedIndex(int v) {
        synchronized(this) {
            int v1 = this.removedIndex.getAndIncrement();
            if(v1 < IndexedRingBuffer.SIZE) {
                this.removed.set(v1, v);
            }
            else {
                this.getIndexSection(v1).set(v1 % IndexedRingBuffer.SIZE, v);
            }
        }
    }

    public void releaseToPool() {
    }

    public Object remove(int v) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
        this.releaseToPool();
    }
}

