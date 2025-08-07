package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.disposables.ObserverFullArbiter;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import dji.thirdparty.io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTimeout extends AbstractObservableWithUpstream {
    interface OnTimeout {
        void innerError(Throwable arg1);

        void timeout(long arg1);
    }

    static final class TimeoutInnerObserver extends DisposableObserver {
        boolean done;
        final long index;
        final OnTimeout parent;

        TimeoutInnerObserver(OnTimeout observableTimeout$OnTimeout0, long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.parent.timeout(this.index);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }
    }

    static final class TimeoutObserver extends AtomicReference implements Observer, Disposable, OnTimeout {
        final Observer actual;
        final ObservableSource firstTimeoutIndicator;
        volatile long index;
        final Function itemTimeoutIndicator;
        Disposable s;
        private static final long serialVersionUID;

        TimeoutObserver(Observer observer0, ObservableSource observableSource0, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeout$OnTimeout
        public void innerError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            ObservableSource observableSource0;
            long v = this.index + 1L;
            this.index = v;
            this.actual.onNext(object0);
            Disposable disposable0 = (Disposable)this.get();
            if(disposable0 != null) {
                disposable0.dispose();
            }
            try {
                observableSource0 = (ObservableSource)ObjectHelper.requireNonNull(this.itemTimeoutIndicator.apply(object0), "The ObservableSource returned is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.dispose();
                this.actual.onError(throwable0);
                return;
            }
            TimeoutInnerObserver observableTimeout$TimeoutInnerObserver0 = new TimeoutInnerObserver(this, v);
            if(this.compareAndSet(disposable0, observableTimeout$TimeoutInnerObserver0)) {
                observableSource0.subscribe(observableTimeout$TimeoutInnerObserver0);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeout$OnTimeout
        public void timeout(long v) {
            if(v == this.index) {
                this.dispose();
                TimeoutException timeoutException0 = new TimeoutException();
                this.actual.onError(timeoutException0);
            }
        }
    }

    static final class TimeoutOtherObserver extends AtomicReference implements Observer, Disposable, OnTimeout {
        final Observer actual;
        final ObserverFullArbiter arbiter;
        boolean done;
        final ObservableSource firstTimeoutIndicator;
        volatile long index;
        final Function itemTimeoutIndicator;
        final ObservableSource other;
        Disposable s;
        private static final long serialVersionUID;

        TimeoutOtherObserver(Observer observer0, ObservableSource observableSource0, Function function0, ObservableSource observableSource1) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            if(DisposableHelper.dispose(this)) {
                this.s.dispose();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeout$OnTimeout
        public void innerError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.dispose();
            this.arbiter.onComplete(this.s);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.s, disposable0)) {
                this.s = disposable0;
                this.arbiter.setDisposable(disposable0);
                Observer observer0 = this.actual;
                ObservableSource observableSource0 = this.firstTimeoutIndicator;
                if(observableSource0 == null) {
                    observer0.onSubscribe(this.arbiter);
                }
                else {
                    TimeoutInnerObserver observableTimeout$TimeoutInnerObserver0 = new TimeoutInnerObserver(this, 0L);
                    if(this.compareAndSet(null, observableTimeout$TimeoutInnerObserver0)) {
                        observer0.onSubscribe(this.arbiter);
                        observableSource0.subscribe(observableTimeout$TimeoutInnerObserver0);
                        return;
                    }
                }
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeout$OnTimeout
        public void timeout(long v) {
        }
    }

    final ObservableSource firstTimeoutIndicator;
    final Function itemTimeoutIndicator;
    final ObservableSource other;

    public ObservableTimeout(ObservableSource observableSource0, ObservableSource observableSource1, Function function0, ObservableSource observableSource2) {
        super(observableSource0);
        this.firstTimeoutIndicator = observableSource1;
        this.itemTimeoutIndicator = function0;
        this.other = observableSource2;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        if(this.other == null) {
            this.source.subscribe(new TimeoutObserver(new SerializedObserver(observer0), this.firstTimeoutIndicator, this.itemTimeoutIndicator));
            return;
        }
        this.source.subscribe(new TimeoutOtherObserver(observer0, this.firstTimeoutIndicator, this.itemTimeoutIndicator, this.other));
    }
}

