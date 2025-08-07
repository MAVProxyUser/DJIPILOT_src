package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

public final class SingleFlatMapIterableFlowable extends Flowable {
    static final class FlatMapIterableObserver extends BasicIntQueueSubscription implements SingleObserver {
        final Subscriber actual;
        volatile boolean cancelled;
        Disposable d;
        volatile Iterator it;
        final Function mapper;
        boolean outputFused;
        final AtomicLong requested;
        private static final long serialVersionUID;

        FlatMapIterableObserver(Subscriber subscriber0, Function function0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        void slowPath(Subscriber subscriber0, Iterator iterator0) {
        }
    }

    final Function mapper;
    final SingleSource source;

    public SingleFlatMapIterableFlowable(SingleSource singleSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

