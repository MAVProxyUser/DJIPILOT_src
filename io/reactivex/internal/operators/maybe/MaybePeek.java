package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

public final class MaybePeek extends AbstractMaybeWithUpstream {
    static final class MaybePeekObserver implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final MaybePeek nlg;
        Disposable upstream;

        MaybePeekObserver(MaybeObserver maybeObserver0, MaybePeek maybePeek0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void onAfterTerminate() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            if(this.upstream == DisposableHelper.DISPOSED) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.onErrorInner(throwable0);
        }

        void onErrorInner(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Action niT;
    final Consumer nlb;
    final Consumer nlc;
    final Consumer nld;
    final Action nle;
    final Action nlf;

    public MaybePeek(MaybeSource maybeSource0, Consumer consumer0, Consumer consumer1, Consumer consumer2, Action action0, Action action1, Action action2) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

