package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSwitchIfEmpty extends AbstractMaybeWithUpstream {
    static final class SwitchIfEmptyMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class OtherMaybeObserver implements MaybeObserver {
            final MaybeObserver downstream;
            final AtomicReference parent;

            OtherMaybeObserver(MaybeObserver maybeObserver0, AtomicReference atomicReference0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this.parent, disposable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
                this.downstream.onSuccess(object0);
            }
        }

        final MaybeObserver downstream;
        final MaybeSource other;
        private static final long serialVersionUID;

        SwitchIfEmptyMaybeObserver(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final MaybeSource other;

    public MaybeSwitchIfEmpty(MaybeSource maybeSource0, MaybeSource maybeSource1) {
        super(maybeSource0);
        this.other = maybeSource1;
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

