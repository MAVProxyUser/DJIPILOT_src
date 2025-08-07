package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import org.reactivestreams.Subscriber;

public final class FlowableRange extends Flowable {
    static abstract class BaseRangeSubscription extends BasicQueueSubscription {
        volatile boolean cancelled;
        final int end;
        int index;
        private static final long serialVersionUID;

        BaseRangeSubscription(int v, int v1) {
        }

        @Override  // org.reactivestreams.Subscription
        public final void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
        }

        abstract void fastPath();

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
        }

        public final Integer poll() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // org.reactivestreams.Subscription
        public final void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int v) {
        }

        abstract void slowPath(long arg1);
    }

    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        final ConditionalSubscriber downstream;
        private static final long serialVersionUID;

        RangeConditionalSubscription(ConditionalSubscriber conditionalSubscriber0, int v, int v1) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
        void slowPath(long v) {
            int v1 = this.end;
            int v2 = this.index;
            ConditionalSubscriber conditionalSubscriber0 = this.downstream;
            long v3 = v;
            do {
                long v4 = 0L;
                do {
                label_5:
                    if(v4 != v3 && v2 != v1) {
                        if(this.cancelled) {
                            return;
                        }
                        if(conditionalSubscriber0.tryOnNext(Integer.valueOf(v2))) {
                            ++v4;
                        }
                        ++v2;
                        goto label_5;
                    }
                    if(v2 == v1) {
                        if(!this.cancelled) {
                            conditionalSubscriber0.onComplete();
                        }
                        return;
                    }
                    v3 = this.get();
                }
                while(v4 != v3);
                this.index = v2;
                v3 = this.addAndGet(-v4);
            }
            while(v3 != 0L);
        }
    }

    static final class RangeSubscription extends BaseRangeSubscription {
        final Subscriber downstream;
        private static final long serialVersionUID;

        RangeSubscription(Subscriber subscriber0, int v, int v1) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    final int end;
    final int start;

    public FlowableRange(int v, int v1) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

