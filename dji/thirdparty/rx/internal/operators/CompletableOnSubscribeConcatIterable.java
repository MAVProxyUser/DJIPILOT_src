package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Completable.CompletableOnSubscribe;
import dji.thirdparty.rx.Completable.CompletableSubscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableOnSubscribeConcatIterable implements CompletableOnSubscribe {
    static final class ConcatInnerSubscriber extends AtomicInteger implements CompletableSubscriber {
        final CompletableSubscriber actual;
        int index;
        final SerialSubscription sd;
        private static final long serialVersionUID;
        final Iterator sources;

        public ConcatInnerSubscriber(CompletableSubscriber completable$CompletableSubscriber0, Iterator iterator0) {
            this.actual = completable$CompletableSubscriber0;
            this.sources = iterator0;
            this.sd = new SerialSubscription();
        }

        void next() {
        }

        @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
        public void onCompleted() {
            this.next();
        }

        @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Iterable sources;

    public CompletableOnSubscribeConcatIterable(Iterable iterable0) {
    }

    public void call(CompletableSubscriber completable$CompletableSubscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

