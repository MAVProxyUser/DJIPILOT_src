package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;

abstract class AbstractObservableWithUpstream extends Observable implements HasUpstreamObservableSource {
    protected final ObservableSource source;

    AbstractObservableWithUpstream(ObservableSource observableSource0) {
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public final ObservableSource eiM() {
    }
}

