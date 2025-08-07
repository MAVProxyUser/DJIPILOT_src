package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Maybe;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Predicate;

public final class MaybeFilterSingle extends Maybe {
    static final class FilterMaybeObserver implements SingleObserver, Disposable {
        final MaybeObserver actual;
        Disposable d;
        final Predicate predicate;

        FilterMaybeObserver(MaybeObserver maybeObserver0, Predicate predicate0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final Predicate predicate;
    final SingleSource source;

    public MaybeFilterSingle(SingleSource singleSource0, Predicate predicate0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        FilterMaybeObserver maybeFilterSingle$FilterMaybeObserver0 = new FilterMaybeObserver(maybeObserver0, this.predicate);
        this.source.subscribe(maybeFilterSingle$FilterMaybeObserver0);
    }
}

