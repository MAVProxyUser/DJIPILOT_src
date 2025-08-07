package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver;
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
        long producerIndex;
        final boolean restartTimerOnMaxSize;
        Disposable s;
        Disposable timer;
        final long timespan;
        final TimeUnit unit;
        final Worker w;

        BufferExactBoundedObserver(Observer observer0, Callable callable0, long v, TimeUnit timeUnit0, int v1, boolean z, Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver
        public void accept(Observer observer0, Object object0) {
        }

        public void accept(Observer observer0, Collection collection0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
            Collection collection0;
            if(DisposableHelper.validate(this.s, disposable0)) {
                this.s = disposable0;
                try {
                    collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.w.dispose();
                    disposable0.dispose();
                    EmptyDisposable.error(throwable0, this.actual);
                    return;
                }
                this.buffer = collection0;
                this.actual.onSubscribe(this);
                this.timer = this.w.schedulePeriodically(this, this.timespan, this.timespan, this.unit);
                return;
            }
        }

        @Override
        public void run() {
        }
    }

    static final class BufferExactUnboundedObserver extends QueueDrainObserver implements Disposable, Runnable {
        Collection buffer;
        final Callable bufferSupplier;
        Disposable s;
        final Scheduler scheduler;
        final AtomicReference timer;
        final long timespan;
        final TimeUnit unit;

        BufferExactUnboundedObserver(Observer observer0, Callable callable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver
        public void accept(Observer observer0, Object object0) {
        }

        public void accept(Observer observer0, Collection collection0) {
            this.actual.onNext(collection0);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.timer);
            this.s.dispose();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.timer.get() == DisposableHelper.DISPOSED;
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

        @Override
        public void run() {
        }
    }

    static final class BufferSkipBoundedObserver extends QueueDrainObserver implements Disposable, Runnable {
        final Callable bufferSupplier;
        final List buffers;
        Disposable s;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        final Worker w;

        BufferSkipBoundedObserver(Observer observer0, Callable callable0, long v, long v1, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.QueueDrainObserver
        public void accept(Observer observer0, Object object0) {
        }

        public void accept(Observer observer0, Collection collection0) {
        }

        static void access$000(BufferSkipBoundedObserver observableBufferTimed$BufferSkipBoundedObserver0, Object object0, boolean z, Disposable disposable0) {
        }

        static void access$100(BufferSkipBoundedObserver observableBufferTimed$BufferSkipBoundedObserver0, Object object0, boolean z, Disposable disposable0) {
            observableBufferTimed$BufferSkipBoundedObserver0.fastPathOrderedEmit(object0, z, disposable0);
        }

        void clear() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableBufferTimed.BufferSkipBoundedObserver.1 implements Runnable {
                final Collection val$b;

                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableBufferTimed.BufferSkipBoundedObserver.1(BufferSkipBoundedObserver observableBufferTimed$BufferSkipBoundedObserver0, Collection collection0) {
                }

                @Override
                public void run() {
                    BufferSkipBoundedObserver observableBufferTimed$BufferSkipBoundedObserver0 = BufferSkipBoundedObserver.this;
                    synchronized(observableBufferTimed$BufferSkipBoundedObserver0) {
                        BufferSkipBoundedObserver.this.buffers.remove(this.val$b);
                    }
                    BufferSkipBoundedObserver.access$000(BufferSkipBoundedObserver.this, this.val$b, false, BufferSkipBoundedObserver.this.w);
                }
            }

        }

        @Override
        public void run() {

            class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableBufferTimed.BufferSkipBoundedObserver.2 implements Runnable {
                final Collection val$b;

                dji.thirdparty.io.reactivex.internal.operators.observable.ObservableBufferTimed.BufferSkipBoundedObserver.2(BufferSkipBoundedObserver observableBufferTimed$BufferSkipBoundedObserver0, Collection collection0) {
                }

                @Override
                public void run() {
                }
            }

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

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

