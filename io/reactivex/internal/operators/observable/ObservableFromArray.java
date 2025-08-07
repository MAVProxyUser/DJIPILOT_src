package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.observers.BasicQueueDisposable;

public final class ObservableFromArray extends Observable {
    static final class FromArrayDisposable extends BasicQueueDisposable {
        final Object[] array;
        volatile boolean disposed;
        final Observer downstream;
        boolean fusionMode;
        int index;

        FromArrayDisposable(Observer observer0, Object[] arr_object) {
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
            return this.index == this.array.length;
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        void run() {
        }
    }

    final Object[] array;

    public ObservableFromArray(Object[] arr_object) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

