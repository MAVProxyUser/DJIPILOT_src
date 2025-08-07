package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableZip extends Observable {
    static final class ZipCoordinator extends AtomicInteger implements Disposable {
        volatile boolean cancelled;
        final boolean delayError;
        final Observer downstream;
        final ZipObserver[] observers;
        final Object[] row;
        private static final long serialVersionUID;
        final Function zipper;

        ZipCoordinator(Observer observer0, Function function0, int v, boolean z) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource[] arr_observableSource, int v) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Observer observer0, boolean z2, ZipObserver observableZip$ZipObserver0) {
        }

        void cancel() {
        }

        void clear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        public void drain() {
        }

        void ejh() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class ZipObserver implements Observer {
        volatile boolean done;
        Throwable error;
        final ZipCoordinator nmM;
        final SpscLinkedArrayQueue queue;
        final AtomicReference upstream;

        ZipObserver(ZipCoordinator observableZip$ZipCoordinator0, int v) {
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
            DisposableHelper.setOnce(this.upstream, disposable0);
        }
    }

    final int bufferSize;
    final boolean delayError;
    final ObservableSource[] nlx;
    final Iterable sourcesIterable;
    final Function zipper;

    public ObservableZip(ObservableSource[] arr_observableSource, Iterable iterable0, Function function0, int v, boolean z) {
        this.nlx = arr_observableSource;
        this.sourcesIterable = iterable0;
        this.zipper = function0;
        this.bufferSize = v;
        this.delayError = z;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

