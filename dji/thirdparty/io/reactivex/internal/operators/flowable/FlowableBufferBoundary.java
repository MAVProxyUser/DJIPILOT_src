package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber;
import dji.thirdparty.io.reactivex.internal.util.QueueDrainHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableBufferBoundary extends AbstractFlowableWithUpstream {
    static final class BufferBoundarySubscriber extends QueueDrainSubscriber implements Disposable, Subscription {
        final Function bufferClose;
        final Publisher bufferOpen;
        final Callable bufferSupplier;
        final List buffers;
        final CompositeDisposable resources;
        Subscription s;
        final AtomicInteger windows;

        BufferBoundarySubscriber(Subscriber subscriber0, Publisher publisher0, Function function0, Callable callable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean accept(Subscriber subscriber0, Object object0) {
        }

        public boolean accept(Subscriber subscriber0, Collection collection0) {
            subscriber0.onNext(collection0);
            return true;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void close(Collection collection0, Disposable disposable0) {
        }

        void complete() {
            synchronized(this) {
                ArrayList arrayList0 = new ArrayList(this.buffers);
                this.buffers.clear();
            }
            SimplePlainQueue simplePlainQueue0 = this.queue;
            for(Object object0: arrayList0) {
                simplePlainQueue0.offer(((Collection)object0));
            }
            this.done = true;
            if(this.enter()) {
                QueueDrainHelper.drainMaxLoop(simplePlainQueue0, this.actual, false, this, this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.resources.dispose();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
            Publisher publisher0;
            Collection collection0;
            if(this.cancelled) {
                return;
            }
            try {
                collection0 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
                goto label_8;
            }
            catch(Throwable throwable0) {
            }
            Exceptions.throwIfFatal(throwable0);
            this.onError(throwable0);
            return;
            try {
            label_8:
                publisher0 = (Publisher)ObjectHelper.requireNonNull(this.bufferClose.apply(object0), "The buffer closing publisher is null");
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                this.onError(throwable1);
                return;
            }
            if(this.cancelled) {
                return;
            }
            synchronized(this) {
                if(this.cancelled) {
                    return;
                }
                this.buffers.add(collection0);
            }
            BufferCloseSubscriber flowableBufferBoundary$BufferCloseSubscriber0 = new BufferCloseSubscriber(collection0, this);
            this.resources.add(flowableBufferBoundary$BufferCloseSubscriber0);
            this.windows.getAndIncrement();
            publisher0.subscribe(flowableBufferBoundary$BufferCloseSubscriber0);
        }

        void openFinished(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class BufferCloseSubscriber extends DisposableSubscriber {
        boolean done;
        final BufferBoundarySubscriber parent;
        final Collection value;

        BufferCloseSubscriber(Collection collection0, BufferBoundarySubscriber flowableBufferBoundary$BufferBoundarySubscriber0) {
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
            this.parent.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    static final class BufferOpenSubscriber extends DisposableSubscriber {
        boolean done;
        final BufferBoundarySubscriber parent;

        BufferOpenSubscriber(BufferBoundarySubscriber flowableBufferBoundary$BufferBoundarySubscriber0) {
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

    final Function bufferClose;
    final Publisher bufferOpen;
    final Callable bufferSupplier;

    public FlowableBufferBoundary(Publisher publisher0, Publisher publisher1, Function function0, Callable callable0) {
        super(publisher0);
        this.bufferOpen = publisher1;
        this.bufferClose = function0;
        this.bufferSupplier = callable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

