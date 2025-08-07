package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Notification;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingOperatorLatest {
    static final class LatestObserverIterator extends Subscriber implements Iterator {
        Notification iNotif;
        final Semaphore notify;
        final AtomicReference value;

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Notification notification0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        @Override
        public void remove() {
        }
    }

    public static Iterable latest(Observable observable0) {
        return new Iterable(observable0) {
            final Observable val$source;

            @Override
            public Iterator iterator() {
            }
        };
    }
}

