package io.reactivex.internal.operators.single;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;

public final class SingleDematerialize extends Maybe {
    static final class DematerializeObserver implements SingleObserver, Disposable {
        final MaybeObserver downstream;
        final Function njA;
        Disposable upstream;

        DematerializeObserver(MaybeObserver maybeObserver0, Function function0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final Function njA;
    final Single nne;

    public SingleDematerialize(Single single0, Function function0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        DematerializeObserver singleDematerialize$DematerializeObserver0 = new DematerializeObserver(maybeObserver0, this.njA);
        this.nne.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleDematerialize$DematerializeObserver0);
    }
}

