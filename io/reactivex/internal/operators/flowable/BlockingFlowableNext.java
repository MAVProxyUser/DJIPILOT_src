package io.reactivex.internal.operators.flowable;

import io.reactivex.Notification;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

public final class BlockingFlowableNext implements Iterable {
    static final class NextIterator implements Iterator {
        private Throwable error;
        private boolean hasNext;
        private boolean isNextConsumed;
        private Object next;
        private final NextSubscriber njd;
        private final Publisher nje;
        private boolean started;

        NextIterator(Publisher publisher0, NextSubscriber blockingFlowableNext$NextSubscriber0) {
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

    static final class NextSubscriber extends DisposableSubscriber {
        private final BlockingQueue buf;
        final AtomicInteger waiting;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
        }

        public Notification eiS() throws InterruptedException {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        void setWaiting() {
        }
    }

    final Publisher source;

    public BlockingFlowableNext(Publisher publisher0) {
    }

    @Override
    public Iterator iterator() {
        NextSubscriber blockingFlowableNext$NextSubscriber0 = new NextSubscriber();
        return new NextIterator(this.source, blockingFlowableNext$NextSubscriber0);
    }
}

