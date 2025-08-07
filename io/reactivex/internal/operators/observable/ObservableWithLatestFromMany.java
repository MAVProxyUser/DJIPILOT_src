package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ObservableWithLatestFromMany extends AbstractObservableWithUpstream {
    final class SingletonArrayFunc implements Function {
        final ObservableWithLatestFromMany nmL;

        SingletonArrayFunc(ObservableWithLatestFromMany observableWithLatestFromMany0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class WithLatestFromObserver extends AtomicInteger implements Observer, Disposable {
        final Function combiner;
        volatile boolean done;
        final Observer downstream;
        final AtomicThrowable error;
        final WithLatestInnerObserver[] observers;
        private static final long serialVersionUID;
        final AtomicReference upstream;
        final AtomicReferenceArray values;

        WithLatestFromObserver(Observer observer0, Function function0, int v) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource[] arr_observableSource, int v) {
        }

        void cancelAllBut(int v) {
            WithLatestInnerObserver[] arr_observableWithLatestFromMany$WithLatestInnerObserver = this.observers;
            for(int v1 = 0; v1 < arr_observableWithLatestFromMany$WithLatestInnerObserver.length; ++v1) {
                if(v1 != v) {
                    arr_observableWithLatestFromMany$WithLatestInnerObserver[v1].dispose();
                }
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            WithLatestInnerObserver[] arr_observableWithLatestFromMany$WithLatestInnerObserver = this.observers;
            for(int v = 0; v < arr_observableWithLatestFromMany$WithLatestInnerObserver.length; ++v) {
                arr_observableWithLatestFromMany$WithLatestInnerObserver[v].dispose();
            }
        }

        void innerComplete(int v, boolean z) {
        }

        void innerError(int v, Throwable throwable0) {
        }

        void innerNext(int v, Object object0) {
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
            Object object2;
            if(this.done) {
                return;
            }
            AtomicReferenceArray atomicReferenceArray0 = this.values;
            int v = atomicReferenceArray0.length();
            Object[] arr_object = new Object[v + 1];
            int v1 = 0;
            arr_object[0] = object0;
            while(v1 < v) {
                Object object1 = atomicReferenceArray0.get(v1);
                if(object1 == null) {
                    return;
                }
                ++v1;
                arr_object[v1] = object1;
            }
            try {
                object2 = ObjectHelper.requireNonNull(this.combiner.apply(arr_object), "combiner returned a null value");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.dispose();
                this.onError(throwable0);
                return;
            }
            HalfSerializer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.downstream, object2, this, this.error);
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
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

    final Function combiner;
    final ObservableSource[] nmK;
    final Iterable otherIterable;

    public ObservableWithLatestFromMany(ObservableSource observableSource0, Iterable iterable0, Function function0) {
    }

    public ObservableWithLatestFromMany(ObservableSource observableSource0, ObservableSource[] arr_observableSource, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

