package dji.thirdparty.rx.observers;

import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;

public class SafeSubscriber extends Subscriber {
    private final Subscriber actual;
    boolean done;

    public SafeSubscriber(Subscriber subscriber0) {
    }

    protected void _onError(Throwable throwable0) {
    }

    public Subscriber getActual() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
        Exceptions.throwIfFatal(throwable0);
        if(!this.done) {
            this.done = true;
            this._onError(throwable0);
        }
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }
}

