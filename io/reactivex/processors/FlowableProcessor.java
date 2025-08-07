package io.reactivex.processors;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.CheckReturnValue;
import org.reactivestreams.Processor;

public abstract class FlowableProcessor extends Flowable implements FlowableSubscriber, Processor {
    @CheckReturnValue
    public final FlowableProcessor ekB() {
        return (this instanceof SerializedProcessor) ? this : new SerializedProcessor(this);
    }

    public abstract Throwable getThrowable();

    public abstract boolean hasComplete();

    public abstract boolean hasSubscribers();

    public abstract boolean hasThrowable();
}

