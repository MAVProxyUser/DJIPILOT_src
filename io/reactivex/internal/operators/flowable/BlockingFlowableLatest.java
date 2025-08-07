package io.reactivex.internal.operators.flowable;

import io.reactivex.Notification;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;

public final class BlockingFlowableLatest implements Iterable {
    static final class LatestSubscriberIterator extends DisposableSubscriber implements Iterator {
        Notification njb;
        final Semaphore notify;
        final AtomicReference value;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
        }

        @Override
        public boolean hasNext() {
            if(this.njb != null && (this.njb.isOnError())) {
                throw ExceptionHelper.wrapOrThrow(this.njb.getError());
            }
            if((this.njb == null || (this.njb.isOnNext())) && this.njb == null) {
                try {
                    BlockingHelper.ejB();
                    this.notify.acquire();
                }
                catch(InterruptedException interruptedException0) {
                    this.dispose();
                    this.njb = Notification.am(interruptedException0);
                    throw ExceptionHelper.wrapOrThrow(interruptedException0);
                }
                Notification notification0 = (Notification)this.value.getAndSet(null);
                this.njb = notification0;
                if(notification0.isOnError()) {
                    throw ExceptionHelper.wrapOrThrow(notification0.getError());
                }
            }
            return this.njb.isOnNext();
        }

        @Override
        public Object next() {
            if((this.hasNext()) && (this.njb.isOnNext())) {
                Object object0 = this.njb.getValue();
                this.njb = null;
                return object0;
            }
            throw new NoSuchElementException();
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

