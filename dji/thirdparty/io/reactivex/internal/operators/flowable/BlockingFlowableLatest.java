package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Notification;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingFlowableLatest implements Iterable {
    static final class LatestSubscriberIterator extends DisposableSubscriber implements Iterator {
        Notification iteratorNotification;
        final Semaphore notify;
        final AtomicReference value;

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        public void onNext(Notification notification0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override
        public void remove() {
        }
    }

    final Publisher source;

    public BlockingFlowableLatest(Publisher publisher0) {
    }

    @Override
    public Iterator iterator() {
    }
}

