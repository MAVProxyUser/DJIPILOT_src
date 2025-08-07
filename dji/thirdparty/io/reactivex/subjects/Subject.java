package dji.thirdparty.io.reactivex.subjects;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;

public abstract class Subject extends Observable implements Observer {
    public abstract Throwable getThrowable();

    public abstract boolean hasComplete();

    public abstract boolean hasObservers();

    public abstract boolean hasThrowable();

    public final Subject toSerialized() {
    }
}

