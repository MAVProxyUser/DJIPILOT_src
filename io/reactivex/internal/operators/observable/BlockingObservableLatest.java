package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingObservableLatest implements Iterable {
    static final class BlockingObservableLatestIterator extends DisposableObserver implements Iterator {
        Notification njb;
        final Semaphore notify;
        final AtomicReference value;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override
        public void remove() {
        }
    }

    final ObservableSource source;

    public BlockingObservableLatest(ObservableSource observableSource0) {
    }

    @Override
    public Iterator iterator() {
    }
}

