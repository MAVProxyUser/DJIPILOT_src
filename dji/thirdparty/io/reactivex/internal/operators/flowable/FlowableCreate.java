package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.BackpressureStrategy;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.FlowableEmitter;
import dji.thirdparty.io.reactivex.FlowableOnSubscribe;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Cancellable;
import dji.thirdparty.io.reactivex.internal.disposables.CancellableDisposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableCreate extends Flowable {
    static abstract class BaseEmitter extends AtomicLong implements FlowableEmitter, Subscription {
        final Subscriber actual;
        final SequentialDisposable serial;
        private static final long serialVersionUID;

        BaseEmitter(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public final boolean isCancelled() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        void onRequested() {
        }

        void onUnsubscribed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public final long requested() {
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public final FlowableEmitter serialize() {
            return new SerializedEmitter(this);
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public final void setCancellable(Cancellable cancellable0) {
            this.setDisposable(new CancellableDisposable(cancellable0));
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public final void setDisposable(Disposable disposable0) {
        }
    }

    static final class BufferAsyncEmitter extends BaseEmitter {
        volatile boolean done;
        Throwable error;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;
        final AtomicInteger wip;

        BufferAsyncEmitter(Subscriber subscriber0, int v) {
            super(subscriber0);
            this.queue = new SpscLinkedArrayQueue(v);
            this.wip = new AtomicInteger();
        }

        void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        public void onComplete() {
            this.done = true;
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onNext(Object object0) {
            if(!this.done && !this.isCancelled()) {
                if(object0 == null) {
                    this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                this.queue.offer(object0);
                this.drain();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        void onRequested() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        void onUnsubscribed() {
        }
    }

    static final class DropAsyncEmitter extends NoOverflowBaseAsyncEmitter {
        private static final long serialVersionUID;

        DropAsyncEmitter(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$NoOverflowBaseAsyncEmitter
        void onOverflow() {
        }
    }

    static final class ErrorAsyncEmitter extends NoOverflowBaseAsyncEmitter {
        private static final long serialVersionUID;

        ErrorAsyncEmitter(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$NoOverflowBaseAsyncEmitter
        void onOverflow() {
        }
    }

    static final class LatestAsyncEmitter extends BaseEmitter {
        volatile boolean done;
        Throwable error;
        final AtomicReference queue;
        private static final long serialVersionUID;
        final AtomicInteger wip;

        LatestAsyncEmitter(Subscriber subscriber0) {
        }

        void drain() {
            int v3;
            if(this.wip.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber0 = this.actual;
            AtomicReference atomicReference0 = this.queue;
            int v = 1;
            do {
                long v1 = this.get();
                long v2;
                for(v2 = 0L; true; ++v2) {
                    v3 = 0;
                    int v4 = Long.compare(v2, v1);
                    if(v4 == 0) {
                        break;
                    }
                    if(this.isCancelled()) {
                        atomicReference0.lazySet(null);
                        return;
                    }
                    boolean z = this.done;
                    Object object0 = atomicReference0.getAndSet(null);
                    int v5 = object0 == null ? 1 : 0;
                    if((z) && v5 != 0) {
                        Throwable throwable0 = this.error;
                        if(throwable0 != null) {
                            super.onError(throwable0);
                            return;
                        }
                        super.onComplete();
                        return;
                    }
                    if(v5 != 0) {
                        break;
                    }
                    subscriber0.onNext(object0);
                }
                if(v4 == 0) {
                    if(this.isCancelled()) {
                        atomicReference0.lazySet(null);
                        return;
                    }
                    boolean z1 = this.done;
                    if(atomicReference0.get() == null) {
                        v3 = 1;
                    }
                    if((z1) && v3 != 0) {
                        Throwable throwable1 = this.error;
                        if(throwable1 != null) {
                            super.onError(throwable1);
                            return;
                        }
                        super.onComplete();
                        return;
                    }
                }
                if(v2 != 0L) {
                    BackpressureHelper.produced(this, v2);
                }
                v = this.wip.addAndGet(-v);
            }
            while(v != 0);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        void onRequested() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        void onUnsubscribed() {
            if(this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }
    }

    static final class MissingEmitter extends BaseEmitter {
        private static final long serialVersionUID;

        MissingEmitter(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onNext(Object object0) {
            if(this.isCancelled()) {
                return;
            }
            if(object0 != null) {
                this.actual.onNext(object0);
                do {
                    long v = this.get();
                }
                while(v != 0L && !this.compareAndSet(v, v - 1L));
                return;
            }
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        }
    }

    static abstract class NoOverflowBaseAsyncEmitter extends BaseEmitter {
        private static final long serialVersionUID;

        NoOverflowBaseAsyncEmitter(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public final void onNext(Object object0) {
        }

        abstract void onOverflow();
    }

    static final class SerializedEmitter extends AtomicInteger implements FlowableEmitter {
        volatile boolean done;
        final BaseEmitter emitter;
        final AtomicThrowable error;
        final SimplePlainQueue queue;
        private static final long serialVersionUID;

        SerializedEmitter(BaseEmitter flowableCreate$BaseEmitter0) {
        }

        void drain() {
        }

        void drainLoop() {
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public boolean isCancelled() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public long requested() {
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public FlowableEmitter serialize() {
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public void setCancellable(Cancellable cancellable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.FlowableEmitter
        public void setDisposable(Disposable disposable0) {
        }
    }

    final BackpressureStrategy backpressure;
    final FlowableOnSubscribe source;

    public FlowableCreate(FlowableOnSubscribe flowableOnSubscribe0, BackpressureStrategy backpressureStrategy0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        MissingEmitter flowableCreate$MissingEmitter0;
        switch(dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate.1.$SwitchMap$io$reactivex$BackpressureStrategy[this.backpressure.ordinal()]) {
            case 1: {
                flowableCreate$MissingEmitter0 = new MissingEmitter(subscriber0);
                break;
            }
            case 2: {
                flowableCreate$MissingEmitter0 = new ErrorAsyncEmitter(subscriber0);
                break;
            }
            case 3: {
                flowableCreate$MissingEmitter0 = new DropAsyncEmitter(subscriber0);
                break;
            }
            case 4: {
                flowableCreate$MissingEmitter0 = new LatestAsyncEmitter(subscriber0);
                break;
            }
            default: {
                flowableCreate$MissingEmitter0 = new BufferAsyncEmitter(subscriber0, FlowableCreate.bufferSize());
            }
        }
        subscriber0.onSubscribe(flowableCreate$MissingEmitter0);
        try {
            this.source.subscribe(flowableCreate$MissingEmitter0);
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            flowableCreate$MissingEmitter0.onError(throwable0);
        }
    }

    class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCreate.1 {
        static final int[] $SwitchMap$io$reactivex$BackpressureStrategy;

        static {
        }
    }

}

