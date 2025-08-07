package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.subjects.Subject;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableRetryWhen extends AbstractObservableWithUpstream {
    static final class RepeatWhenObserver extends AtomicInteger implements Observer, Disposable {
        final class InnerRepeatObserver extends AtomicReference implements Observer {
            private static final long serialVersionUID;

            InnerRepeatObserver(RepeatWhenObserver observableRetryWhen$RepeatWhenObserver0) {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
                RepeatWhenObserver.this.innerComplete();
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }
        }

        volatile boolean active;
        final Observer downstream;
        final AtomicThrowable error;
        final InnerRepeatObserver inner;
        private static final long serialVersionUID;
        final Subject signaller;
        final ObservableSource source;
        final AtomicReference upstream;
        final AtomicInteger wip;

        RepeatWhenObserver(Observer observer0, Subject subject0, ObservableSource observableSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void ejf() {
        }

        void innerComplete() {
        }

        void innerError(Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            DisposableHelper.replace(this.upstream, null);
            this.active = false;
            this.signaller.onNext(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            HalfSerializer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.downstream, object0, this, this.error);
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        void subscribeNext() {
        }
    }

    final Function nkc;

    public ObservableRetryWhen(ObservableSource observableSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

