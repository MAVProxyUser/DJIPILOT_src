package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableTimeout extends AbstractFlowableWithUpstream {
    static final class TimeoutConsumer extends AtomicReference implements FlowableSubscriber, Disposable {
        final long idx;
        final TimeoutSelectorSupport parent;
        private static final long serialVersionUID;

        TimeoutConsumer(long v, TimeoutSelectorSupport flowableTimeout$TimeoutSelectorSupport0) {
            this.idx = v;
            this.parent = flowableTimeout$TimeoutSelectorSupport0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
    }

    static final class TimeoutFallbackSubscriber extends SubscriptionArbiter implements FlowableSubscriber, TimeoutSelectorSupport {
        long consumed;
        final Subscriber downstream;
        Publisher fallback;
        final AtomicLong index;
        final Function itemTimeoutIndicator;
        private static final long serialVersionUID;
        final SequentialDisposable task;
        final AtomicReference upstream;

        TimeoutFallbackSubscriber(Subscriber subscriber0, Function function0, Publisher publisher0) {
            super(true);
            this.downstream = subscriber0;
            this.itemTimeoutIndicator = function0;
            this.task = new SequentialDisposable();
            this.upstream = new AtomicReference();
            this.fallback = publisher0;
            this.index = new AtomicLong();
        }

        void Kkkkkkkkkkkkkkkkkkkkkkk(Publisher publisher0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutSelectorSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Throwable throwable0) {
            if(this.index.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.internal.subscriptions.SubscriptionArbiter
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
                this.task.dispose();
                this.downstream.onError(throwable0);
                this.task.dispose();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutSupport
        public void onTimeout(long v) {
            if(this.index.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
                SubscriptionHelper.cancel(this.upstream);
                Publisher publisher0 = this.fallback;
                this.fallback = null;
                long v1 = this.consumed;
                if(v1 != 0L) {
                    this.produced(v1);
                }
                publisher0.subscribe(new FallbackSubscriber(this.downstream, this));
            }
        }
    }

    interface TimeoutSelectorSupport extends TimeoutSupport {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long arg1, Throwable arg2);
    }

    static final class TimeoutSubscriber extends AtomicLong implements FlowableSubscriber, TimeoutSelectorSupport, Subscription {
        final Subscriber downstream;
        final Function itemTimeoutIndicator;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final SequentialDisposable task;
        final AtomicReference upstream;

        TimeoutSubscriber(Subscriber subscriber0, Function function0) {
        }

        void Kkkkkkkkkkkkkkkkkkkkkkk(Publisher publisher0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutSelectorSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.task.dispose();
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
                this.task.dispose();
                this.downstream.onComplete();
            }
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

        @Override  // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutSupport
        public void onTimeout(long v) {
            if(this.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
                SubscriptionHelper.cancel(this.upstream);
                TimeoutException timeoutException0 = new TimeoutException();
                this.downstream.onError(timeoutException0);
            }
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Function itemTimeoutIndicator;
    final Publisher nkp;
    final Publisher other;

    public FlowableTimeout(Flowable flowable0, Publisher publisher0, Function function0, Publisher publisher1) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

