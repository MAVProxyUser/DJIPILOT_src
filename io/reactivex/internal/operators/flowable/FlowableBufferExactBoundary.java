package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableBufferExactBoundary extends AbstractFlowableWithUpstream {
    static final class BufferBoundarySubscriber extends DisposableSubscriber {
        final BufferExactBoundarySubscriber njk;

        BufferBoundarySubscriber(BufferExactBoundarySubscriber flowableBufferExactBoundary$BufferExactBoundarySubscriber0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            this.njk.next();
        }
    }

    static final class BufferExactBoundarySubscriber extends QueueDrainSubscriber implements FlowableSubscriber, Disposable, Subscription {
        Collection buffer;
        final Callable bufferSupplier;
        final Publisher njj;
        Disposable njl;
        Subscription upstream;

        BufferExactBoundarySubscriber(Subscriber subscriber0, Callable callable0, Publisher publisher0) {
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
            this.cancel();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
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

    final Callable bufferSupplier;
    final Publisher njj;

    public FlowableBufferExactBoundary(Flowable flowable0, Publisher publisher0, Callable callable0) {
        super(flowable0);
        this.njj = publisher0;
        this.bufferSupplier = callable0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new BufferExactBoundarySubscriber(new SerializedSubscriber(subscriber0), this.bufferSupplier, this.njj));
    }
}

