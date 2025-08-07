package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import java.util.NoSuchElementException;

public final class MaybeToSingle extends Single implements HasUpstreamMaybeSource {
    static final class ToSingleMaybeSubscriber implements MaybeObserver, Disposable {
        final SingleObserver actual;
        Disposable d;
        final Object defaultValue;

        ToSingleMaybeSubscriber(SingleObserver singleObserver0, Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
            this.d = DisposableHelper.DISPOSED;
            Object object0 = this.defaultValue;
            if(object0 != null) {
                this.actual.onSuccess(object0);
                return;
            }
            NoSuchElementException noSuchElementException0 = new NoSuchElementException("The MaybeSource is empty");
            this.actual.onError(noSuchElementException0);
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Object defaultValue;
    final MaybeSource source;

    public MaybeToSingle(MaybeSource maybeSource0, Object object0) {
        this.source = maybeSource0;
        this.defaultValue = object0;
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamMaybeSource
    public MaybeSource source() {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        ToSingleMaybeSubscriber maybeToSingle$ToSingleMaybeSubscriber0 = new ToSingleMaybeSubscriber(singleObserver0, this.defaultValue);
        this.source.subscribe(maybeToSingle$ToSingleMaybeSubscriber0);
    }
}

