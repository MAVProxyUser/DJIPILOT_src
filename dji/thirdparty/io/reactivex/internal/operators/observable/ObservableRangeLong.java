package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.internal.observers.BasicIntQueueDisposable;

public final class ObservableRangeLong extends Observable {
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
            this.set(1);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        public Long poll() throws Exception {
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

    private final long count;
    private final long start;

    public ObservableRangeLong(long v, long v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

