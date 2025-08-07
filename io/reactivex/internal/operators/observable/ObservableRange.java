package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

public final class ObservableRange extends Observable {
    static final class RangeDisposable extends BasicIntQueueDisposable {
        final Observer downstream;
        final long end;
        boolean fused;
        long index;
        private static final long serialVersionUID;

        RangeDisposable(Observer observer0, long v, long v1) {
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
            return this.index == this.end;
        }

        public Integer poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            return this.poll();
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        void run() {
        }
    }

    private final long end;
    private final int start;

    public ObservableRange(int v, int v1) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        RangeDisposable observableRange$RangeDisposable0 = new RangeDisposable(observer0, ((long)this.start), this.end);
        observer0.onSubscribe(observableRange$RangeDisposable0);
        observableRange$RangeDisposable0.run();
    }
}

