package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableFlatMapCompletableCompletable extends Completable implements FuseToFlowable {
    static final class FlatMapCompletableMainSubscriber extends AtomicInteger implements Disposable, Subscriber {
        final class InnerObserver extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        final CompletableObserver actual;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final Function mapper;
        final int maxConcurrency;
        Subscription s;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        FlatMapCompletableMainSubscriber(CompletableObserver completableObserver0, Function function0, boolean z, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.s.cancel();
            this.set.dispose();
        }

        void innerComplete(InnerObserver flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0) {
        }

        void innerError(InnerObserver flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0, Throwable throwable0) {
            this.set.delete(flowableFlatMapCompletableCompletable$FlatMapCompletableMainSubscriber$InnerObserver0);
            this.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final int maxConcurrency;
    final Publisher source;

    public FlowableFlatMapCompletableCompletable(Publisher publisher0, Function function0, boolean z, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable fuseToFlowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

