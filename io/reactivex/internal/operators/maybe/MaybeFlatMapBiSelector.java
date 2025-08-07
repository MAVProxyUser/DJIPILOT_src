package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeFlatMapBiSelector extends AbstractMaybeWithUpstream {
    static final class FlatMapBiMainObserver implements MaybeObserver, Disposable {
        static final class InnerObserver extends AtomicReference implements MaybeObserver {
            final MaybeObserver downstream;
            final BiFunction resultSelector;
            private static final long serialVersionUID;
            Object value;

            InnerObserver(MaybeObserver maybeObserver0, BiFunction biFunction0) {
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

        final Function mapper;
        final InnerObserver nkV;

        FlatMapBiMainObserver(MaybeObserver maybeObserver0, Function function0, BiFunction biFunction0) {
            this.nkV = new InnerObserver(maybeObserver0, biFunction0);
            this.mapper = function0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
            this.nkV.downstream.onComplete();
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.nkV.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Function mapper;
    final BiFunction resultSelector;

    public MaybeFlatMapBiSelector(MaybeSource maybeSource0, Function function0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlatMapBiMainObserver(maybeObserver0, this.mapper, this.resultSelector));
    }
}

