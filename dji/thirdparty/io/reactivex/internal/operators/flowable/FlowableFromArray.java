package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicQueueSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableFromArray extends Flowable {
    static final class ArrayConditionalSubscription extends BaseArraySubscription {
        final ConditionalSubscriber actual;
        private static final long serialVersionUID;

        ArrayConditionalSubscription(ConditionalSubscriber conditionalSubscriber0, Object[] arr_object) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
        void fastPath() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
        void slowPath(long v) {
        }
    }

    static final class ArraySubscription extends BaseArraySubscription {
        final Subscriber actual;
        private static final long serialVersionUID;

        ArraySubscription(Subscriber subscriber0, Object[] arr_object) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
        void fastPath() {
            Object[] arr_object = this.array;
            Subscriber subscriber0 = this.actual;
            for(int v = this.index; v != arr_object.length; ++v) {
                if(this.cancelled) {
                    return;
                }
                Object object0 = arr_object[v];
                if(object0 == null) {
                    subscriber0.onError(new NullPointerException("array element is null"));
                    return;
                }
                subscriber0.onNext(object0);
            }
            if(this.cancelled) {
                return;
            }
            subscriber0.onComplete();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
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

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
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
            int v = this.index;
            Object[] arr_object = this.array;
            if(v == arr_object.length) {
                return null;
            }
            this.index = v + 1;
            return ObjectHelper.requireNonNull(arr_object[v], "array element is null");
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public final void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int v) {
        }

        abstract void slowPath(long arg1);
    }

    final Object[] array;

    public FlowableFromArray(Object[] arr_object) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

