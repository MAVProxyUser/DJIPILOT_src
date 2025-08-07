package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Completable.CompletableOnSubscribe;
import dji.thirdparty.rx.Completable.CompletableSubscriber;
import dji.thirdparty.rx.Completable;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CompletableOnSubscribeTimeout implements CompletableOnSubscribe {
    final Completable other;
    final Scheduler scheduler;
    final Completable source;
    final long timeout;
    final TimeUnit unit;

    public CompletableOnSubscribeTimeout(Completable completable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, Completable completable1) {
    }

    public void call(CompletableSubscriber completable$CompletableSubscriber0) {
        CompositeSubscription compositeSubscription0 = new CompositeSubscription();
        completable$CompletableSubscriber0.onSubscribe(compositeSubscription0);
        AtomicBoolean atomicBoolean0 = new AtomicBoolean();
        Worker scheduler$Worker0 = this.scheduler.createWorker();
        compositeSubscription0.add(scheduler$Worker0);
        scheduler$Worker0.schedule(new Action0(atomicBoolean0, compositeSubscription0, completable$CompletableSubscriber0) {
            final AtomicBoolean val$once;
            final CompletableSubscriber val$s;
            final CompositeSubscription val$set;

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {

                class dji.thirdparty.rx.internal.operators.CompletableOnSubscribeTimeout.1.1 implements CompletableSubscriber {
                    dji.thirdparty.rx.internal.operators.CompletableOnSubscribeTimeout.1.1(dji.thirdparty.rx.internal.operators.CompletableOnSubscribeTimeout.1 completableOnSubscribeTimeout$10) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                        dji.thirdparty.rx.internal.operators.CompletableOnSubscribeTimeout.1.this.val$set.unsubscribe();
                        dji.thirdparty.rx.internal.operators.CompletableOnSubscribeTimeout.1.this.val$s.onCompleted();
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                    }
                }

            }
        }, this.timeout, this.unit);
        dji.thirdparty.rx.internal.operators.CompletableOnSubscribeTimeout.2 completableOnSubscribeTimeout$20 = new CompletableSubscriber(compositeSubscription0, atomicBoolean0, completable$CompletableSubscriber0) {
            final AtomicBoolean val$once;
            final CompletableSubscriber val$s;
            final CompositeSubscription val$set;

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
        };
        this.source.subscribe(completableOnSubscribeTimeout$20);
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

