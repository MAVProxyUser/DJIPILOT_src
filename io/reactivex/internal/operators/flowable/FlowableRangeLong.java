package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import org.reactivestreams.Subscriber;

public final class FlowableRangeLong extends Flowable {
    static abstract class BaseRangeSubscription extends BasicQueueSubscription {
        volatile boolean cancelled;
        final long end;
        long index;
        private static final long serialVersionUID;

        BaseRangeSubscription(long v, long v1) {
        }

        @Override  // org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.index = this.end;
        }

        abstract void fastPath();

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
        }

        public final Long poll() {
            long v = this.index;
            if(v == this.end) {
                return null;
            }
            this.index = 1L + v;
            return v;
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

        RangeConditionalSubscription(ConditionalSubscriber conditionalSubscriber0, long v, long v1) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    static final class RangeSubscription extends BaseRangeSubscription {
        final Subscriber downstream;
        private static final long serialVersionUID;

        RangeSubscription(Subscriber subscriber0, long v, long v1) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
        void fastPath() {
            long v = this.end;
            Subscriber subscriber0 = this.downstream;
            for(long v1 = this.index; v1 != v; ++v1) {
                if(this.cancelled) {
                    return;
                }
                subscriber0.onNext(Long.valueOf(v1));
            }
            if(this.cancelled) {
                return;
            }
            subscriber0.onComplete();
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
        void slowPath(long v) {
            long v1 = this.end;
            Subscriber subscriber0 = this.downstream;
            long v2 = this.index;
            long v3 = v;
            do {
                long v4 = 0L;
                do {
                label_5:
                    if(v4 != v3 && v2 != v1) {
                        if(this.cancelled) {
                            return;
                        }
                        subscriber0.onNext(Long.valueOf(v2));
                        ++v4;
                        ++v2;
                        goto label_5;
                    }
                    if(v2 == v1) {
                        if(!this.cancelled) {
                            subscriber0.onComplete();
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

    final long end;
    final long start;

    public FlowableRangeLong(long v, long v1) {
        this.start = v;
        this.end = v + v1;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

