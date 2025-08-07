package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Completable.CompletableOnSubscribe;
import dji.thirdparty.rx.Completable.CompletableSubscriber;
import dji.thirdparty.rx.Completable;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableOnSubscribeConcatArray implements CompletableOnSubscribe {
    static final class ConcatInnerSubscriber extends AtomicInteger implements CompletableSubscriber {
        final CompletableSubscriber actual;
        int index;
        final SerialSubscription sd;
        private static final long serialVersionUID;
        final Completable[] sources;

        public ConcatInnerSubscriber(CompletableSubscriber completable$CompletableSubscriber0, Completable[] arr_completable) {
        }

        void next() {
        }

        @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Completable[] sources;

    public CompletableOnSubscribeConcatArray(Completable[] arr_completable) {
    }

    public void call(CompletableSubscriber completable$CompletableSubscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

