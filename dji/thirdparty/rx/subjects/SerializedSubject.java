package dji.thirdparty.rx.subjects;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.observers.SerializedObserver;

public class SerializedSubject extends Subject {
    private final Subject actual;
    private final SerializedObserver observer;

    public SerializedSubject(Subject subject0) {

        class dji.thirdparty.rx.subjects.SerializedSubject.1 implements OnSubscribe {
            final Subject val$actual;

            dji.thirdparty.rx.subjects.SerializedSubject.1(Subject subject0) {
            }

            public void call(Subscriber subscriber0) {
                this.val$actual.unsafeSubscribe(subscriber0);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.subjects.Subject
    public boolean hasObservers() {
        return this.actual.hasObservers();
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }
}

