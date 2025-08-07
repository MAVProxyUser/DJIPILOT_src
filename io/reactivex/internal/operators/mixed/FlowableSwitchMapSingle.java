package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSwitchMapSingle extends Flowable {
    static final class SwitchMapSingleSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        static final class SwitchMapSingleObserver extends AtomicReference implements SingleObserver {
            volatile Object item;
            final SwitchMapSingleSubscriber parent;
            private static final long serialVersionUID;

            SwitchMapSingleObserver(SwitchMapSingleSubscriber flowableSwitchMapSingle$SwitchMapSingleSubscriber0) {
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Subscriber downstream;
        long emitted;
        final AtomicThrowable errors;
        final AtomicReference inner;
        final Function mapper;
        static final SwitchMapSingleObserver nlp;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Subscription upstream;

        static {
        }

        SwitchMapSingleSubscriber(Subscriber subscriber0, Function function0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0, Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void disposeInner() {
        }

        void drain() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            SingleSource singleSource0;
            SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 = (SwitchMapSingleObserver)this.inner.get();
            if(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0 != null) {
                flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver0.dispose();
            }
            try {
                singleSource0 = (SingleSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null SingleSource");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.upstream.cancel();
                this.inner.getAndSet(SwitchMapSingleSubscriber.nlp);
                this.onError(throwable0);
                return;
            }
            SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver1 = new SwitchMapSingleObserver(this);
            do {
                SwitchMapSingleObserver flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver2 = (SwitchMapSingleObserver)this.inner.get();
                if(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver2 == SwitchMapSingleSubscriber.nlp) {
                    return;
                }
            }
            while(!this.inner.compareAndSet(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver2, flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver1));
            singleSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver1);
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            BackpressureHelper.add(this.requested, v);
            this.drain();
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final Flowable nja;

    public FlowableSwitchMapSingle(Flowable flowable0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

