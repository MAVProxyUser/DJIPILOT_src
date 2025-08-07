package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableElementAt extends AbstractFlowableWithUpstream {
    static final class ElementAtSubscriber extends DeferredScalarSubscription implements FlowableSubscriber {
        long count;
        final Object defaultValue;
        boolean done;
        final boolean errorOnFewer;
        final long index;
        private static final long serialVersionUID;
        Subscription upstream;

        ElementAtSubscriber(Subscriber subscriber0, long v, Object object0, boolean z) {
        }

        @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            long v = this.count;
            if(v == this.index) {
                this.done = true;
                this.upstream.cancel();
                this.complete(object0);
                return;
            }
            this.count = v + 1L;
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Object defaultValue;
    final boolean errorOnFewer;
    final long index;

    public FlowableElementAt(Flowable flowable0, long v, Object object0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

