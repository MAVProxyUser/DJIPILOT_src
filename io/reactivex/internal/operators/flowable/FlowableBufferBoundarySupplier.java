package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableBufferBoundarySupplier extends AbstractFlowableWithUpstream {
    static final class BufferBoundarySubscriber extends DisposableSubscriber {
        final BufferBoundarySupplierSubscriber nji;
        boolean once;

        BufferBoundarySubscriber(BufferBoundarySupplierSubscriber flowableBufferBoundarySupplier$BufferBoundarySupplierSubscriber0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.once) {
                return;
            }
            this.once = true;
            this.cancel();
            this.nji.next();
        }
    }

    static final class BufferBoundarySupplierSubscriber extends QueueDrainSubscriber implements FlowableSubscriber, Disposable, Subscription {
        final Callable boundarySupplier;
        Collection buffer;
        final Callable bufferSupplier;
        final AtomicReference other;
        Subscription upstream;

        BufferBoundarySupplierSubscriber(Subscriber subscriber0, Callable callable0, Callable callable1) {
        }

        @Override  // io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Object object0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Collection collection0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeOther() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void next() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Callable boundarySupplier;
    final Callable bufferSupplier;

    public FlowableBufferBoundarySupplier(Flowable flowable0, Callable callable0, Callable callable1) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

