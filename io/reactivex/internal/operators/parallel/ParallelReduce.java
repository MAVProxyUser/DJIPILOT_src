package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelReduce extends ParallelFlowable {
    static final class ParallelReduceSubscriber extends DeferredScalarSubscriber {
        Object accumulator;
        boolean done;
        final BiFunction reducer;
        private static final long serialVersionUID;

        ParallelReduceSubscriber(Subscriber subscriber0, Object object0, BiFunction biFunction0) {
        }

        @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
        public void cancel() {
        }

        @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
        public void onComplete() {
            if(!this.done) {
                this.done = true;
                Object object0 = this.accumulator;
                this.accumulator = null;
                this.complete(object0);
            }
        }

        @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            Object object1;
            if(!this.done) {
                try {
                    object1 = ObjectHelper.requireNonNull(this.reducer.apply(this.accumulator, object0), "The reducer returned a null value");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.cancel();
                    this.onError(throwable0);
                    return;
                }
                this.accumulator = object1;
                return;
            }
        }

        @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Callable initialSupplier;
    final ParallelFlowable nmN;
    final BiFunction reducer;

    public ParallelReduce(ParallelFlowable parallelFlowable0, Callable callable0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber, Throwable throwable0) {
    }

    @Override  // io.reactivex.parallel.ParallelFlowable
    public int ejl() {
    }
}

