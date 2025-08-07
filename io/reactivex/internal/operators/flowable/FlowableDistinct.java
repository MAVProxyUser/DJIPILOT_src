package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

public final class FlowableDistinct extends AbstractFlowableWithUpstream {
    static final class DistinctSubscriber extends BasicFuseableSubscriber {
        final Collection collection;
        final Function keySelector;

        DistinctSubscriber(Subscriber subscriber0, Function function0, Collection collection0) {
        }

        @Override  // io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void clear() {
            this.collection.clear();
            super.clear();
        }

        @Override  // io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Callable collectionSupplier;
    final Function keySelector;

    public FlowableDistinct(Flowable flowable0, Function function0, Callable callable0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

