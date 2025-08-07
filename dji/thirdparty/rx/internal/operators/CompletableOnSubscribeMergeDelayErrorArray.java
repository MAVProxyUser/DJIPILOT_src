package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Completable.CompletableOnSubscribe;
import dji.thirdparty.rx.Completable.CompletableSubscriber;
import dji.thirdparty.rx.Completable;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableOnSubscribeMergeDelayErrorArray implements CompletableOnSubscribe {
    final Completable[] sources;

    public CompletableOnSubscribeMergeDelayErrorArray(Completable[] arr_completable) {
        this.sources = arr_completable;
    }

    public void call(CompletableSubscriber completable$CompletableSubscriber0) {

        class dji.thirdparty.rx.internal.operators.CompletableOnSubscribeMergeDelayErrorArray.1 implements CompletableSubscriber {
            final Queue val$q;
            final CompletableSubscriber val$s;
            final CompositeSubscription val$set;
            final AtomicInteger val$wip;

            dji.thirdparty.rx.internal.operators.CompletableOnSubscribeMergeDelayErrorArray.1(CompletableOnSubscribeMergeDelayErrorArray completableOnSubscribeMergeDelayErrorArray0, CompositeSubscription compositeSubscription0, Queue queue0, AtomicInteger atomicInteger0, CompletableSubscriber completable$CompletableSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
                this.val$q.offer(throwable0);
                this.tryTerminate();
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
            }

            void tryTerminate() {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

