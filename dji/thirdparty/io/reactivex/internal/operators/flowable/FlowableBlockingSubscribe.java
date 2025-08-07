package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.functions.Functions;
import dji.thirdparty.io.reactivex.internal.subscribers.LambdaSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;

public final class FlowableBlockingSubscribe {
    private FlowableBlockingSubscribe() {
        throw new IllegalStateException("No instances!");
    }

    public static void subscribe(Publisher publisher0) {
    }

    public static void subscribe(Publisher publisher0, Consumer consumer0, Consumer consumer1, Action action0) {
        FlowableBlockingSubscribe.subscribe(publisher0, new LambdaSubscriber(consumer0, consumer1, action0, Functions.REQUEST_MAX));
    }

    public static void subscribe(Publisher publisher0, Subscriber subscriber0) {
    }
}

