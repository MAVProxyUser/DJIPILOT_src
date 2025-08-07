package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Completable.CompletableOnSubscribe;
import dji.thirdparty.rx.Completable.CompletableSubscriber;
import dji.thirdparty.rx.Completable;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableOnSubscribeMergeArray implements CompletableOnSubscribe {
    final Completable[] sources;

    public CompletableOnSubscribeMergeArray(Completable[] arr_completable) {
        this.sources = arr_completable;
    }

    public void call(CompletableSubscriber completable$CompletableSubscriber0) {

        class dji.thirdparty.rx.internal.operators.CompletableOnSubscribeMergeArray.1 implements CompletableSubscriber {
            final AtomicBoolean val$once;
            final CompletableSubscriber val$s;
            final CompositeSubscription val$set;
            final AtomicInteger val$wip;

            dji.thirdparty.rx.internal.operators.CompletableOnSubscribeMergeArray.1(CompletableOnSubscribeMergeArray completableOnSubscribeMergeArray0, CompositeSubscription compositeSubscription0, AtomicBoolean atomicBoolean0, CompletableSubscriber completable$CompletableSubscriber0, AtomicInteger atomicInteger0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
            public void onSubscribe(Subscription subscription0) {
                this.val$set.add(subscription0);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((CompletableSubscriber)object0));
    }
}

