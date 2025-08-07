package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.atomic.AtomicLong;

public final class OnSubscribeFromArray implements OnSubscribe {
    static final class FromArrayProducer extends AtomicLong implements Producer {
        final Object[] array;
        final Subscriber child;
        int index;
        private static final long serialVersionUID;

        public FromArrayProducer(Subscriber subscriber0, Object[] arr_object) {
        }

        void fastPath() {
            Subscriber subscriber0 = this.child;
            Object[] arr_object = this.array;
            for(int v = 0; v < arr_object.length; ++v) {
                Object object0 = arr_object[v];
                if(subscriber0.isUnsubscribed()) {
                    return;
                }
                subscriber0.onNext(object0);
            }
            if(subscriber0.isUnsubscribed()) {
                return;
            }
            subscriber0.onCompleted();
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        void slowPath(long v) {
        }
    }

    final Object[] array;

    public OnSubscribeFromArray(Object[] arr_object) {
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

