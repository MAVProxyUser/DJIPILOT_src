package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;

public final class SingleDoOnSubscribe extends Single {
    static final class DoOnSubscribeSingleObserver implements SingleObserver {
        final SingleObserver actual;
        boolean done;
        final Consumer onSubscribe;

        DoOnSubscribeSingleObserver(SingleObserver singleObserver0, Consumer consumer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            try {
                this.onSubscribe.accept(disposable0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.done = true;
                disposable0.dispose();
                EmptyDisposable.error(throwable0, this.actual);
                return;
            }
            this.actual.onSubscribe(disposable0);
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final Consumer onSubscribe;
    final SingleSource source;

    public SingleDoOnSubscribe(SingleSource singleSource0, Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

