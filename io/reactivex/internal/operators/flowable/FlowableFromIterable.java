package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Iterator;
import org.reactivestreams.Subscriber;

public final class FlowableFromIterable extends Flowable {
    static abstract class BaseRangeSubscription extends BasicQueueSubscription {
        volatile boolean cancelled;
        Iterator it;
        boolean once;
        private static final long serialVersionUID;

        BaseRangeSubscription(Iterator iterator0) {
        }

        @Override  // org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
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
        }

        @Override  // org.reactivestreams.Subscription
        public final void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public final int requestFusion(int v) {
        }

        abstract void slowPath(long arg1);
    }

    static final class IteratorConditionalSubscription extends BaseRangeSubscription {
        final ConditionalSubscriber downstream;
        private static final long serialVersionUID;

        IteratorConditionalSubscription(ConditionalSubscriber conditionalSubscriber0, Iterator iterator0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
        void fastPath() {
            Object object0;
            Iterator iterator0 = this.it;
            ConditionalSubscriber conditionalSubscriber0 = this.downstream;
            do {
                if(this.cancelled) {
                    return;
                }
                try {
                    object0 = iterator0.next();
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    conditionalSubscriber0.onError(throwable0);
                    return;
                }
                if(this.cancelled) {
                    return;
                }
                if(object0 == null) {
                    conditionalSubscriber0.onError(new NullPointerException("Iterator.next() returned a null value"));
                    return;
                }
                conditionalSubscriber0.tryOnNext(object0);
                if(this.cancelled) {
                    return;
                }
                try {
                    boolean z = iterator0.hasNext();
                }
                catch(Throwable throwable1) {
                    Exceptions.throwIfFatal(throwable1);
                    conditionalSubscriber0.onError(throwable1);
                    return;
                }
            }
            while(z);
            if(!this.cancelled) {
                conditionalSubscriber0.onComplete();
            }
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    static final class IteratorSubscription extends BaseRangeSubscription {
        final Subscriber downstream;
        private static final long serialVersionUID;

        IteratorSubscription(Subscriber subscriber0, Iterator iterator0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
        void fastPath() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableFromIterable$BaseRangeSubscription
        void slowPath(long v) {
        }
    }

    final Iterable source;

    public FlowableFromIterable(Iterable iterable0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        Iterator iterator0;
        try {
            iterator0 = this.source.iterator();
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, subscriber0);
            return;
        }
        FlowableFromIterable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscriber0, iterator0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Iterator iterator0) {
    }
}

