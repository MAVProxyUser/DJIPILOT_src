package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeSwitchIfEmptySingle extends Single implements HasUpstreamMaybeSource {
    static final class SwitchIfEmptyMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class OtherSingleObserver implements SingleObserver {
            final SingleObserver downstream;
            final AtomicReference parent;

            OtherSingleObserver(SingleObserver singleObserver0, AtomicReference atomicReference0) {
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

        final SingleObserver downstream;
        final SingleSource other;
        private static final long serialVersionUID;

        SwitchIfEmptyMaybeObserver(SingleObserver singleObserver0, SingleSource singleSource0) {
            this.downstream = singleObserver0;
            this.other = singleSource0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
            Disposable disposable0 = (Disposable)this.get();
            if(disposable0 != DisposableHelper.DISPOSED && (this.compareAndSet(disposable0, null))) {
                OtherSingleObserver maybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver$OtherSingleObserver0 = new OtherSingleObserver(this.downstream, this);
                this.other.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver$OtherSingleObserver0);
            }
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            this.downstream.onSuccess(object0);
        }
    }

    final SingleSource other;
    final MaybeSource source;

    public MaybeSwitchIfEmptySingle(MaybeSource maybeSource0, SingleSource singleSource0) {
        this.source = maybeSource0;
        this.other = singleSource0;
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public MaybeSource eiL() {
        return this.source;
    }
}

