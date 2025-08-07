package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.observers.LambdaConsumerIntrospection;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCallbackObserver extends AtomicReference implements MaybeObserver, Disposable, LambdaConsumerIntrospection {
    final Action onComplete;
    final Consumer onError;
    final Consumer onSuccess;
    private static final long serialVersionUID;

    public MaybeCallbackObserver(Consumer consumer0, Consumer consumer1, Action action0) {
        this.onSuccess = consumer0;
        this.onError = consumer1;
        this.onComplete = action0;
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.observers.LambdaConsumerIntrospection
    public boolean hasCustomOnError() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    @Override  // io.reactivex.MaybeObserver
    public void onComplete() {
    }

    @Override  // io.reactivex.MaybeObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.MaybeObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.MaybeObserver
    public void onSuccess(Object object0) {
    }
}

