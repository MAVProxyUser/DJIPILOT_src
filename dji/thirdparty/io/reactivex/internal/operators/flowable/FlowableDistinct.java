package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class FlowableDistinct extends AbstractFlowableWithUpstream {
    static final class DistinctSubscriber extends BasicFuseableSubscriber {
        final Collection collection;
        final Function keySelector;

        DistinctSubscriber(Subscriber subscriber0, Function function0, Collection collection0) {
            super(subscriber0);
            this.keySelector = function0;
            this.collection = collection0;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void clear() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Callable collectionSupplier;
    final Function keySelector;

    public FlowableDistinct(Publisher publisher0, Function function0, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

