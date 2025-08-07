package dji.thirdparty.io.reactivex.internal.fuseable;

import dji.thirdparty.org.reactivestreams.Subscriber;

public interface ConditionalSubscriber extends Subscriber {
    boolean tryOnNext(Object arg1);
}

