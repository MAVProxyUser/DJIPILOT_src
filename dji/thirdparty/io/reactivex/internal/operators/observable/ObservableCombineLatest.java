package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCombineLatest extends Observable {
    static final class CombinerObserver implements Observer {
        final int index;
        final LatestCoordinator parent;
        final AtomicReference s;

        CombinerObserver(LatestCoordinator observableCombineLatest$LatestCoordinator0, int v) {
            this.s = new AtomicReference();
            this.parent = observableCombineLatest$LatestCoordinator0;
            this.index = v;
        }

        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            this.parent.combine(object0, this.index);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class LatestCoordinator extends AtomicInteger implements Disposable {
        int active;
        final Observer actual;
        volatile boolean cancelled;
        final Function combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final AtomicThrowable errors;
        final Object[] latest;
        final CombinerObserver[] observers;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;

        LatestCoordinator(Observer observer0, Function function0, int v, int v1, boolean z) {
            this.errors = new AtomicThrowable();
            this.actual = observer0;
            this.combiner = function0;
            this.delayError = z;
            this.latest = new Object[v];
            this.observers = new CombinerObserver[v];
            this.queue = new SpscLinkedArrayQueue(v1);
        }

        void cancel(SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        boolean checkTerminated(boolean z, boolean z1, Observer observer0, SpscLinkedArrayQueue spscLinkedArrayQueue0, boolean z2) {
        }

        void clear(SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        void combine(Object object0, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void onError(Throwable throwable0) {
        }

        public void subscribe(ObservableSource[] arr_observableSource) {
            CombinerObserver[] arr_observableCombineLatest$CombinerObserver = this.observers;
            for(int v1 = 0; v1 < arr_observableCombineLatest$CombinerObserver.length; ++v1) {
                arr_observableCombineLatest$CombinerObserver[v1] = new CombinerObserver(this, v1);
            }
            this.lazySet(0);
            this.actual.onSubscribe(this);
            for(int v = 0; v < arr_observableCombineLatest$CombinerObserver.length; ++v) {
                if(this.cancelled) {
                    return;
                }
                arr_observableSource[v].subscribe(arr_observableCombineLatest$CombinerObserver[v]);
            }
        }
    }

    final int bufferSize;
    final Function combiner;
    final boolean delayError;
    final ObservableSource[] sources;
    final Iterable sourcesIterable;

    public ObservableCombineLatest(ObservableSource[] arr_observableSource, Iterable iterable0, Function function0, int v, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

