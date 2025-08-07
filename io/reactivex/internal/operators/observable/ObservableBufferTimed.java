package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler.Worker;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.util.QueueDrainHelper;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableBufferTimed extends AbstractObservableWithUpstream {
    static final class BufferExactBoundedObserver extends QueueDrainObserver implements Disposable, Runnable {
        Collection buffer;
        final Callable bufferSupplier;
        long consumerIndex;
        final int maxSize;
        final Worker nhP;
        long producerIndex;
        final boolean restartTimerOnMaxSize;
        Disposable timer;
        final long timespan;
        final TimeUnit unit;
        Disposable upstream;

        BufferExactBoundedObserver(Observer observer0, Callable callable0, long v, TimeUnit timeUnit0, int v1, boolean z, Worker scheduler$Worker0) {
        }

        @Override  // io.reactivex.internal.observers.QueueDrainObserver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Object object0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Collection collection0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            Collection collection0;
            this.nhP.dispose();
            synchronized(this) {
                collection0 = this.buffer;
                this.buffer = null;
            }
            this.queue.offer(collection0);
            this.done = true;
            if(this.enter()) {
                QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.queue, this.downstream, false, this, this);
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

        @Override
        public void run() {
            Collection collection0;
            try {
                collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.dispose();
                this.downstream.onError(throwable0);
                return;
            }
            synchronized(this) {
                Collection collection1 = this.buffer;
                if(collection1 != null && this.producerIndex == this.consumerIndex) {
                    this.buffer = collection0;
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection1, false, this);
                    return;
                }
                return;
            }
        }
    }

    static final class BufferExactUnboundedObserver extends QueueDrainObserver implements Disposable, Runnable {
        Collection buffer;
        final Callable bufferSupplier;
        final Scheduler scheduler;
        final AtomicReference timer;
        final long timespan;
        final TimeUnit unit;
        Disposable upstream;

        BufferExactUnboundedObserver(Observer observer0, Callable callable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.internal.observers.QueueDrainObserver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Object object0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Collection collection0) {
            this.downstream.onNext(collection0);
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.timer);
            this.upstream.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
            Collection collection0;
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                try {
                    collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.dispose();
                    EmptyDisposable.error(throwable0, this.downstream);
                    return;
                }
                this.buffer = collection0;
                this.downstream.onSubscribe(this);
                if(!this.cancelled) {
                    Disposable disposable1 = this.scheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.timespan, this.timespan, this.unit);
                    if(!this.timer.compareAndSet(null, disposable1)) {
                        disposable1.dispose();
                        return;
                    }
                }
            }
        }

        @Override
        public void run() {
        }
    }

    static final class BufferSkipBoundedObserver extends QueueDrainObserver implements Disposable, Runnable {
        final class RemoveFromBuffer implements Runnable {
            private final Collection nlD;
            final BufferSkipBoundedObserver nlE;

            RemoveFromBuffer(Collection collection0) {
                this.nlD = collection0;
            }

            @Override
            public void run() {
            }
        }

        final class RemoveFromBufferEmit implements Runnable {
            private final Collection buffer;
            final BufferSkipBoundedObserver nlE;

            RemoveFromBufferEmit(BufferSkipBoundedObserver observableBufferTimed$BufferSkipBoundedObserver0, Collection collection0) {
            }

            @Override
            public void run() {
            }
        }

        final Callable bufferSupplier;
        final List buffers;
        final Worker nhP;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        Disposable upstream;

        BufferSkipBoundedObserver(Observer observer0, Callable callable0, long v, long v1, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferSkipBoundedObserver observableBufferTimed$BufferSkipBoundedObserver0, Object object0, boolean z, Disposable disposable0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferSkipBoundedObserver observableBufferTimed$BufferSkipBoundedObserver0, Object object0, boolean z, Disposable disposable0) {
        }

        @Override  // io.reactivex.internal.observers.QueueDrainObserver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Object object0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Collection collection0) {
        }

        void clear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            this.done = true;
            this.clear();
            this.downstream.onError(throwable0);
            this.nhP.dispose();
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        @Override
        public void run() {
        }
    }

    final Callable bufferSupplier;
    final int maxSize;
    final boolean restartTimerOnMaxSize;
    final Scheduler scheduler;
    final long timeskip;
    final long timespan;
    final TimeUnit unit;

    public ObservableBufferTimed(ObservableSource observableSource0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, Callable callable0, int v2, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

