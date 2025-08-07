package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.disposables.Disposables;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

public final class MaybeFromAction extends Maybe implements Callable {
    final Action action;

    public MaybeFromAction(Action action0) {
    }

    @Override
    public Object call() throws Exception {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        Disposable disposable0 = Disposables.empty();
        maybeObserver0.onSubscribe(disposable0);
        if(!disposable0.isDisposed()) {
            try {
                this.action.run();
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                if(!disposable0.isDisposed()) {
                    maybeObserver0.onError(throwable0);
                    return;
                }
                RxJavaPlugins.onError(throwable0);
                return;
            }
            if(!disposable0.isDisposed()) {
                maybeObserver0.onComplete();
                return;
            }
        }
    }
}

