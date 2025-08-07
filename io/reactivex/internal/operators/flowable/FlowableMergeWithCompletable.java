package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableMergeWithCompletable extends AbstractFlowableWithUpstream {
    static final class MergeWithSubscriber extends AtomicInteger implements FlowableSubscriber, Subscription {
        static final class OtherObserver extends AtomicReference implements CompletableObserver {
            final MergeWithSubscriber parent;
            private static final long serialVersionUID;

            OtherObserver(MergeWithSubscriber flowableMergeWithCompletable$MergeWithSubscriber0) {
                this.parent = flowableMergeWithCompletable$MergeWithSubscriber0;
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }
        }

        final Subscriber downstream;
        final AtomicThrowable error;
        volatile boolean mainDone;
        final AtomicReference mainSubscription;
        volatile boolean otherDone;
        final OtherObserver otherObserver;
        final AtomicLong requested;
        private static final long serialVersionUID;

        MergeWithSubscriber(Subscriber subscriber0) {
            this.downstream = subscriber0;
            this.mainSubscription = new AtomicReference();
            this.otherObserver = new OtherObserver(this);
            this.error = new AtomicThrowable();
            this.requested = new AtomicLong();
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
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        void otherComplete() {
        }

        void otherError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            SubscriptionHelper.deferredRequest(this.mainSubscription, this.requested, v);
        }
    }

    final CompletableSource other;

    public FlowableMergeWithCompletable(Flowable flowable0, CompletableSource completableSource0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

