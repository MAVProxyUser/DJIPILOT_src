package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

public final class FlowableMap extends AbstractFlowableWithUpstream {
    static final class MapConditionalSubscriber extends BasicFuseableConditionalSubscriber {
        final Function mapper;

        MapConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Function function0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            Object object1;
            if(this.done) {
                return;
            }
            if(this.sourceMode != 0) {
                this.downstream.onNext(null);
                return;
            }
            try {
                object1 = ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper function returned a null value.");
            }
            catch(Throwable throwable0) {
                this.fail(throwable0);
                return;
            }
            this.downstream.onNext(object1);
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class MapSubscriber extends BasicFuseableSubscriber {
        final Function mapper;

        MapSubscriber(Subscriber subscriber0, Function function0) {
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

    final Function mapper;

    public FlowableMap(Flowable flowable0, Function function0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

