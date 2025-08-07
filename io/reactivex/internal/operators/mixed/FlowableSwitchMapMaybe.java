package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableSwitchMapMaybe extends Flowable {
    static final class SwitchMapMaybeSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        static final class SwitchMapMaybeObserver extends AtomicReference implements MaybeObserver {
            volatile Object item;
            final SwitchMapMaybeSubscriber parent;
            private static final long serialVersionUID;

            SwitchMapMaybeObserver(SwitchMapMaybeSubscriber flowableSwitchMapMaybe$SwitchMapMaybeSubscriber0) {
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, throwable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.MaybeObserver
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
        static final SwitchMapMaybeObserver nlo;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Subscription upstream;

        static {
        }

        SwitchMapMaybeSubscriber(Subscriber subscriber0, Function function0, boolean z) {
            this.downstream = subscriber0;
            this.mapper = function0;
            this.delayErrors = z;
            this.errors = new AtomicThrowable();
            this.requested = new AtomicLong();
            this.inner = new AtomicReference();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapMaybeObserver flowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver0, Throwable throwable0) {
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
            if(this.errors.addThrowable(throwable0)) {
                if(!this.delayErrors) {
                    this.disposeInner();
                }
                this.done = true;
                this.drain();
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

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            BackpressureHelper.add(this.requested, v);
            this.drain();
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final Flowable nja;

    public FlowableSwitchMapMaybe(Flowable flowable0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

