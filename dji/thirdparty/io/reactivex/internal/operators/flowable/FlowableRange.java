package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicQueueSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableRange extends Flowable {
    static abstract class BaseRangeSubscription extends BasicQueueSubscription {
        volatile boolean cancelled;
        final int end;
        int index;
        private static final long serialVersionUID;

        BaseRangeSubscription(int v, int v1) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
        }

        abstract void fastPath();

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
        }

        public final Integer poll() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            return this.poll();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void request(long v) {
            if((SubscriptionHelper.validate(v)) && BackpressureHelper.add(this, v) == 0L) {
                if(v == 0x7FFFFFFFFFFFFFFFL) {
                    this.fastPath();
                    return;
                }
                this.slowPath(v);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int v) {
        }

        abstract void slowPath(long arg1);
    }

    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        final ConditionalSubscriber actual;
        private static final long serialVersionUID;

        RangeConditionalSubscription(ConditionalSubscriber conditionalSubscriber0, int v, int v1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    static final class RangeSubscription extends BaseRangeSubscription {
        final Subscriber actual;
        private static final long serialVersionUID;

        RangeSubscription(Subscriber subscriber0, int v, int v1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
        void fastPath() {
            int v = this.end;
            Subscriber subscriber0 = this.actual;
            for(int v1 = this.index; v1 != v; ++v1) {
                if(this.cancelled) {
                    return;
                }
                subscriber0.onNext(Integer.valueOf(v1));
            }
            if(this.cancelled) {
                return;
            }
            subscriber0.onComplete();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRange$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    final int end;
    final int start;

    public FlowableRange(int v, int v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

