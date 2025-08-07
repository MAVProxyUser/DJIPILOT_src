package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Notification;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingObservableLatest implements Iterable {
    static final class BlockingObservableLatestIterator extends DisposableObserver implements Iterator {
        Notification iteratorNotification;
        final Semaphore notify;
        final AtomicReference value;

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Notification notification0) {
            if(this.value.getAndSet(notification0) == null) {
                this.notify.release();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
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
        Iterator iterator0 = new BlockingObservableLatestIterator();
        Observable.wrap(this.source).materialize().subscribe(((Observer)iterator0));
        return iterator0;
    }
}

