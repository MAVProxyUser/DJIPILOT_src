package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Notification;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class BlockingFlowableNext implements Iterable {
    static final class NextIterator implements Iterator {
        private Throwable error;
        private boolean hasNext;
        private boolean isNextConsumed;
        private final Publisher items;
        private Object next;
        private final NextSubscriber observer;
        private boolean started;

        NextIterator(Publisher publisher0, NextSubscriber blockingFlowableNext$NextSubscriber0) {
        }

        @Override
        public boolean hasNext() {
        }

        private boolean moveToNext() {
            try {
                if(!this.started) {
                    this.started = true;
                    this.observer.setWaiting();
                    Flowable.fromPublisher(this.items).materialize().subscribe(this.observer);
                }
                Notification notification0 = this.observer.takeNext();
                if(notification0.isOnNext()) {
                    this.isNextConsumed = false;
                    this.next = notification0.getValue();
                    return true;
                }
                this.hasNext = false;
                if(notification0.isOnComplete()) {
                    return false;
                }
                if(notification0.isOnError()) {
                    this.error = notification0.getError();
                    throw ExceptionHelper.wrapOrThrow(this.error);
                }
                throw new IllegalStateException("Should not reach here");
            }
            catch(InterruptedException interruptedException0) {
                this.observer.dispose();
                this.error = interruptedException0;
                throw ExceptionHelper.wrapOrThrow(interruptedException0);
            }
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

        void setWaiting() {
        }

        public Notification takeNext() throws InterruptedException {
        }
    }

    final Publisher source;

    public BlockingFlowableNext(Publisher publisher0) {
    }

    @Override
    public Iterator iterator() {
    }
}

