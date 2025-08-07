package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Notification;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class BlockingOperatorNext {
    static final class NextIterator implements Iterator {
        private Throwable error;
        private boolean hasNext;
        private boolean isNextConsumed;
        private final Observable items;
        private Object next;
        private final NextObserver observer;
        private boolean started;

        NextIterator(Observable observable0, NextObserver blockingOperatorNext$NextObserver0) {
        }

        @Override
        public boolean hasNext() {
            Throwable throwable0 = this.error;
            if(throwable0 == null) {
                if(!this.hasNext) {
                    return false;
                }
                return this.isNextConsumed ? this.moveToNext() : true;
            }
            throw Exceptions.propagate(throwable0);
        }

        private boolean moveToNext() {
            try {
                if(!this.started) {
                    this.started = true;
                    this.observer.setWaiting(1);
                    this.items.materialize().subscribe(this.observer);
                }
                Notification notification0 = this.observer.takeNext();
                if(notification0.isOnNext()) {
                    this.isNextConsumed = false;
                    this.next = notification0.getValue();
                    return true;
                }
                this.hasNext = false;
                if(notification0.isOnCompleted()) {
                    return false;
                }
                if(notification0.isOnError()) {
                    this.error = notification0.getThrowable();
                    throw Exceptions.propagate(this.error);
                }
                throw new IllegalStateException("Should not reach here");
            }
            catch(InterruptedException interruptedException0) {
                this.observer.unsubscribe();
                Thread.currentThread().interrupt();
                this.error = interruptedException0;
                throw Exceptions.propagate(this.error);
            }
        }

        @Override
        public Object next() {
        }

        @Override
        public void remove() {
        }
    }

    static class NextObserver extends Subscriber {
        private final BlockingQueue buf;
        final AtomicInteger waiting;

        NextObserver() {
            this.buf = new ArrayBlockingQueue(1);
            this.waiting = new AtomicInteger();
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

        void setWaiting(int v) {
        }

        public Notification takeNext() throws InterruptedException {
        }
    }

    private BlockingOperatorNext() {
        throw new IllegalStateException("No instances!");
    }

    public static Iterable next(Observable observable0) {

        final class dji.thirdparty.rx.internal.operators.BlockingOperatorNext.1 implements Iterable {
            final Observable val$items;

            dji.thirdparty.rx.internal.operators.BlockingOperatorNext.1(Observable observable0) {
            }

            @Override
            public Iterator iterator() {
            }
        }

    }
}

