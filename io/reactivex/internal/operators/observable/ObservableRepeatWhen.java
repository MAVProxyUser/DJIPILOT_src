package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.subjects.Subject;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableRepeatWhen extends AbstractObservableWithUpstream {
    static final class RepeatWhenObserver extends AtomicInteger implements Observer, Disposable {
        final class InnerRepeatObserver extends AtomicReference implements Observer {
            private static final long serialVersionUID;

            @Override  // io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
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
            this.downstream = observer0;
            this.signaller = subject0;
            this.source = observableSource0;
            this.wip = new AtomicInteger();
            this.error = new AtomicThrowable();
            this.inner = new InnerRepeatObserver(this);
            this.upstream = new AtomicReference();
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void ejf() {
            this.subscribeNext();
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
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this.upstream, disposable0);
        }

        void subscribeNext() {
            if(this.wip.getAndIncrement() == 0) {
                do {
                label_1:
                    if(this.isDisposed()) {
                        return;
                    }
                    if(!this.active) {
                        this.active = true;
                        this.source.subscribe(this);
                    }
                    if(this.wip.decrementAndGet() != 0) {
                        goto label_1;
                    }
                    return;
                }
                while(true);
            }
        }
    }

    final Function nkc;

    public ObservableRepeatWhen(ObservableSource observableSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

