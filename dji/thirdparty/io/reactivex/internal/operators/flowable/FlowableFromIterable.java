package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicQueueSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.Iterator;

public final class FlowableFromIterable extends Flowable {
    static abstract class BaseRangeSubscription extends BasicQueueSubscription {
        volatile boolean cancelled;
        Iterator it;
        boolean once;
        private static final long serialVersionUID;

        BaseRangeSubscription(Iterator iterator0) {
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

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public final Object poll() {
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

    static final class IteratorConditionalSubscription extends BaseRangeSubscription {
        final ConditionalSubscriber actual;
        private static final long serialVersionUID;

        IteratorConditionalSubscription(ConditionalSubscriber conditionalSubscriber0, Iterator iterator0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    static final class IteratorSubscription extends BaseRangeSubscription {
        final Subscriber actual;
        private static final long serialVersionUID;

        IteratorSubscription(Subscriber subscriber0, Iterator iterator0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    final Iterable source;

    public FlowableFromIterable(Iterable iterable0) {
    }

    public static void subscribe(Subscriber subscriber0, Iterator iterator0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

