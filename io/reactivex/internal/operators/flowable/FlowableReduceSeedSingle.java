package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class FlowableReduceSeedSingle extends Single {
    static final class ReduceSeedObserver implements FlowableSubscriber, Disposable {
        final SingleObserver downstream;
        final BiFunction reducer;
        Subscription upstream;
        Object value;

        ReduceSeedObserver(SingleObserver singleObserver0, BiFunction biFunction0, Object object0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            Object object1 = this.value;
            if(object1 != null) {
                try {
                    this.value = ObjectHelper.requireNonNull(this.reducer.apply(object1, object0), "The reducer returned a null value");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.upstream.cancel();
                    this.onError(throwable0);
                }
                return;
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.upstream, subscription0)) {
                this.upstream = subscription0;
                this.downstream.onSubscribe(this);
                subscription0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }
    }

    final Object nka;
    final BiFunction reducer;
    final Publisher source;

    public FlowableReduceSeedSingle(Publisher publisher0, Object object0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        ReduceSeedObserver flowableReduceSeedSingle$ReduceSeedObserver0 = new ReduceSeedObserver(singleObserver0, this.reducer, this.nka);
        this.source.subscribe(flowableReduceSeedSingle$ReduceSeedObserver0);
    }
}

