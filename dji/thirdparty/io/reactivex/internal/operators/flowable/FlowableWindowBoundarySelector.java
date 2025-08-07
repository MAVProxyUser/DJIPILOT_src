package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.queue.MpscLinkedQueue;
import dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.processors.UnicastProcessor;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableWindowBoundarySelector extends AbstractFlowableWithUpstream {
    static final class OperatorWindowBoundaryCloseSubscriber extends DisposableSubscriber {
        boolean done;
        final WindowBoundaryMainSubscriber parent;
        final UnicastProcessor w;

        OperatorWindowBoundaryCloseSubscriber(WindowBoundaryMainSubscriber flowableWindowBoundarySelector$WindowBoundaryMainSubscriber0, UnicastProcessor unicastProcessor0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.parent.close(this);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.parent.error(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    static final class OperatorWindowBoundaryOpenSubscriber extends DisposableSubscriber {
        boolean done;
        final WindowBoundaryMainSubscriber parent;

        OperatorWindowBoundaryOpenSubscriber(WindowBoundaryMainSubscriber flowableWindowBoundarySelector$WindowBoundaryMainSubscriber0) {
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
    }

    static final class WindowBoundaryMainSubscriber extends QueueDrainSubscriber implements Subscription {
        final AtomicReference boundary;
        final int bufferSize;
        final Function close;
        final Publisher open;
        final CompositeDisposable resources;
        Subscription s;
        final AtomicLong windows;
        final List ws;

        WindowBoundaryMainSubscriber(Subscriber subscriber0, Publisher publisher0, Function function0, int v) {
            super(subscriber0, new MpscLinkedQueue());
            this.boundary = new AtomicReference();
            this.windows = new AtomicLong();
            this.open = publisher0;
            this.close = function0;
            this.bufferSize = v;
            this.resources = new CompositeDisposable();
            this.ws = new ArrayList();
            this.windows.lazySet(1L);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean accept(Subscriber subscriber0, Object object0) {
            return false;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void close(OperatorWindowBoundaryCloseSubscriber flowableWindowBoundarySelector$OperatorWindowBoundaryCloseSubscriber0) {
        }

        void dispose() {
        }

        void drainLoop() {
        }

        void error(Throwable throwable0) {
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

        void open(Object object0) {
            this.queue.offer(new WindowOperation(null, object0));
            if(this.enter()) {
                this.drainLoop();
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class WindowOperation {
        final Object open;
        final UnicastProcessor w;

        WindowOperation(UnicastProcessor unicastProcessor0, Object object0) {
        }
    }

    final int bufferSize;
    final Function close;
    final Publisher open;

    public FlowableWindowBoundarySelector(Publisher publisher0, Publisher publisher1, Function function0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

