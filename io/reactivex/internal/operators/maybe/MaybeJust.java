package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.fuseable.ScalarCallable;

public final class MaybeJust extends Maybe implements ScalarCallable {
    final Object value;

    public MaybeJust(Object object0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        maybeObserver0.onSubscribe(Disposables.eix());
        maybeObserver0.onSuccess(this.value);
    }

    @Override  // io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
    }
}

