package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public final class FlowableSwitchMapCompletable extends Completable {
    static final class SwitchMapCompletableObserver implements FlowableSubscriber, Disposable {
        static final class SwitchMapInnerObserver extends AtomicReference implements CompletableObserver {
            final SwitchMapCompletableObserver parent;
            private static final long serialVersionUID;

            SwitchMapInnerObserver(SwitchMapCompletableObserver flowableSwitchMapCompletable$SwitchMapCompletableObserver0) {
            }

            void dispose() {
                DisposableHelper.dispose(this);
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

        final boolean delayErrors;
        volatile boolean done;
        final CompletableObserver downstream;
        final AtomicThrowable errors;
        final AtomicReference inner;
        final Function mapper;
        static final SwitchMapInnerObserver nln;
        Subscription upstream;

        static {
            SwitchMapCompletableObserver.nln = new SwitchMapInnerObserver(null);
        }

        SwitchMapCompletableObserver(CompletableObserver completableObserver0, Function function0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapInnerObserver flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchMapInnerObserver flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeInner() {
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

    final boolean delayErrors;
    final Function mapper;
    final Flowable nja;

    public FlowableSwitchMapCompletable(Flowable flowable0, Function function0, boolean z) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

