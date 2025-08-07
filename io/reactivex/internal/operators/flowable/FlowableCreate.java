package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableCreate extends Flowable {
    static abstract class BaseEmitter extends AtomicLong implements FlowableEmitter, Subscription {
        final Subscriber downstream;
        final SequentialDisposable serial;
        private static final long serialVersionUID;

        BaseEmitter(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.FlowableEmitter
        public boolean Mm(Throwable throwable0) {
        }

        @Override  // io.reactivex.FlowableEmitter
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.FlowableEmitter
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
        }

        protected boolean ao(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public final void cancel() {
        }

        protected void complete() {
        }

        @Override  // io.reactivex.FlowableEmitter
        public final FlowableEmitter ehZ() {
        }

        @Override  // io.reactivex.FlowableEmitter
        public final boolean isCancelled() {
        }

        @Override  // io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // io.reactivex.Emitter
        public final void onError(Throwable throwable0) {
        }

        void onRequested() {
        }

        void onUnsubscribed() {
        }

        @Override  // org.reactivestreams.Subscription
        public final void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.add(this, v);
                this.onRequested();
            }
        }

        @Override  // io.reactivex.FlowableEmitter
        public final long requested() {
        }

        @Override
        public String toString() {
            return String.format("%s{%s}", this.getClass().getSimpleName(), super.toString());
        }
    }

    static final class BufferAsyncEmitter extends BaseEmitter {
        volatile boolean done;
        Throwable error;
        final SpscLinkedArrayQueue queue;
        private static final long serialVersionUID;
        final AtomicInteger wip;

        BufferAsyncEmitter(Subscriber subscriber0, int v) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        public boolean Mm(Throwable throwable0) {
            if(!this.done && !this.isCancelled()) {
                if(throwable0 == null) {
                    throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                this.error = throwable0;
                this.done = true;
                this.drain();
                return true;
            }
            return false;
        }

        void drain() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        public void onComplete() {
        }

        @Override  // io.reactivex.Emitter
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

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        void onRequested() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        void onUnsubscribed() {
        }
    }

    static final class DropAsyncEmitter extends NoOverflowBaseAsyncEmitter {
        private static final long serialVersionUID;

        DropAsyncEmitter(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$NoOverflowBaseAsyncEmitter
        void onOverflow() {
        }
    }

    static final class ErrorAsyncEmitter extends NoOverflowBaseAsyncEmitter {
        private static final long serialVersionUID;

        ErrorAsyncEmitter(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$NoOverflowBaseAsyncEmitter
        void onOverflow() {
            this.onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    static final class LatestAsyncEmitter extends BaseEmitter {
        volatile boolean done;
        Throwable error;
        final AtomicReference queue;
        private static final long serialVersionUID;
        final AtomicInteger wip;

        LatestAsyncEmitter(Subscriber subscriber0) {
            super(subscriber0);
            this.queue = new AtomicReference();
            this.wip = new AtomicInteger();
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        public boolean Mm(Throwable throwable0) {
        }

        void drain() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        public void onComplete() {
        }

        @Override  // io.reactivex.Emitter
        public void onNext(Object object0) {
            if(!this.done && !this.isCancelled()) {
                if(object0 == null) {
                    this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                this.queue.set(object0);
                this.drain();
            }
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        void onRequested() {
            this.drain();
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
        void onUnsubscribed() {
        }
    }

    static final class MissingEmitter extends BaseEmitter {
        private static final long serialVersionUID;

        MissingEmitter(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.Emitter
        public void onNext(Object object0) {
        }
    }

    static abstract class NoOverflowBaseAsyncEmitter extends BaseEmitter {
        private static final long serialVersionUID;

        NoOverflowBaseAsyncEmitter(Subscriber subscriber0) {
            super(subscriber0);
        }

        @Override  // io.reactivex.Emitter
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

        @Override  // io.reactivex.FlowableEmitter
        public boolean Mm(Throwable throwable0) {
        }

        @Override  // io.reactivex.FlowableEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.FlowableEmitter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cancellable cancellable0) {
        }

        void drain() {
        }

        void drainLoop() {
        }

        @Override  // io.reactivex.FlowableEmitter
        public FlowableEmitter ehZ() {
        }

        @Override  // io.reactivex.FlowableEmitter
        public boolean isCancelled() {
        }

        @Override  // io.reactivex.Emitter
        public void onComplete() {
            if(!this.emitter.isCancelled() && !this.done) {
                this.done = true;
                this.drain();
            }
        }

        @Override  // io.reactivex.Emitter
        public void onError(Throwable throwable0) {
            if(!this.Mm(throwable0)) {
                RxJavaPlugins.onError(throwable0);
            }
        }

        @Override  // io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableEmitter
        public long requested() {
        }

        @Override
        public String toString() {
            return this.emitter.toString();
        }
    }

    final FlowableOnSubscribe njv;
    final BackpressureStrategy njw;

    public FlowableCreate(FlowableOnSubscribe flowableOnSubscribe0, BackpressureStrategy backpressureStrategy0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        MissingEmitter flowableCreate$MissingEmitter0;
        switch(io.reactivex.internal.operators.flowable.FlowableCreate.1.$SwitchMap$io$reactivex$BackpressureStrategy[this.njw.ordinal()]) {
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
            this.njv.subscribe(flowableCreate$MissingEmitter0);
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            flowableCreate$MissingEmitter0.onError(throwable0);
        }
    }

    class io.reactivex.internal.operators.flowable.FlowableCreate.1 {
        static final int[] $SwitchMap$io$reactivex$BackpressureStrategy;

        static {
        }
    }

}

