package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Action;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableOnBackpressureBufferStrategy extends AbstractFlowableWithUpstream {
    static final class OnBackpressureBufferStrategySubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        final long bufferSize;
        volatile boolean cancelled;
        final Deque deque;
        volatile boolean done;
        final Subscriber downstream;
        Throwable error;
        final Action onOverflow;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final BackpressureOverflowStrategy strategy;
        Subscription upstream;

        OnBackpressureBufferStrategySubscriber(Subscriber subscriber0, Action action0, BackpressureOverflowStrategy backpressureOverflowStrategy0, long v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void clear(Deque deque0) {
        }

        void drain() {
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

    final long bufferSize;
    final Action onOverflow;
    final BackpressureOverflowStrategy strategy;

    public FlowableOnBackpressureBufferStrategy(Flowable flowable0, long v, Action action0, BackpressureOverflowStrategy backpressureOverflowStrategy0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    class io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy.1 {
        static final int[] $SwitchMap$io$reactivex$BackpressureOverflowStrategy;

        static {
        }
    }

}

