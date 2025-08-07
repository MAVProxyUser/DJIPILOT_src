package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableOnBackpressureLatest extends AbstractFlowableWithUpstream {
    static final class BackpressureLatestSubscriber extends AtomicInteger implements Subscriber, Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        final AtomicReference current;
        volatile boolean done;
        Throwable error;
        final AtomicLong requested;
        Subscription s;
        private static final long serialVersionUID;

        BackpressureLatestSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, AtomicReference atomicReference0) {
        }

        void drain() {
            boolean z;
            if(this.getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber0 = this.actual;
            AtomicLong atomicLong0 = this.requested;
            AtomicReference atomicReference0 = this.current;
            int v = 1;
            do {
                long v1;
                for(v1 = 0L; true; ++v1) {
                    z = false;
                    if(v1 == atomicLong0.get()) {
                        break;
                    }
                    boolean z1 = this.done;
                    Object object0 = atomicReference0.getAndSet(null);
                    boolean z2 = object0 == null;
                    if(this.checkTerminated(z1, z2, subscriber0, atomicReference0)) {
                        return;
                    }
                    if(z2) {
                        break;
                    }
                    subscriber0.onNext(object0);
                }
                if(v1 == atomicLong0.get()) {
                    boolean z3 = this.done;
                    if(atomicReference0.get() == null) {
                        z = true;
                    }
                    if(this.checkTerminated(z3, z, subscriber0, atomicReference0)) {
                        return;
                    }
                }
                if(v1 != 0L) {
                    BackpressureHelper.produced(atomicLong0, v1);
                }
                v = this.addAndGet(-v);
            }
            while(v != 0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.error = throwable0;
            this.done = true;
            this.drain();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    public FlowableOnBackpressureLatest(Publisher publisher0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

