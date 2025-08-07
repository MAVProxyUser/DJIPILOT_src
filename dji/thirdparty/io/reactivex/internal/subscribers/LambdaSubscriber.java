package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class LambdaSubscriber extends AtomicReference implements Disposable, Subscriber, Subscription {
    final Action onComplete;
    final Consumer onError;
    final Consumer onNext;
    final Consumer onSubscribe;
    private static final long serialVersionUID;

    public LambdaSubscriber(Consumer consumer0, Consumer consumer1, Action action0, Consumer consumer2) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
        this.cancel();
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
        if(this.get() != SubscriptionHelper.CANCELLED) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            try {
                this.onComplete.run();
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                RxJavaPlugins.onError(throwable0);
            }
            return;
        }
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }
}

