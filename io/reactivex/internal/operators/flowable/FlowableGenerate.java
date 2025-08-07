package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableGenerate extends Flowable {
    static final class GeneratorSubscription extends AtomicLong implements Emitter, Subscription {
        volatile boolean cancelled;
        final Consumer disposeState;
        final Subscriber downstream;
        final BiFunction generator;
        boolean hasNext;
        private static final long serialVersionUID;
        Object state;
        boolean terminate;

        GeneratorSubscription(Subscriber subscriber0, BiFunction biFunction0, Consumer consumer0, Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        private void dispose(Object object0) {
        }

        @Override  // io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Consumer disposeState;
    final BiFunction generator;
    final Callable stateSupplier;

    public FlowableGenerate(Callable callable0, BiFunction biFunction0, Consumer consumer0) {
        this.stateSupplier = callable0;
        this.generator = biFunction0;
        this.disposeState = consumer0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

