package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import java.util.concurrent.atomic.AtomicLong;

public final class OnSubscribeRange implements OnSubscribe {
    static final class RangeProducer extends AtomicLong implements Producer {
        private final Subscriber childSubscriber;
        private long currentIndex;
        private final int endOfRange;
        private static final long serialVersionUID;

        RangeProducer(Subscriber subscriber0, int v, int v1) {
        }

        void fastpath() {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        void slowpath(long v) {
            long v1 = ((long)this.endOfRange) + 1L;
            Subscriber subscriber0 = this.childSubscriber;
            long v2 = this.currentIndex;
            long v3 = v;
            do {
                long v4 = 0L;
                do {
                label_5:
                    if(v4 != v3 && v2 != v1) {
                        if(subscriber0.isUnsubscribed()) {
                            return;
                        }
                        subscriber0.onNext(Integer.valueOf(((int)v2)));
                        ++v2;
                        ++v4;
                        goto label_5;
                    }
                    if(subscriber0.isUnsubscribed()) {
                        return;
                    }
                    if(v2 == v1) {
                        subscriber0.onCompleted();
                        return;
                    }
                    v3 = this.get();
                }
                while(v3 != v4);
                this.currentIndex = v2;
                v3 = this.addAndGet(-v4);
            }
            while(v3 != 0L);
        }
    }

    private final int endIndex;
    private final int startIndex;

    public OnSubscribeRange(int v, int v1) {
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

