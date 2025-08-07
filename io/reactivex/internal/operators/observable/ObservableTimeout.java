package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTimeout extends AbstractObservableWithUpstream {
    static final class TimeoutConsumer extends AtomicReference implements Observer, Disposable {
        final long idx;
        final TimeoutSelectorSupport parent;
        private static final long serialVersionUID;

        TimeoutConsumer(long v, TimeoutSelectorSupport observableTimeout$TimeoutSelectorSupport0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.get() != DisposableHelper.DISPOSED) {
                this.lazySet(DisposableHelper.DISPOSED);
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.idx, throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class TimeoutFallbackObserver extends AtomicReference implements Observer, Disposable, TimeoutSelectorSupport {
        final Observer downstream;
        ObservableSource fallback;
        final AtomicLong index;
        final Function itemTimeoutIndicator;
        private static final long serialVersionUID;
        final SequentialDisposable task;
        final AtomicReference upstream;

        TimeoutFallbackObserver(Observer observer0, Function function0, ObservableSource observableSource0) {
            this.downstream = observer0;
            this.itemTimeoutIndicator = function0;
            this.task = new SequentialDisposable();
            this.fallback = observableSource0;
            this.index = new AtomicLong();
            this.upstream = new AtomicReference();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableTimeout$TimeoutSelectorSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
                this.task.dispose();
                this.downstream.onError(throwable0);
                this.task.dispose();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutSupport
        public void onTimeout(long v) {
        }
    }

    static final class TimeoutObserver extends AtomicLong implements Observer, Disposable, TimeoutSelectorSupport {
        final Observer downstream;
        final Function itemTimeoutIndicator;
        private static final long serialVersionUID;
        final SequentialDisposable task;
        final AtomicReference upstream;

        TimeoutObserver(Observer observer0, Function function0) {
            this.downstream = observer0;
            this.itemTimeoutIndicator = function0;
            this.task = new SequentialDisposable();
            this.upstream = new AtomicReference();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
            if(observableSource0 != null) {
                TimeoutConsumer observableTimeout$TimeoutConsumer0 = new TimeoutConsumer(0L, this);
                if(this.task.replace(observableTimeout$TimeoutConsumer0)) {
                    observableSource0.subscribe(observableTimeout$TimeoutConsumer0);
                }
            }
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableTimeout$TimeoutSelectorSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Throwable throwable0) {
            if(this.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.task.dispose();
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
            ObservableSource observableSource0;
            long v = this.get();
            if(v != 0x7FFFFFFFFFFFFFFFL && (this.compareAndSet(v, 1L + v))) {
                Disposable disposable0 = (Disposable)this.task.get();
                if(disposable0 != null) {
                    disposable0.dispose();
                }
                this.downstream.onNext(object0);
                try {
                    observableSource0 = (ObservableSource)ObjectHelper.requireNonNull(this.itemTimeoutIndicator.apply(object0), "The itemTimeoutIndicator returned a null ObservableSource.");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    ((Disposable)this.upstream.get()).dispose();
                    this.getAndSet(0x7FFFFFFFFFFFFFFFL);
                    this.downstream.onError(throwable0);
                    return;
                }
                TimeoutConsumer observableTimeout$TimeoutConsumer0 = new TimeoutConsumer(1L + v, this);
                if(this.task.replace(observableTimeout$TimeoutConsumer0)) {
                    observableSource0.subscribe(observableTimeout$TimeoutConsumer0);
                }
                return;
            }
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutSupport
        public void onTimeout(long v) {
        }
    }

    interface TimeoutSelectorSupport extends TimeoutSupport {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long arg1, Throwable arg2);
    }

    final Function itemTimeoutIndicator;
    final ObservableSource nmw;
    final ObservableSource other;

    public ObservableTimeout(Observable observable0, ObservableSource observableSource0, Function function0, ObservableSource observableSource1) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

