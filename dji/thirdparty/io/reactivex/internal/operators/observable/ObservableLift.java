package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableOperator;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;

public final class ObservableLift extends AbstractObservableWithUpstream {
    final ObservableOperator operator;

    public ObservableLift(ObservableSource observableSource0, ObservableOperator observableOperator0) {
        super(observableSource0);
        this.operator = observableOperator0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

