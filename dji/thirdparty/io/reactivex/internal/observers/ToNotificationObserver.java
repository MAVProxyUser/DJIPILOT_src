package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Notification;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;

public final class ToNotificationObserver implements Observer {
    final Consumer consumer;
    Disposable s;

    public ToNotificationObserver(Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
        if(object0 == null) {
            this.s.dispose();
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        try {
            Notification notification0 = Notification.createOnNext(object0);
            this.consumer.accept(notification0);
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            this.s.dispose();
            this.onError(throwable0);
        }
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
        if(DisposableHelper.validate(this.s, disposable0)) {
            this.s = disposable0;
        }
    }
}

