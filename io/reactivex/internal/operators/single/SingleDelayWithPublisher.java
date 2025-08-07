package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ResumeSingleObserver;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class SingleDelayWithPublisher extends Single {
    static final class OtherSubscriber extends AtomicReference implements FlowableSubscriber, Disposable {
        boolean done;
        final SingleObserver downstream;
        private static final long serialVersionUID;
        final SingleSource source;
        Subscription upstream;

        OtherSubscriber(SingleObserver singleObserver0, SingleSource singleSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.cancel();
            DisposableHelper.dispose(this);
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            ResumeSingleObserver resumeSingleObserver0 = new ResumeSingleObserver(this, this.downstream);
            this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resumeSingleObserver0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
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

    final Publisher other;
    final SingleSource source;

    public SingleDelayWithPublisher(SingleSource singleSource0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        OtherSubscriber singleDelayWithPublisher$OtherSubscriber0 = new OtherSubscriber(singleObserver0, this.source);
        this.other.subscribe(singleDelayWithPublisher$OtherSubscriber0);
    }
}

