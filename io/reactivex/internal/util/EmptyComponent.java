package io.reactivex.internal.util;

import io.reactivex.CompletableObserver;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class EmptyComponent extends Enum implements CompletableObserver, FlowableSubscriber, MaybeObserver, Observer, SingleObserver, Disposable, Subscription {
    public static final enum EmptyComponent INSTANCE;
    private static final EmptyComponent[] noB;

    static {
    }

    private EmptyComponent(String s, int v) {
        super(s, v);
    }

    public static Observer asObserver() {
    }

    public static Subscriber asSubscriber() {
    }

    @Override  // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.Observer, org.reactivestreams.Subscriber
    public void onComplete() {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.Observer, io.reactivex.SingleObserver, org.reactivestreams.Subscriber
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer, org.reactivestreams.Subscriber
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.Observer, io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
        disposable0.dispose();
    }

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }

    @Override  // org.reactivestreams.Subscription
    public void request(long v) {
    }

    public static EmptyComponent valueOf(String s) {
    }

    public static EmptyComponent[] values() {
    }
}

