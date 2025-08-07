package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.concurrent.atomic.AtomicInteger;

public final class SingleDoFinally extends Single {
    static final class DoFinallyObserver extends AtomicInteger implements SingleObserver, Disposable {
        final SingleObserver downstream;
        final Action onFinally;
        private static final long serialVersionUID;
        Disposable upstream;

        DoFinallyObserver(SingleObserver singleObserver0, Action action0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void eiP() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final Action onFinally;
    final SingleSource source;

    public SingleDoFinally(SingleSource singleSource0, Action action0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        DoFinallyObserver singleDoFinally$DoFinallyObserver0 = new DoFinallyObserver(singleObserver0, this.onFinally);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleDoFinally$DoFinallyObserver0);
    }
}

