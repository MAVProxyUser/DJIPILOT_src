package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableZip extends Observable {
    static final class ZipCoordinator extends AtomicInteger implements Disposable {
        final Observer actual;
        volatile boolean cancelled;
        final boolean delayError;
        final ZipObserver[] observers;
        final Object[] row;
        private static final long serialVersionUID;
        final Function zipper;

        ZipCoordinator(Observer observer0, Function function0, int v, boolean z) {
        }

        boolean checkTerminated(boolean z, boolean z1, Observer observer0, boolean z2, ZipObserver observableZip$ZipObserver0) {
        }

        void clear() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        public void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        public void subscribe(ObservableSource[] arr_observableSource, int v) {
            ZipObserver[] arr_observableZip$ZipObserver = this.observers;
            for(int v2 = 0; v2 < arr_observableZip$ZipObserver.length; ++v2) {
                arr_observableZip$ZipObserver[v2] = new ZipObserver(this, v);
            }
            this.lazySet(0);
            this.actual.onSubscribe(this);
            for(int v1 = 0; v1 < arr_observableZip$ZipObserver.length; ++v1) {
                if(this.cancelled) {
                    return;
                }
                arr_observableSource[v1].subscribe(arr_observableZip$ZipObserver[v1]);
            }
        }
    }

    static final class ZipObserver implements Observer {
        volatile boolean done;
        Throwable error;
        final ZipCoordinator parent;
        final SpscLinkedArrayQueue queue;
        final AtomicReference s;

        ZipObserver(ZipCoordinator observableZip$ZipCoordinator0, int v) {
        }

        public void dispose() {
            DisposableHelper.dispose(this.s);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final ObservableSource[] sources;
    final Iterable sourcesIterable;
    final Function zipper;

    public ObservableZip(ObservableSource[] arr_observableSource, Iterable iterable0, Function function0, int v, boolean z) {
        this.sources = arr_observableSource;
        this.sourcesIterable = iterable0;
        this.zipper = function0;
        this.bufferSize = v;
        this.delayError = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

