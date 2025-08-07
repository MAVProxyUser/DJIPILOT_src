package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Predicate;

public final class MaybeFilter extends AbstractMaybeWithUpstream {
    static final class FilterMaybeObserver implements MaybeObserver, Disposable {
        final MaybeObserver actual;
        Disposable d;
        final Predicate predicate;

        FilterMaybeObserver(MaybeObserver maybeObserver0, Predicate predicate0) {
            this.actual = maybeObserver0;
            this.predicate = predicate0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Predicate predicate;

    public MaybeFilter(MaybeSource maybeSource0, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        this.source.subscribe(new FilterMaybeObserver(maybeObserver0, this.predicate));
    }
}

