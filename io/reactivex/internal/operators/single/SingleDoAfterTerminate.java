package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;

public final class SingleDoAfterTerminate extends Single {
    static final class DoAfterTerminateObserver implements SingleObserver, Disposable {
        final SingleObserver downstream;
        final Action niT;
        Disposable upstream;

        DoAfterTerminateObserver(SingleObserver singleObserver0, Action action0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        private void onAfterTerminate() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
            this.downstream.onSuccess(object0);
            this.onAfterTerminate();
        }
    }

    final Action niT;
    final SingleSource source;

    public SingleDoAfterTerminate(SingleSource singleSource0, Action action0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

