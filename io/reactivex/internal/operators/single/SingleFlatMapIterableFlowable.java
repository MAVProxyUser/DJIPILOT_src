package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;

public final class SingleFlatMapIterableFlowable extends Flowable {
    static final class FlatMapIterableObserver extends BasicIntQueueSubscription implements SingleObserver {
        volatile boolean cancelled;
        final Subscriber downstream;
        volatile Iterator it;
        final Function mapper;
        boolean outputFused;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Disposable upstream;

        FlatMapIterableObserver(Subscriber subscriber0, Function function0) {
            this.downstream = subscriber0;
            this.mapper = function0;
            this.requested = new AtomicLong();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Iterator iterator0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        void drain() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Function mapper;
    final SingleSource source;

    public SingleFlatMapIterableFlowable(SingleSource singleSource0, Function function0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

