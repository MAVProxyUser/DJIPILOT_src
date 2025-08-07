package dji.thirdparty.io.reactivex.processors;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.org.reactivestreams.Processor;

public abstract class FlowableProcessor extends Flowable implements Processor {
    public abstract Throwable getThrowable();

    public abstract boolean hasComplete();

    public abstract boolean hasSubscribers();

    public abstract boolean hasThrowable();

    public final FlowableProcessor toSerialized() {
    }
}

