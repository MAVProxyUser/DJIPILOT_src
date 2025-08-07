package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableDebounce extends AbstractFlowableWithUpstream {
    static final class DebounceSubscriber extends AtomicLong implements Subscriber, Subscription {
        static final class DebounceInnerSubscriber extends DisposableSubscriber {
            boolean done;
            final long index;
            final AtomicBoolean once;
            final DebounceSubscriber parent;
            final Object value;

            DebounceInnerSubscriber(DebounceSubscriber flowableDebounce$DebounceSubscriber0, long v, Object object0) {
                this.once = new AtomicBoolean();
                this.parent = flowableDebounce$DebounceSubscriber0;
                this.index = v;
                this.value = object0;
            }

            void emit() {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onComplete() {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Subscriber
            public void onNext(Object object0) {
            }
        }

        final Subscriber actual;
        final Function debounceSelector;
        final AtomicReference debouncer;
        boolean done;
        volatile long index;
        Subscription s;
        private static final long serialVersionUID;

        DebounceSubscriber(Subscriber subscriber0, Function function0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void emit(long v, Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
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
                this.actual.onError(throwable0);
                return;
            }
            DebounceInnerSubscriber flowableDebounce$DebounceSubscriber$DebounceInnerSubscriber0 = new DebounceInnerSubscriber(this, v, object0);
            if(this.debouncer.compareAndSet(disposable0, flowableDebounce$DebounceSubscriber$DebounceInnerSubscriber0)) {
                publisher0.subscribe(flowableDebounce$DebounceSubscriber$DebounceInnerSubscriber0);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Function debounceSelector;

    public FlowableDebounce(Publisher publisher0, Function function0) {
        super(publisher0);
        this.debounceSelector = function0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

