package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableMap extends AbstractFlowableWithUpstream {
    static final class MapConditionalSubscriber extends BasicFuseableConditionalSubscriber {
        final Function mapper;

        MapConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Function function0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            Object object0 = this.qs.poll();
            return object0 == null ? null : ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper function returned a null value.");
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
            if(this.done) {
                return false;
            }
            try {
                Object object1 = ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper function returned a null value.");
                return this.actual.tryOnNext(object1);
            }
            catch(Throwable throwable0) {
                this.fail(throwable0);
                return true;
            }
        }
    }

    static final class MapSubscriber extends BasicFuseableSubscriber {
        final Function mapper;

        MapSubscriber(Subscriber subscriber0, Function function0) {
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

    final Function mapper;

    public FlowableMap(Publisher publisher0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

