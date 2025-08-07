package dji.thirdparty.io.reactivex.internal.util;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EmptyComponent extends Enum implements CompletableObserver, MaybeObserver, Observer, SingleObserver, Disposable, Subscriber, Subscription {
    private static final EmptyComponent[] $VALUES;
    public static final enum EmptyComponent INSTANCE;

    static {
        EmptyComponent.INSTANCE = new EmptyComponent("INSTANCE", 0);
        EmptyComponent.$VALUES = new EmptyComponent[]{EmptyComponent.INSTANCE};
    }

    private EmptyComponent(String s, int v) {
    }

    public static Observer asObserver() {
        return EmptyComponent.INSTANCE;
    }

    public static Subscriber asSubscriber() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return true;
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.Observer, dji.thirdparty.org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.Observer, dji.thirdparty.io.reactivex.SingleObserver, dji.thirdparty.org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer, dji.thirdparty.org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.Observer, dji.thirdparty.io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public void request(long v) {
    }

    public static EmptyComponent valueOf(String s) {
    }

    public static EmptyComponent[] values() {
    }
}

