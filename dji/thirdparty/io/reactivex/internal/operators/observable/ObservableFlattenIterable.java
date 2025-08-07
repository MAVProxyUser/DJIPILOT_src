package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;

public final class ObservableFlattenIterable extends AbstractObservableWithUpstream {
    static final class FlattenIterableObserver implements Observer, Disposable {
        final Observer actual;
        Disposable d;
        final Function mapper;

        FlattenIterableObserver(Observer observer0, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.d.dispose();
            this.d = DisposableHelper.DISPOSED;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            Object object2;
            Iterator iterator0;
            if(this.d == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                iterator0 = ((Iterable)this.mapper.apply(object0)).iterator();
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.d.dispose();
                this.onError(throwable0);
                return;
            }
            Observer observer0 = this.actual;
            try {
                while(true) {
                label_10:
                    boolean z = iterator0.hasNext();
                    break;
                }
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                this.d.dispose();
                this.onError(throwable1);
                return;
            }
            if(z) {
                try {
                    Object object1 = iterator0.next();
                    object2 = ObjectHelper.requireNonNull(object1, "The iterator returned a null value");
                }
                catch(Throwable throwable2) {
                    Exceptions.throwIfFatal(throwable2);
                    this.d.dispose();
                    this.onError(throwable2);
                    return;
                }
                observer0.onNext(object2);
                goto label_10;
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.d, disposable0)) {
                this.d = disposable0;
                this.actual.onSubscribe(this);
            }
        }
    }

    final Function mapper;

    public ObservableFlattenIterable(ObservableSource observableSource0, Function function0) {
        super(observableSource0);
        this.mapper = function0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

