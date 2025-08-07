package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableDebounce extends AbstractFlowableWithUpstream {
    static final class DebounceSubscriber extends AtomicLong implements FlowableSubscriber, Subscription {
        static final class DebounceInnerSubscriber extends DisposableSubscriber {
            boolean done;
            final long index;
            final DebounceSubscriber njx;
            final AtomicBoolean once;
            final Object value;

            DebounceInnerSubscriber(DebounceSubscriber flowableDebounce$DebounceSubscriber0, long v, Object object0) {
                this.once = new AtomicBoolean();
                this.njx = flowableDebounce$DebounceSubscriber0;
                this.index = v;
                this.value = object0;
            }

            void emit() {
                if(this.once.compareAndSet(false, true)) {
                    this.njx.emit(this.index, this.value);
                }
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
        }

        final Function debounceSelector;
        final AtomicReference debouncer;
        boolean done;
        final Subscriber downstream;
        volatile long index;
        private static final long serialVersionUID;
        Subscription upstream;

        DebounceSubscriber(Subscriber subscriber0, Function function0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            DisposableHelper.dispose(this.debouncer);
        }

        void emit(long v, Object object0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            DisposableHelper.dispose(this.debouncer);
            this.downstream.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            Publisher publisher0;
            if(this.done) {
                return;
            }
            long v = this.index + 1L;
            this.index = v;
            Disposable disposable0 = (Disposable)this.debouncer.get();
            if(disposable0 != null) {
                disposable0.dispose();
            }
            try {
                publisher0 = (Publisher)ObjectHelper.requireNonNull(this.debounceSelector.apply(object0), "The publisher supplied is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.cancel();
                this.downstream.onError(throwable0);
                return;
            }
            DebounceInnerSubscriber flowableDebounce$DebounceSubscriber$DebounceInnerSubscriber0 = new DebounceInnerSubscriber(this, v, object0);
            if(this.debouncer.compareAndSet(disposable0, flowableDebounce$DebounceSubscriber$DebounceInnerSubscriber0)) {
                publisher0.subscribe(flowableDebounce$DebounceSubscriber$DebounceInnerSubscriber0);
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Function debounceSelector;

    public FlowableDebounce(Flowable flowable0, Function function0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DebounceSubscriber(new SerializedSubscriber(subscriber0), this.debounceSelector));
    }
}

