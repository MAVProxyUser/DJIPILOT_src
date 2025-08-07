package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;

public final class MaybeFlatMapIterableFlowable extends Flowable {
    static final class FlatMapIterableObserver extends BasicIntQueueSubscription implements MaybeObserver {
        volatile boolean cancelled;
        final Subscriber downstream;
        volatile Iterator it;
        final Function mapper;
        boolean outputFused;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Disposable upstream;

        FlatMapIterableObserver(Subscriber subscriber0, Function function0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Iterator iterator0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.it = null;
        }

        void drain() {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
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
    final MaybeSource source;

    public MaybeFlatMapIterableFlowable(MaybeSource maybeSource0, Function function0) {
        this.source = maybeSource0;
        this.mapper = function0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

