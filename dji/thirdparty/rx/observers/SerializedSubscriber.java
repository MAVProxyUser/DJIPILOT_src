package dji.thirdparty.rx.observers;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;

public class SerializedSubscriber extends Subscriber {
    private final Observer s;

    public SerializedSubscriber(Subscriber subscriber0) {
        this(subscriber0, true);
    }

    public SerializedSubscriber(Subscriber subscriber0, boolean z) {
        super(subscriber0, z);
        this.s = new SerializedObserver(subscriber0);
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
        this.s.onError(throwable0);
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }
}

