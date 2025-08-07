package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

public final class ObservableRangeLong extends Observable {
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
            return this.get() != 0;
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        public Long poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        void run() {
            if(this.fused) {
                return;
            }
            Observer observer0 = this.downstream;
            long v = this.end;
            for(long v1 = this.index; v1 != v && this.get() == 0; ++v1) {
                observer0.onNext(Long.valueOf(v1));
            }
            if(this.get() == 0) {
                this.lazySet(1);
                observer0.onComplete();
            }
        }
    }

    private final long count;
    private final long start;

    public ObservableRangeLong(long v, long v1) {
        this.start = v;
        this.count = v1;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

