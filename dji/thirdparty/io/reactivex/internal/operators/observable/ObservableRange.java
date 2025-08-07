package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.internal.observers.BasicIntQueueDisposable;

public final class ObservableRange extends Observable {
    static final class RangeDisposable extends BasicIntQueueDisposable {
        final Observer actual;
        final long end;
        boolean fused;
        long index;
        private static final long serialVersionUID;

        RangeDisposable(Observer observer0, long v, long v1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        public Integer poll() throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            if((v & 1) != 0) {
                this.fused = true;
                return 1;
            }
            return 0;
        }

        void run() {
        }
    }

    private final long end;
    private final int start;

    public ObservableRange(int v, int v1) {
        this.start = v;
        this.end = ((long)v) + ((long)v1);
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        RangeDisposable observableRange$RangeDisposable0 = new RangeDisposable(observer0, ((long)this.start), this.end);
        observer0.onSubscribe(observableRange$RangeDisposable0);
        observableRange$RangeDisposable0.run();
    }
}

