package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableFilter extends AbstractFlowableWithUpstream {
    static final class FilterConditionalSubscriber extends BasicFuseableConditionalSubscriber {
        final Predicate filter;

        FilterConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Predicate predicate0) {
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

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class FilterSubscriber extends BasicFuseableSubscriber implements ConditionalSubscriber {
        final Predicate filter;

        FilterSubscriber(Subscriber subscriber0, Predicate predicate0) {
            super(subscriber0);
            this.filter = predicate0;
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

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
            boolean z;
            if(this.done) {
                return false;
            }
            if(this.sourceMode != 0) {
                this.actual.onNext(null);
                return true;
            }
            try {
                z = this.filter.test(object0);
            }
            catch(Throwable throwable0) {
                this.fail(throwable0);
                return true;
            }
            if(z) {
                this.actual.onNext(object0);
            }
            return z;
        }
    }

    final Predicate predicate;

    public FlowableFilter(Publisher publisher0, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

