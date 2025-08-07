package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableScalarXMap {
    public static final class ScalarDisposable extends AtomicInteger implements QueueDisposable, Runnable {
        static final int FUSED;
        static final int ON_COMPLETE;
        static final int ON_NEXT;
        static final int START;
        final Observer observer;
        private static final long serialVersionUID;
        final Object value;

        public ScalarDisposable(Observer observer0, Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.lazySet(3);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.set(3);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0, Object object1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            if(this.get() == 1) {
                this.lazySet(3);
                return this.value;
            }
            return null;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override
        public void run() {
        }
    }

    static final class ScalarXMapObservable extends Observable {
        final Function mapper;
        final Object value;

        ScalarXMapObservable(Object object0, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observable
        public void subscribeActual(Observer observer0) {
        }
    }

    public static Observable scalarXMap(Object object0, Function function0) {
    }

    public static boolean tryScalarXMapSubscribe(ObservableSource observableSource0, Observer observer0, Function function0) {
    }
}

