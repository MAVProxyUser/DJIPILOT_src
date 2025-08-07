package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSampleWithObservable extends AbstractObservableWithUpstream {
    static final class SampleMainEmitLast extends SampleMainObserver {
        volatile boolean done;
        private static final long serialVersionUID;
        final AtomicInteger wip;

        SampleMainEmitLast(Observer observer0, ObservableSource observableSource0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
        void ejd() {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
        void eje() {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
        void run() {
            if(this.wip.getAndIncrement() == 0) {
                do {
                label_1:
                    boolean z = this.done;
                    this.emit();
                    if(z) {
                        this.downstream.onComplete();
                        return;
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

    static final class SampleMainNoLast extends SampleMainObserver {
        private static final long serialVersionUID;

        SampleMainNoLast(Observer observer0, ObservableSource observableSource0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
        void ejd() {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
        void eje() {
            this.downstream.onComplete();
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableSampleWithObservable$SampleMainObserver
        void run() {
        }
    }

    static abstract class SampleMainObserver extends AtomicReference implements Observer, Disposable {
        final Observer downstream;
        final AtomicReference other;
        final ObservableSource sampler;
        private static final long serialVersionUID;
        Disposable upstream;

        SampleMainObserver(Observer observer0, ObservableSource observableSource0) {
        }

        boolean Wwwwwwwwwwwwwwwww(Disposable disposable0) {
            return DisposableHelper.setOnce(this.other, disposable0);
        }

        public void complete() {
            this.upstream.dispose();
            this.eje();
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        abstract void ejd();

        abstract void eje();

        void emit() {
            Object object0 = this.getAndSet(null);
            if(object0 != null) {
                this.downstream.onNext(object0);
            }
        }

        public void error(Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            this.ejd();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
                if(this.other.get() == null) {
                    SamplerObserver observableSampleWithObservable$SamplerObserver0 = new SamplerObserver(this);
                    this.sampler.subscribe(observableSampleWithObservable$SamplerObserver0);
                }
            }
        }

        abstract void run();
    }

    static final class SamplerObserver implements Observer {
        final SampleMainObserver nmm;

        SamplerObserver(SampleMainObserver observableSampleWithObservable$SampleMainObserver0) {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.nmm.error(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            this.nmm.Wwwwwwwwwwwwwwwww(disposable0);
        }
    }

    final boolean emitLast;
    final ObservableSource other;

    public ObservableSampleWithObservable(ObservableSource observableSource0, ObservableSource observableSource1, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

