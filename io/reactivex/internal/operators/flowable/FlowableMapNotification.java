package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

public final class FlowableMapNotification extends AbstractFlowableWithUpstream {
    static final class MapNotificationSubscriber extends SinglePostCompleteSubscriber {
        final Callable onCompleteSupplier;
        final Function onErrorMapper;
        final Function onNextMapper;
        private static final long serialVersionUID;

        MapNotificationSubscriber(Subscriber subscriber0, Function function0, Function function1, Callable callable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    final Callable onCompleteSupplier;
    final Function onErrorMapper;
    final Function onNextMapper;

    public FlowableMapNotification(Flowable flowable0, Function function0, Function function1, Callable callable0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

