package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTakeUntilMaybe extends AbstractMaybeWithUpstream {
    static final class TakeUntilMainMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class TakeUntilOtherMaybeObserver extends AtomicReference implements MaybeObserver {
            final TakeUntilMainMaybeObserver parent;
            private static final long serialVersionUID;

            TakeUntilOtherMaybeObserver(TakeUntilMainMaybeObserver maybeTakeUntilMaybe$TakeUntilMainMaybeObserver0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onComplete() {
                this.parent.otherComplete();
            }

            @Override  // io.reactivex.MaybeObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSubscribe(Disposable disposable0) {
                DisposableHelper.setOnce(this, disposable0);
            }

            @Override  // io.reactivex.MaybeObserver
            public void onSuccess(Object object0) {
            }
        }

        final MaybeObserver downstream;
        final TakeUntilOtherMaybeObserver other;
        private static final long serialVersionUID;

        TakeUntilMainMaybeObserver(MaybeObserver maybeObserver0) {
            this.downstream = maybeObserver0;
            this.other = new TakeUntilOtherMaybeObserver(this);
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

        void otherComplete() {
        }

        void otherError(Throwable throwable0) {
        }
    }

    final MaybeSource other;

    public MaybeTakeUntilMaybe(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        TakeUntilMainMaybeObserver maybeTakeUntilMaybe$TakeUntilMainMaybeObserver0 = new TakeUntilMainMaybeObserver(maybeObserver0);
        maybeObserver0.onSubscribe(maybeTakeUntilMaybe$TakeUntilMainMaybeObserver0);
        this.other.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeTakeUntilMaybe$TakeUntilMainMaybeObserver0.other);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeTakeUntilMaybe$TakeUntilMainMaybeObserver0);
    }
}

