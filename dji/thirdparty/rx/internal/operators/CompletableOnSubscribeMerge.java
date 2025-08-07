package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Completable.CompletableOnSubscribe;
import dji.thirdparty.rx.Completable.CompletableSubscriber;
import dji.thirdparty.rx.Completable;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.plugins.RxJavaPlugins;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class CompletableOnSubscribeMerge implements CompletableOnSubscribe {
    static final class CompletableMergeSubscriber extends Subscriber {
        static final AtomicReferenceFieldUpdater ERRORS;
        static final AtomicIntegerFieldUpdater ONCE;
        final CompletableSubscriber actual;
        final boolean delayErrors;
        volatile boolean done;
        volatile Queue errors;
        final int maxConcurrency;
        volatile int once;
        final CompositeSubscription set;
        final AtomicInteger wip;

        static {
        }

        public CompletableMergeSubscriber(CompletableSubscriber completable$CompletableSubscriber0, int v, boolean z) {
        }

        static void access$000(CompletableMergeSubscriber completableOnSubscribeMerge$CompletableMergeSubscriber0, long v) {
        }

        static void access$100(CompletableMergeSubscriber completableOnSubscribeMerge$CompletableMergeSubscriber0, long v) {
            completableOnSubscribeMerge$CompletableMergeSubscriber0.request(v);
        }

        Queue getOrCreateErrors() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.terminate();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Completable completable0) {
            if(this.done) {
                return;
            }
            this.wip.getAndIncrement();
            completable0.subscribe(new CompletableSubscriber() {
                Subscription d;
                boolean innerDone;

                {
                    CompletableMergeSubscriber.this = completableOnSubscribeMerge$CompletableMergeSubscriber0;
                    super();
                }

                @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                public void onCompleted() {
                }

                @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                public void onError(Throwable throwable0) {
                    if(this.innerDone) {
                        RxJavaPlugins.getInstance().getErrorHandler();
                        return;
                    }
                    this.innerDone = true;
                    CompletableMergeSubscriber.this.set.remove(this.d);
                    CompletableMergeSubscriber.this.getOrCreateErrors().offer(throwable0);
                    CompletableMergeSubscriber.this.terminate();
                    if((CompletableMergeSubscriber.this.delayErrors) && !CompletableMergeSubscriber.this.done) {
                        CompletableMergeSubscriber.access$000(CompletableMergeSubscriber.this, 1L);
                    }
                }

                @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                public void onSubscribe(Subscription subscription0) {
                }
            });
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        void terminate() {
            if(this.wip.decrementAndGet() == 0) {
                Queue queue0 = this.errors;
                if(queue0 != null && !queue0.isEmpty()) {
                    Throwable throwable0 = CompletableOnSubscribeMerge.collectErrors(queue0);
                    if(CompletableMergeSubscriber.ONCE.compareAndSet(this, 0, 1)) {
                        this.actual.onError(throwable0);
                        return;
                    }
                    RxJavaPlugins.getInstance().getErrorHandler();
                    return;
                }
                this.actual.onCompleted();
                return;
            }
            if(!this.delayErrors) {
                Queue queue1 = this.errors;
                if(queue1 != null && !queue1.isEmpty()) {
                    Throwable throwable1 = CompletableOnSubscribeMerge.collectErrors(queue1);
                    if(CompletableMergeSubscriber.ONCE.compareAndSet(this, 0, 1)) {
                        this.actual.onError(throwable1);
                        return;
                    }
                    RxJavaPlugins.getInstance().getErrorHandler();
                }
            }
        }
    }

    final boolean delayErrors;
    final int maxConcurrency;
    final Observable source;

    public CompletableOnSubscribeMerge(Observable observable0, int v, boolean z) {
    }

    public void call(CompletableSubscriber completable$CompletableSubscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    public static Throwable collectErrors(Queue queue0) {
    }
}

