package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;

public final class FlowableMapNotification extends AbstractFlowableWithUpstream {
    static final class MapNotificationSubscriber extends SinglePostCompleteSubscriber {
        final Callable onCompleteSupplier;
        final Function onErrorMapper;
        final Function onNextMapper;
        private static final long serialVersionUID;

        MapNotificationSubscriber(Subscriber subscriber0, Function function0, Function function1, Callable callable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            Object object0;
            try {
                object0 = ObjectHelper.requireNonNull(this.onCompleteSupplier.call(), "The onComplete publisher returned is null");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.actual.onError(throwable0);
                return;
            }
            this.complete(object0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            Object object0;
            try {
                object0 = ObjectHelper.requireNonNull(this.onErrorMapper.apply(throwable0), "The onError publisher returned is null");
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                this.actual.onError(throwable1);
                return;
            }
            this.complete(object0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    final Callable onCompleteSupplier;
    final Function onErrorMapper;
    final Function onNextMapper;

    public FlowableMapNotification(Publisher publisher0, Function function0, Function function1, Callable callable0) {
        super(publisher0);
        this.onNextMapper = function0;
        this.onErrorMapper = function1;
        this.onCompleteSupplier = callable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

