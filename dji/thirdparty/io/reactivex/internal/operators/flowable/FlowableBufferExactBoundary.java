package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber;
import dji.thirdparty.io.reactivex.internal.subscriptions.EmptySubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class FlowableBufferExactBoundary extends AbstractFlowableWithUpstream {
    static final class BufferBoundarySubscriber extends DisposableSubscriber {
        final BufferExactBoundarySubscriber parent;

        BufferBoundarySubscriber(BufferExactBoundarySubscriber flowableBufferExactBoundary$BufferExactBoundarySubscriber0) {
            this.parent = flowableBufferExactBoundary$BufferExactBoundarySubscriber0;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            this.parent.next();
        }
    }

    static final class BufferExactBoundarySubscriber extends QueueDrainSubscriber implements Disposable, Subscriber, Subscription {
        final Publisher boundary;
        Collection buffer;
        final Callable bufferSupplier;
        Disposable other;
        Subscription s;

        BufferExactBoundarySubscriber(Subscriber subscriber0, Callable callable0, Publisher publisher0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean accept(Subscriber subscriber0, Object object0) {
        }

        public boolean accept(Subscriber subscriber0, Collection collection0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        void next() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            Collection collection0;
            if(!SubscriptionHelper.validate(this.s, subscription0)) {
                return;
            }
            this.s = subscription0;
            try {
                collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.cancelled = true;
                subscription0.cancel();
                EmptySubscription.error(throwable0, this.actual);
                return;
            }
            this.buffer = collection0;
            BufferBoundarySubscriber flowableBufferExactBoundary$BufferBoundarySubscriber0 = new BufferBoundarySubscriber(this);
            this.other = flowableBufferExactBoundary$BufferBoundarySubscriber0;
            this.actual.onSubscribe(this);
            if(!this.cancelled) {
                subscription0.request(0x7FFFFFFFFFFFFFFFL);
                this.boundary.subscribe(flowableBufferExactBoundary$BufferBoundarySubscriber0);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Publisher boundary;
    final Callable bufferSupplier;

    public FlowableBufferExactBoundary(Publisher publisher0, Publisher publisher1, Callable callable0) {
        super(publisher0);
        this.boundary = publisher1;
        this.bufferSupplier = callable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

