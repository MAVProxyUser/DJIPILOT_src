package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import java.util.concurrent.Callable;

public final class MaybeFromRunnable extends Maybe implements Callable {
    final Runnable runnable;

    public MaybeFromRunnable(Runnable runnable0) {
    }

    @Override
    public Object call() throws Exception {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

