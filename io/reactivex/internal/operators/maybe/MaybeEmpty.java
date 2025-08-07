package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.internal.fuseable.ScalarCallable;

public final class MaybeEmpty extends Maybe implements ScalarCallable {
    public static final MaybeEmpty nkS;

    static {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
        return null;
    }
}

