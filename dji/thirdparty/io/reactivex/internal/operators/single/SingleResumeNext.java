package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.CompositeException;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.observers.ResumeSingleObserver;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleResumeNext extends Single {
    static final class ResumeMainSingleObserver extends AtomicReference implements SingleObserver, Disposable {
        final SingleObserver actual;
        final Function nextFunction;
        private static final long serialVersionUID;

        ResumeMainSingleObserver(SingleObserver singleObserver0, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            SingleSource singleSource0;
            try {
                singleSource0 = (SingleSource)ObjectHelper.requireNonNull(this.nextFunction.apply(throwable0), "The nextFunction returned a null SingleSource.");
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                this.actual.onError(compositeException0);
                return;
            }
            singleSource0.subscribe(new ResumeSingleObserver(this, this.actual));
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final Function nextFunction;
    final SingleSource source;

    public SingleResumeNext(SingleSource singleSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

