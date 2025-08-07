package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class CallbackCompletableObserver extends AtomicReference implements CompletableObserver, Disposable, Consumer, LambdaConsumerIntrospection {
    final Action onComplete;
    final Consumer onError;
    private static final long serialVersionUID;

    public CallbackCompletableObserver(Action action0) {
    }

    public CallbackCompletableObserver(Consumer consumer0, Action action0) {
        this.onError = consumer0;
        this.onComplete = action0;
    }

    @Override  // io.reactivex.functions.Consumer
    public void accept(Object object0) throws Exception {
    }

    public void accept(Throwable throwable0) {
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

    @Override  // io.reactivex.CompletableObserver
    public void onComplete() {
    }

    @Override  // io.reactivex.CompletableObserver
    public void onError(Throwable throwable0) {
        try {
            this.onError.accept(throwable0);
        }
        catch(Throwable throwable1) {
            Exceptions.throwIfFatal(throwable1);
            RxJavaPlugins.onError(throwable1);
        }
        this.lazySet(DisposableHelper.DISPOSED);
    }

    @Override  // io.reactivex.CompletableObserver
    public void onSubscribe(Disposable disposable0) {
    }
}

