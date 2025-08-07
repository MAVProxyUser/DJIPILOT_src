package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class FlowableReduceMaybe extends Maybe implements FuseToFlowable, HasUpstreamPublisher {
    static final class ReduceSubscriber implements FlowableSubscriber, Disposable {
        boolean done;
        final MaybeObserver downstream;
        final BiFunction reducer;
        Subscription upstream;
        Object value;

        ReduceSubscriber(MaybeObserver maybeObserver0, BiFunction biFunction0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.cancel();
            this.done = true;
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
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Flowable nja;
    final BiFunction reducer;

    public FlowableReduceMaybe(Flowable flowable0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable eiH() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new FlowableReduce(this.nja, this.reducer));
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamPublisher
    public Publisher eiN() {
        return this.nja;
    }
}

