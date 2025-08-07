package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.internal.disposables.EmptyDisposable;
import dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable;

public final class ObservableEmpty extends Observable implements ScalarCallable {
    public static final Observable INSTANCE;

    static {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable
    public Object call() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        EmptyDisposable.complete(observer0);
    }
}

