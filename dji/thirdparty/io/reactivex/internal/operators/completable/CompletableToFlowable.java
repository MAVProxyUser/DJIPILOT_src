package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class CompletableToFlowable extends Flowable {
    final CompletableSource source;

    public CompletableToFlowable(CompletableSource completableSource0) {
        this.source = completableSource0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

