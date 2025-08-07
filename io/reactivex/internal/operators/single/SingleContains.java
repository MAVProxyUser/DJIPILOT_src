package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;

public final class SingleContains extends Single {
    final class ContainsSingleObserver implements SingleObserver {
        private final SingleObserver downstream;
        final SingleContains nna;

        ContainsSingleObserver(SingleContains singleContains0, SingleObserver singleObserver0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            this.downstream.onSubscribe(disposable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final BiPredicate comparer;
    final SingleSource source;
    final Object value;

    public SingleContains(SingleSource singleSource0, Object object0, BiPredicate biPredicate0) {
        this.source = singleSource0;
        this.value = object0;
        this.comparer = biPredicate0;
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

