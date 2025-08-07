package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Emitter;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

public final class FlowableGenerate extends Flowable {
    static final class GeneratorSubscription extends AtomicLong implements Emitter, Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        final Consumer disposeState;
        final BiFunction generator;
        private static final long serialVersionUID;
        Object state;
        boolean terminate;

        GeneratorSubscription(Subscriber subscriber0, BiFunction biFunction0, Consumer consumer0, Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        private void dispose(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onComplete() {
            this.terminate = true;
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Consumer disposeState;
    final BiFunction generator;
    final Callable stateSupplier;

    public FlowableGenerate(Callable callable0, BiFunction biFunction0, Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

