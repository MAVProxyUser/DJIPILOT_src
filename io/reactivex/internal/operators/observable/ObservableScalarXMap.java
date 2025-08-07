package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.QueueDisposable;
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

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object object0, Object object1) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            if(this.get() == 1) {
                this.lazySet(3);
                return this.value;
            }
            return null;
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            if((v & 1) != 0) {
                this.lazySet(1);
                return 1;
            }
            return 0;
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

        @Override  // io.reactivex.Observable
        public void subscribeActual(Observer observer0) {
        }
    }

    public static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function function0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0, Observer observer0, Function function0) {
    }
}

