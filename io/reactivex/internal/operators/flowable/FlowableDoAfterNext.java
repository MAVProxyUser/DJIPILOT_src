package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

public final class FlowableDoAfterNext extends AbstractFlowableWithUpstream {
    static final class DoAfterConditionalSubscriber extends BasicFuseableConditionalSubscriber {
        final Consumer njB;

        DoAfterConditionalSubscriber(ConditionalSubscriber conditionalSubscriber0, Consumer consumer0) {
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

        @Override  // io.reactivex.internal.fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object object0) {
        }
    }

    static final class DoAfterSubscriber extends BasicFuseableSubscriber {
        final Consumer njB;

        DoAfterSubscriber(Subscriber subscriber0, Consumer consumer0) {
            super(subscriber0);
            this.njB = consumer0;
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            this.downstream.onNext(object0);
            if(this.sourceMode == 0) {
                try {
                    this.njB.accept(object0);
                }
                catch(Throwable throwable0) {
                    this.fail(throwable0);
                }
                return;
            }
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Consumer njB;

    public FlowableDoAfterNext(Flowable flowable0, Consumer consumer0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

