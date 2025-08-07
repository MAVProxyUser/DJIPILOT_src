package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class BlockingObservableIterable implements Iterable {
    static final class BlockingObservableIterator extends AtomicReference implements Observer, Disposable, Iterator {
        final Condition condition;
        volatile boolean done;
        Throwable error;
        final Lock lock;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;

        BlockingObservableIterator(int v) {
            this.queue = new SpscLinkedArrayQueue(v);
            this.lock = new ReentrantLock();
            this.condition = this.lock.newCondition();
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override
        public boolean hasNext() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public Object next() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        void signalConsumer() {
        }
    }

    final int bufferSize;
    final ObservableSource source;

    public BlockingObservableIterable(ObservableSource observableSource0, int v) {
    }

    @Override
    public Iterator iterator() {
    }
}

