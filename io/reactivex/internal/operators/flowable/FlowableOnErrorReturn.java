package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import org.reactivestreams.Subscriber;

public final class FlowableOnErrorReturn extends AbstractFlowableWithUpstream {
    static final class OnErrorReturnSubscriber extends SinglePostCompleteSubscriber {
        private static final long serialVersionUID;
        final Function valueSupplier;

        OnErrorReturnSubscriber(Subscriber subscriber0, Function function0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            ++this.produced;
            this.downstream.onNext(object0);
        }
    }

    final Function valueSupplier;

    public FlowableOnErrorReturn(Flowable flowable0, Function function0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

