package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import org.reactivestreams.Subscriber;

public final class FlowableFromArray extends Flowable {
    static final class ArrayConditionalSubscription extends BaseArraySubscription {
        final ConditionalSubscriber downstream;
        private static final long serialVersionUID;

        ArrayConditionalSubscription(ConditionalSubscriber conditionalSubscriber0, Object[] arr_object) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
        void fastPath() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
        void slowPath(long v) {
        }
    }

    static final class ArraySubscription extends BaseArraySubscription {
        final Subscriber downstream;
        private static final long serialVersionUID;

        ArraySubscription(Subscriber subscriber0, Object[] arr_object) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
        void fastPath() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
        void slowPath(long v) {
        }
    }

    static abstract class BaseArraySubscription extends BasicQueueSubscription {
        final Object[] array;
        volatile boolean cancelled;
        int index;
        private static final long serialVersionUID;

        BaseArraySubscription(Object[] arr_object) {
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

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public final Object poll() {
            int v = this.index;
            Object[] arr_object = this.array;
            if(v == arr_object.length) {
                return null;
            }
            this.index = v + 1;
            return ObjectHelper.requireNonNull(arr_object[v], "array element is null");
        }

        @Override  // org.reactivestreams.Subscription
        public final void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int v) {
        }

        abstract void slowPath(long arg1);
    }

    final Object[] array;

    public FlowableFromArray(Object[] arr_object) {
        this.array = arr_object;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

