package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.functions.Function;

public final class MaybeZipIterable extends Maybe {
    final Iterable sources;
    final Function zipper;

    public MaybeZipIterable(Iterable iterable0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeZipIterable.1 implements Function {
            dji.thirdparty.io.reactivex.internal.operators.maybe.MaybeZipIterable.1(MaybeZipIterable maybeZipIterable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }
}

