package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Notification;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class BlockingObservableNext implements Iterable {
    static final class NextIterator implements Iterator {
        private Throwable error;
        private boolean hasNext;
        private boolean isNextConsumed;
        private final ObservableSource items;
        private Object next;
        private final NextObserver observer;
        private boolean started;

        NextIterator(ObservableSource observableSource0, NextObserver blockingObservableNext$NextObserver0) {
        }

        @Override
        public boolean hasNext() {
        }

        private boolean moveToNext() {
            Notification notification0;
            if(!this.started) {
                this.started = true;
                this.observer.setWaiting();
                new ObservableMaterialize(this.items).subscribe(this.observer);
            }
            try {
                notification0 = this.observer.takeNext();
            }
            catch(InterruptedException interruptedException0) {
                this.observer.dispose();
                this.error = interruptedException0;
                throw ExceptionHelper.wrapOrThrow(interruptedException0);
            }
            if(notification0.isOnNext()) {
                this.isNextConsumed = false;
                this.next = notification0.getValue();
                return true;
            }
            this.hasNext = false;
            if(notification0.isOnComplete()) {
                return false;
            }
            this.error = notification0.getError();
            throw ExceptionHelper.wrapOrThrow(this.error);
        }

        @Override
        public Object next() {
            Throwable throwable0 = this.error;
            if(throwable0 == null) {
                if(this.hasNext()) {
                    this.isNextConsumed = true;
                    return this.next;
                }
                throw new NoSuchElementException("No more elements");
            }
            throw ExceptionHelper.wrapOrThrow(throwable0);
        }

        @Override
        public void remove() {
        }
    }

    static final class NextObserver extends DisposableObserver {
        private final BlockingQueue buf;
        final AtomicInteger waiting;

        NextObserver() {
            this.buf = new ArrayBlockingQueue(1);
            this.waiting = new AtomicInteger();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            RxJavaPlugins.onError(throwable0);
        }

        public void onNext(Notification notification0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        void setWaiting() {
        }

        public Notification takeNext() throws InterruptedException {
            this.setWaiting();
            return (Notification)this.buf.take();
        }
    }

    final ObservableSource source;

    public BlockingObservableNext(ObservableSource observableSource0) {
    }

    @Override
    public Iterator iterator() {
    }
}

