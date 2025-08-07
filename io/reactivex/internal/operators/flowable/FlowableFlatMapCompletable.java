package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableFlatMapCompletable extends AbstractFlowableWithUpstream {
    static final class FlatMapCompletableMainSubscriber extends BasicIntQueueSubscription implements FlowableSubscriber {
        final class InnerConsumer extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(((Disposable)this.get()));
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        volatile boolean cancelled;
        final boolean delayErrors;
        final Subscriber downstream;
        final AtomicThrowable errors;
        final Function mapper;
        final int maxConcurrency;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        Subscription upstream;

        FlatMapCompletableMainSubscriber(Subscriber subscriber0, Function function0, boolean z, int v) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerConsumer flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0) {
            this.set.Wwwwwwwwwwwwwwwwwwwwww(flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0);
            this.onComplete();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerConsumer flowableFlatMapCompletable$FlatMapCompletableMainSubscriber$InnerConsumer0, Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return true;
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

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            return null;
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            return v & 2;
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;

    public FlowableFlatMapCompletable(Flowable flowable0, Function function0, boolean z, int v) {
        super(flowable0);
        this.mapper = function0;
        this.delayErrors = z;
        this.maxConcurrency = v;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

