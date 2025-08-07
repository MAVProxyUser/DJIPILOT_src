package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable;

public final class MaybeJust extends Maybe implements ScalarCallable {
    final Object value;

    public MaybeJust(Object object0) {
        this.value = object0;
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
        return this.value;
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

