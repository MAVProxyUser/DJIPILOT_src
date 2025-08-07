package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.functions.Function;

public final class MaybeZipIterable extends Maybe {
    final class SingletonArrayFunc implements Function {
        final MaybeZipIterable nll;

        SingletonArrayFunc(MaybeZipIterable maybeZipIterable0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    final Iterable sources;
    final Function zipper;

    public MaybeZipIterable(Iterable iterable0, Function function0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

