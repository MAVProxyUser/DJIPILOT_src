package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import dji.thirdparty.io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableDistinctUntilChanged extends AbstractFlowableWithUpstream {
    static final class DistinctUntilChangedConditionalSubscriber extends BasicFuseableConditionalSubscriber {
        final BiPredicate comparer;
        boolean hasValue;
        final Function keySelector;
        Object last;

        DistinctUntilChangedConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Function function0, BiPredicate biPredicate0) {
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

    static final class DistinctUntilChangedSubscriber extends BasicFuseableSubscriber implements ConditionalSubscriber {
        final BiPredicate comparer;
        boolean hasValue;
        final Function keySelector;
        Object last;

        DistinctUntilChangedSubscriber(Subscriber subscriber0, Function function0, BiPredicate biPredicate0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            while(true) {
            label_0:
                Object object0 = this.qs.poll();
                if(object0 == null) {
                    return null;
                }
                Object object1 = this.keySelector.apply(object0);
                if(!this.hasValue) {
                    this.hasValue = true;
                    this.last = object1;
                    return object0;
                }
                if(!this.comparer.test(this.last, object1)) {
                    this.last = object1;
                    return object0;
                }
                this.last = object1;
                if(this.sourceMode == 1) {
                    goto label_0;
                }
                this.s.request(1L);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            return this.transitiveBoundaryFusion(v);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
            if(this.done) {
                return false;
            }
            if(this.sourceMode != 0) {
                this.actual.onNext(object0);
                return true;
            }
            try {
                Object object1 = this.keySelector.apply(object0);
                if(this.hasValue) {
                    boolean z = this.comparer.test(this.last, object1);
                    this.last = object1;
                    if(z) {
                        return false;
                    }
                }
                else {
                    this.hasValue = true;
                    this.last = object1;
                }
            }
            catch(Throwable throwable0) {
                this.fail(throwable0);
                return true;
            }
            this.actual.onNext(object0);
            return true;
        }
    }

    final BiPredicate comparer;
    final Function keySelector;

    public FlowableDistinctUntilChanged(Publisher publisher0, Function function0, BiPredicate biPredicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

