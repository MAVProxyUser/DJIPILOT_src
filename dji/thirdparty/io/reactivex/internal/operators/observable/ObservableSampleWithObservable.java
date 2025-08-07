package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSampleWithObservable extends AbstractObservableWithUpstream {
    static final class SampleMainObserver extends AtomicReference implements Observer, Disposable {
        final Observer actual;
        final AtomicReference other;
        Disposable s;
        final ObservableSource sampler;
        private static final long serialVersionUID;

        SampleMainObserver(Observer observer0, ObservableSource observableSource0) {
        }

        public void complete() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.other);
            this.s.dispose();
        }

        public void emit() {
        }

        public void error(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.other.get() == DisposableHelper.DISPOSED;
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

        boolean setOther(Disposable disposable0) {
        }
    }

    static final class SamplerObserver implements Observer {
        final SampleMainObserver parent;

        SamplerObserver(SampleMainObserver observableSampleWithObservable$SampleMainObserver0) {
            this.parent = observableSampleWithObservable$SampleMainObserver0;
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.parent.error(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final ObservableSource other;

    public ObservableSampleWithObservable(ObservableSource observableSource0, ObservableSource observableSource1) {
        super(observableSource0);
        this.other = observableSource1;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

