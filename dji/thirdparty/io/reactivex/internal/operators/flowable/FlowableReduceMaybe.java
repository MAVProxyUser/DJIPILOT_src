package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamPublisher;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

public final class FlowableReduceMaybe extends Maybe implements FuseToFlowable, HasUpstreamPublisher {
    static final class ReduceSubscriber implements Disposable, Subscriber {
        final MaybeObserver actual;
        boolean done;
        final BiFunction reducer;
        Subscription s;
        Object value;

        ReduceSubscriber(MaybeObserver maybeObserver0, BiFunction biFunction0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            Object object1 = this.value;
            if(object1 == null) {
                this.value = object0;
                return;
            }
            try {
                this.value = ObjectHelper.requireNonNull(this.reducer.apply(object1, object0), "The reducer returned a null value");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.s.cancel();
                this.onError(throwable0);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final BiFunction reducer;
    final Flowable source;

    public FlowableReduceMaybe(Flowable flowable0, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable fuseToFlowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamPublisher
    public Publisher source() {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        ReduceSubscriber flowableReduceMaybe$ReduceSubscriber0 = new ReduceSubscriber(maybeObserver0, this.reducer);
        this.source.subscribe(flowableReduceMaybe$ReduceSubscriber0);
    }
}

