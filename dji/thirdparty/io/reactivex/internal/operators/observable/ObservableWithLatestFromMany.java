package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ObservableWithLatestFromMany extends AbstractObservableWithUpstream {
    static final class WithLatestFromObserver extends AtomicInteger implements Observer, Disposable {
        final Observer actual;
        final Function combiner;
        final AtomicReference d;
        volatile boolean done;
        final AtomicThrowable error;
        final WithLatestInnerObserver[] observers;
        private static final long serialVersionUID;
        final AtomicReferenceArray values;

        WithLatestFromObserver(Observer observer0, Function function0, int v) {
        }

        void cancelAllBut(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void innerComplete(int v, boolean z) {
        }

        void innerError(int v, Throwable throwable0) {
        }

        void innerNext(int v, Object object0) {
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
        }

        void subscribe(ObservableSource[] arr_observableSource, int v) {
        }
    }

    static final class WithLatestInnerObserver extends AtomicReference implements Observer {
        boolean hasValue;
        final int index;
        final WithLatestFromObserver parent;
        private static final long serialVersionUID;

        WithLatestInnerObserver(WithLatestFromObserver observableWithLatestFromMany$WithLatestFromObserver0, int v) {
        }

        public void dispose() {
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
        }
    }

    final Function combiner;
    final ObservableSource[] otherArray;
    final Iterable otherIterable;

    public ObservableWithLatestFromMany(ObservableSource observableSource0, Iterable iterable0, Function function0) {
    }

    public ObservableWithLatestFromMany(ObservableSource observableSource0, ObservableSource[] arr_observableSource, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {

        class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWithLatestFromMany.1 implements Function {
            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWithLatestFromMany.1(ObservableWithLatestFromMany observableWithLatestFromMany0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }
}

