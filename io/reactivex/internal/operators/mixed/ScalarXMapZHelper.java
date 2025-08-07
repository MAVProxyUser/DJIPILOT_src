package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.Observer;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

final class ScalarXMapZHelper {
    private ScalarXMapZHelper() {
        throw new IllegalStateException("No instances!");
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function function0, Observer observer0) {
        if((object0 instanceof Callable)) {
            Callable callable0 = (Callable)object0;
            SingleSource singleSource0 = null;
            try {
                Object object1 = callable0.call();
                if(object1 != null) {
                    singleSource0 = (SingleSource)ObjectHelper.requireNonNull(function0.apply(object1), "The mapper returned a null SingleSource");
                }
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                EmptyDisposable.error(throwable0, observer0);
                return true;
            }
            if(singleSource0 == null) {
                EmptyDisposable.complete(observer0);
                return true;
            }
            singleSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleToObservable.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(observer0));
            return true;
        }
        return false;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function function0, CompletableObserver completableObserver0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Function function0, Observer observer0) {
    }
}

