package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicQueueSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableRangeLong extends Flowable {
    static abstract class BaseRangeSubscription extends BasicQueueSubscription {
        volatile boolean cancelled;
        final long end;
        long index;
        private static final long serialVersionUID;

        BaseRangeSubscription(long v, long v1) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.index = this.end;
        }

        abstract void fastPath();

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
        }

        public final Long poll() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int v) {
            return v & 1;
        }

        abstract void slowPath(long arg1);
    }

    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        final ConditionalSubscriber actual;
        private static final long serialVersionUID;

        RangeConditionalSubscription(ConditionalSubscriber conditionalSubscriber0, long v, long v1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    static final class RangeSubscription extends BaseRangeSubscription {
        final Subscriber actual;
        private static final long serialVersionUID;

        RangeSubscription(Subscriber subscriber0, long v, long v1) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    final long end;
    final long start;

    public FlowableRangeLong(long v, long v1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

