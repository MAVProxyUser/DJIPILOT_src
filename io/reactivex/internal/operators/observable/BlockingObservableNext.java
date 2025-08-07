package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.observers.DisposableObserver;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class BlockingObservableNext implements Iterable {
    static final class NextIterator implements Iterator {
        private Throwable error;
        private boolean hasNext;
        private boolean isNextConsumed;
        private Object next;
        private final NextObserver nlv;
        private final ObservableSource nlw;
        private boolean started;

        NextIterator(ObservableSource observableSource0, NextObserver blockingObservableNext$NextObserver0) {
        }

        @Override
        public boolean hasNext() {
        }

        private boolean moveToNext() {
        }

        @Override
        public Object next() {
        }

        @Override
        public void remove() {
        }
    }

    static final class NextObserver extends DisposableObserver {
        private final BlockingQueue buf;
        final AtomicInteger waiting;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
        }

        public Notification eiS() throws InterruptedException {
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

        void setWaiting() {
        }
    }

    final ObservableSource source;

    public BlockingObservableNext(ObservableSource observableSource0) {
    }

    @Override
    public Iterator iterator() {
    }
}

