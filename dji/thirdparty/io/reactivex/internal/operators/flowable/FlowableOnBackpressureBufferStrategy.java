package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.BackpressureOverflowStrategy;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableOnBackpressureBufferStrategy extends AbstractFlowableWithUpstream {
    static final class OnBackpressureBufferStrategySubscriber extends AtomicInteger implements Subscriber, Subscription {
        final Subscriber actual;
        final long bufferSize;
        volatile boolean cancelled;
        final Deque deque;
        volatile boolean done;
        Throwable error;
        final Action onOverflow;
        final AtomicLong requested;
        Subscription s;
        private static final long serialVersionUID;
        final BackpressureOverflowStrategy strategy;

        OnBackpressureBufferStrategySubscriber(Subscriber subscriber0, Action action0, BackpressureOverflowStrategy backpressureOverflowStrategy0, long v) {
            this.actual = subscriber0;
            this.onOverflow = action0;
            this.strategy = backpressureOverflowStrategy0;
            this.bufferSize = v;
            this.requested = new AtomicLong();
            this.deque = new ArrayDeque();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void clear(Deque deque0) {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            this.drain();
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

    final long bufferSize;
    final Action onOverflow;
    final BackpressureOverflowStrategy strategy;

    public FlowableOnBackpressureBufferStrategy(Publisher publisher0, long v, Action action0, BackpressureOverflowStrategy backpressureOverflowStrategy0) {
        super(publisher0);
        this.bufferSize = v;
        this.onOverflow = action0;
        this.strategy = backpressureOverflowStrategy0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }

    class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy.1 {
        static final int[] $SwitchMap$io$reactivex$BackpressureOverflowStrategy;

        static {
        }
    }

}

