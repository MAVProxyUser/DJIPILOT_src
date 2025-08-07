package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import org.reactivestreams.Subscription;

public final class BlockingFlowableIterable implements Iterable {
    static final class BlockingFlowableIterator extends AtomicReference implements FlowableSubscriber, Disposable, Runnable, Iterator {
        final long batchSize;
        final Condition condition;
        volatile boolean done;
        Throwable error;
        final long limit;
        final Lock lock;
        long produced;
        final SpscArrayQueue queue;
        private static final long serialVersionUID;

        BlockingFlowableIterator(int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override
        public boolean hasNext() {
            while(true) {
                boolean z = this.queue.isEmpty();
                if(this.done) {
                    Throwable throwable0 = this.error;
                    if(throwable0 != null) {
                        throw ExceptionHelper.wrapOrThrow(throwable0);
                    }
                    if(z) {
                        return false;
                    }
                }
                if(!z) {
                    return true;
                }
                BlockingHelper.ejB();
                this.lock.lock();
                try {
                    while(!this.done && (this.queue.isEmpty())) {
                        this.condition.await();
                    }
                }
                catch(InterruptedException interruptedException0) {
                    try {
                        this.run();
                        throw ExceptionHelper.wrapOrThrow(interruptedException0);
                    }
                    catch(Throwable throwable1) {
                        this.lock.unlock();
                        throw throwable1;
                    }
                }
                catch(Throwable throwable1) {
                    this.lock.unlock();
                    throw throwable1;
                }
                this.lock.unlock();
            }
            return true;
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }

        @Override
        public Object next() {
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

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override
        public void remove() {
        }

        @Override
        public void run() {
            SubscriptionHelper.cancel(this);
            this.signalConsumer();
        }

        void signalConsumer() {
        }
    }

    final int bufferSize;
    final Flowable nja;

    public BlockingFlowableIterable(Flowable flowable0, int v) {
    }

    @Override
    public Iterator iterator() {
    }
}

