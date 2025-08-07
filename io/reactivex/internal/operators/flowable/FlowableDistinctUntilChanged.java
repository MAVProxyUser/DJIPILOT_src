package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

public final class FlowableDistinctUntilChanged extends AbstractFlowableWithUpstream {
    static final class DistinctUntilChangedConditionalSubscriber extends BasicFuseableConditionalSubscriber {
        final BiPredicate comparer;
        boolean hasValue;
        final Function keySelector;
        Object last;

        DistinctUntilChangedConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Function function0, BiPredicate biPredicate0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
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
                this.upstream.request(1L);
            }
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class DistinctUntilChangedSubscriber extends BasicFuseableSubscriber implements ConditionalSubscriber {
        final BiPredicate comparer;
        boolean hasValue;
        final Function keySelector;
        Object last;

        DistinctUntilChangedSubscriber(Subscriber subscriber0, Function function0, BiPredicate biPredicate0) {
            super(subscriber0);
            this.keySelector = function0;
            this.comparer = biPredicate0;
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            return this.transitiveBoundaryFusion(v);
        }

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    final BiPredicate comparer;
    final Function keySelector;

    public FlowableDistinctUntilChanged(Flowable flowable0, Function function0, BiPredicate biPredicate0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        if((subscriber0 instanceof ConditionalSubscriber)) {
            this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DistinctUntilChangedConditionalSubscriber(((ConditionalSubscriber)subscriber0), this.keySelector, this.comparer));
            return;
        }
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DistinctUntilChangedSubscriber(subscriber0, this.keySelector, this.comparer));
    }
}

