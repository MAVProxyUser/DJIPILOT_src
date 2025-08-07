package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

public final class MaybeFlatMapIterableFlowable extends Flowable {
    static final class FlatMapIterableObserver extends BasicIntQueueSubscription implements MaybeObserver {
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
            this.it = null;
        }

        void drain() {
        }

        void fastPath(Subscriber subscriber0, Iterator iterator0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.d, disposable0)) {
                this.d = disposable0;
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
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
    }

    final Function mapper;
    final MaybeSource source;

    public MaybeFlatMapIterableFlowable(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

