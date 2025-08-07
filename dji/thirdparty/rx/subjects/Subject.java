package dji.thirdparty.rx.subjects;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;

public abstract class Subject extends Observable implements Observer {
    protected Subject(OnSubscribe observable$OnSubscribe0) {
    }

    public abstract boolean hasObservers();

    public final SerializedSubject toSerialized() {
    }
}

