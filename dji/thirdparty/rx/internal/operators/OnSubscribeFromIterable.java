package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

public final class OnSubscribeFromIterable implements OnSubscribe {
    static final class IterableProducer extends AtomicLong implements Producer {
        private final Iterator it;
        private final Subscriber o;
        private static final long serialVersionUID;

        IterableProducer(Subscriber subscriber0, Iterator iterator0) {
        }

        void fastpath() {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        void slowpath(long v) {
        }
    }

    final Iterable is;

    public OnSubscribeFromIterable(Iterable iterable0) {
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

