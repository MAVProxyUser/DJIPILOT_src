package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.observers.DisposableObserver;
import dji.thirdparty.io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableDebounce extends AbstractObservableWithUpstream {
    static final class DebounceObserver implements Observer, Disposable {
        static final class DebounceInnerObserver extends DisposableObserver {
            boolean done;
            final long index;
            final AtomicBoolean once;
            final DebounceObserver parent;
            final Object value;

            DebounceInnerObserver(DebounceObserver observableDebounce$DebounceObserver0, long v, Object object0) {
            }

            void emit() {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observer
            public void onNext(Object object0) {
            }
        }

        final Observer actual;
        final Function debounceSelector;
        final AtomicReference debouncer;
        boolean done;
        volatile long index;
        Disposable s;

        DebounceObserver(Observer observer0, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void emit(long v, Object object0) {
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
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.s, disposable0)) {
                this.s = disposable0;
                this.actual.onSubscribe(this);
            }
        }
    }

    final Function debounceSelector;

    public ObservableDebounce(ObservableSource observableSource0, Function function0) {
        super(observableSource0);
        this.debounceSelector = function0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(new DebounceObserver(new SerializedObserver(observer0), this.debounceSelector));
    }
}

