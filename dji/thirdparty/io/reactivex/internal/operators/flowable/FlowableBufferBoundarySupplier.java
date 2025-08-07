package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableBufferBoundarySupplier extends AbstractFlowableWithUpstream {
    static final class BufferBoundarySubscriber extends DisposableSubscriber {
        boolean once;
        final BufferBoundarySupplierSubscriber parent;

        BufferBoundarySubscriber(BufferBoundarySupplierSubscriber flowableBufferBoundarySupplier$BufferBoundarySupplierSubscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.once) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.once = true;
            this.parent.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    static final class BufferBoundarySupplierSubscriber extends QueueDrainSubscriber implements Disposable, Subscriber, Subscription {
        final Callable boundarySupplier;
        Collection buffer;
        final Callable bufferSupplier;
        final AtomicReference other;
        Subscription s;

        BufferBoundarySupplierSubscriber(Subscriber subscriber0, Callable callable0, Callable callable1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean accept(Subscriber subscriber0, Object object0) {
            return this.accept(subscriber0, ((Collection)object0));
        }

        public boolean accept(Subscriber subscriber0, Collection collection0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeOther() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void next() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.cancel();
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Callable boundarySupplier;
    final Callable bufferSupplier;

    public FlowableBufferBoundarySupplier(Publisher publisher0, Callable callable0, Callable callable1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

