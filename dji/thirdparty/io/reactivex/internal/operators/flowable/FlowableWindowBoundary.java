package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.processors.UnicastProcessor;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableWindowBoundary extends AbstractFlowableWithUpstream {
    static final class WindowBoundaryInnerSubscriber extends DisposableSubscriber {
        boolean done;
        final WindowBoundaryMainSubscriber parent;

        WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber flowableWindowBoundary$WindowBoundaryMainSubscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.parent.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    static final class WindowBoundaryMainSubscriber extends QueueDrainSubscriber implements Subscription {
        static final Object NEXT;
        final AtomicReference boundary;
        final int bufferSize;
        final Publisher other;
        Subscription s;
        UnicastProcessor window;
        final AtomicLong windows;

        static {
            WindowBoundaryMainSubscriber.NEXT = new Object();
        }

        WindowBoundaryMainSubscriber(Subscriber subscriber0, Publisher publisher0, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean accept(Subscriber subscriber0, Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void drainLoop() {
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
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final int bufferSize;
    final Publisher other;

    public FlowableWindowBoundary(Publisher publisher0, Publisher publisher1, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

