package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelPeek extends ParallelFlowable {
    static final class ParallelPeekSubscriber implements FlowableSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        final ParallelPeek nmU;
        Subscription upstream;

        ParallelPeekSubscriber(Subscriber subscriber0, ParallelPeek parallelPeek0) {
        }

        @Override  // org.reactivestreams.Subscription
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
            if(!this.done) {
                try {
                    this.nmU.onNext.accept(object0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.onError(throwable0);
                    return;
                }
                this.downstream.onNext(object0);
                try {
                    this.nmU.njB.accept(object0);
                }
                catch(Throwable throwable1) {
                    Exceptions.throwIfFatal(throwable1);
                    this.onError(throwable1);
                }
                return;
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Consumer njB;
    final LongConsumer njC;
    final Action njD;
    final ParallelFlowable nmN;
    final Action nmT;
    final Action onComplete;
    final Consumer onError;
    final Consumer onNext;
    final Consumer onSubscribe;

    public ParallelPeek(ParallelFlowable parallelFlowable0, Consumer consumer0, Consumer consumer1, Consumer consumer2, Action action0, Action action1, Consumer consumer3, LongConsumer longConsumer0, Action action2) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

