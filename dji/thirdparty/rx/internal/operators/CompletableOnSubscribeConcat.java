package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Completable.CompletableOnSubscribe;
import dji.thirdparty.rx.Completable.CompletableSubscriber;
import dji.thirdparty.rx.Completable;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.internal.util.unsafe.SpscArrayQueue;
import dji.thirdparty.rx.plugins.RxJavaPlugins;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class CompletableOnSubscribeConcat implements CompletableOnSubscribe {
    static final class CompletableConcatSubscriber extends Subscriber {
        final class ConcatInnerSubscriber implements CompletableSubscriber {
            ConcatInnerSubscriber(CompletableConcatSubscriber completableOnSubscribeConcat$CompletableConcatSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
                CompletableConcatSubscriber.this.innerComplete();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }
        }

        static final AtomicIntegerFieldUpdater ONCE;
        final CompletableSubscriber actual;
        volatile boolean done;
        final ConcatInnerSubscriber inner;
        volatile int once;
        final int prefetch;
        final SpscArrayQueue queue;
        final SerialSubscription sr;
        final AtomicInteger wip;

        static {
        }

        public CompletableConcatSubscriber(CompletableSubscriber completable$CompletableSubscriber0, int v) {
        }

        void innerComplete() {
            if(this.wip.decrementAndGet() != 0) {
                this.next();
            }
            if(!this.done) {
                this.request(1L);
            }
        }

        void innerError(Throwable throwable0) {
        }

        void next() {
            boolean z = this.done;
            Completable completable0 = (Completable)this.queue.poll();
            if(completable0 == null) {
                if(z) {
                    if(CompletableConcatSubscriber.ONCE.compareAndSet(this, 0, 1)) {
                        this.actual.onCompleted();
                    }
                    return;
                }
                RxJavaPlugins.getInstance().getErrorHandler();
                new IllegalStateException("Queue is empty?!");
                return;
            }
            completable0.subscribe(this.inner);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            if(CompletableConcatSubscriber.ONCE.compareAndSet(this, 0, 1)) {
                this.actual.onError(throwable0);
                return;
            }
            RxJavaPlugins.getInstance().getErrorHandler();
        }

        public void onNext(Completable completable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
            this.onNext(((Completable)object0));
        }
    }

    final int prefetch;
    final Observable sources;

    public CompletableOnSubscribeConcat(Observable observable0, int v) {
        this.sources = observable0;
        this.prefetch = v;
    }

    public void call(CompletableSubscriber completable$CompletableSubscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

