package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;

public final class SingleZipIterable extends Single {
    final class SingletonArrayFunc implements Function {
        final SingleZipIterable nnx;

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return ObjectHelper.requireNonNull(SingleZipIterable.this.zipper.apply(new Object[]{object0}), "The zipper returned a null value");
        }
    }

    final Iterable sources;
    final Function zipper;

    public SingleZipIterable(Iterable iterable0, Function function0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

