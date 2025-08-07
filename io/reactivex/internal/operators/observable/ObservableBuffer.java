package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableBuffer extends AbstractObservableWithUpstream {
    static final class BufferExactObserver implements Observer, Disposable {
        Collection buffer;
        final Callable bufferSupplier;
        final int count;
        final Observer downstream;
        int size;
        Disposable upstream;

        BufferExactObserver(Observer observer0, int v, Callable callable0) {
        }

        boolean createBuffer() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            Collection collection0 = this.buffer;
            if(collection0 != null) {
                this.buffer = null;
                if(!collection0.isEmpty()) {
                    this.downstream.onNext(collection0);
                }
                this.downstream.onComplete();
            }
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class BufferSkipObserver extends AtomicBoolean implements Observer, Disposable {
        final Callable bufferSupplier;
        final ArrayDeque buffers;
        final int count;
        final Observer downstream;
        long index;
        private static final long serialVersionUID;
        final int skip;
        Disposable upstream;

        BufferSkipObserver(Observer observer0, int v, int v1, Callable callable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            while(!this.buffers.isEmpty()) {
                Object object0 = this.buffers.poll();
                this.downstream.onNext(object0);
            }
            this.downstream.onComplete();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.buffers.clear();
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            Collection collection0;
            long v = this.index;
            this.index = 1L + v;
            if(v % ((long)this.skip) == 0L) {
                try {
                    collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                }
                catch(Throwable throwable0) {
                    this.buffers.clear();
                    this.upstream.dispose();
                    this.downstream.onError(throwable0);
                    return;
                }
                this.buffers.offer(collection0);
            }
            Iterator iterator0 = this.buffers.iterator();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                Collection collection1 = (Collection)object1;
                collection1.add(object0);
                if(this.count > collection1.size()) {
                    continue;
                }
                iterator0.remove();
                this.downstream.onNext(collection1);
            }
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }
    }

    final Callable bufferSupplier;
    final int count;
    final int skip;

    public ObservableBuffer(ObservableSource observableSource0, int v, int v1, Callable callable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

