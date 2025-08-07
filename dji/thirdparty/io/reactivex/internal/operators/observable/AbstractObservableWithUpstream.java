package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamObservableSource;

abstract class AbstractObservableWithUpstream extends Observable implements HasUpstreamObservableSource {
    protected final ObservableSource source;

    AbstractObservableWithUpstream(ObservableSource observableSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public final ObservableSource source() {
    }
}

