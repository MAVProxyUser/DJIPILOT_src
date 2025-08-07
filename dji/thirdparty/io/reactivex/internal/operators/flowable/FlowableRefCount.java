package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.flowables.ConnectableFlowable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

public final class FlowableRefCount extends AbstractFlowableWithUpstream {
    final class ConnectionSubscriber extends AtomicReference implements Subscriber, Subscription {
        final CompositeDisposable currentBase;
        final AtomicLong requested;
        final Disposable resource;
        private static final long serialVersionUID;
        final Subscriber subscriber;

        ConnectionSubscriber(FlowableRefCount flowableRefCount0, Subscriber subscriber0, CompositeDisposable compositeDisposable0, Disposable disposable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void cleanup() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, subscription0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    volatile CompositeDisposable baseDisposable;
    final ReentrantLock lock;
    final ConnectableFlowable source;
    final AtomicInteger subscriptionCount;

    public FlowableRefCount(ConnectableFlowable connectableFlowable0) {
    }

    private Disposable disconnect(CompositeDisposable compositeDisposable0) {

        class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRefCount.2 implements Runnable {
            final CompositeDisposable val$current;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRefCount.2(FlowableRefCount flowableRefCount0, CompositeDisposable compositeDisposable0) {
            }

            @Override
            public void run() {
                FlowableRefCount.this.lock.lock();
                try {
                    if(FlowableRefCount.this.baseDisposable == this.val$current && FlowableRefCount.this.subscriptionCount.decrementAndGet() == 0) {
                        FlowableRefCount.this.baseDisposable.dispose();
                        FlowableRefCount.this.baseDisposable = new CompositeDisposable();
                    }
                }
                catch(Throwable throwable0) {
                    FlowableRefCount.this.lock.unlock();
                    throw throwable0;
                }
                FlowableRefCount.this.lock.unlock();
            }
        }

    }

    void doSubscribe(Subscriber subscriber0, CompositeDisposable compositeDisposable0) {
    }

    private Consumer onSubscribe(Subscriber subscriber0, AtomicBoolean atomicBoolean0) {

        class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRefCount.1 implements Consumer {
            final Subscriber val$subscriber;
            final AtomicBoolean val$writeLocked;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableRefCount.1(FlowableRefCount flowableRefCount0, Subscriber subscriber0, AtomicBoolean atomicBoolean0) {
            }

            public void accept(Disposable disposable0) {
                try {
                    FlowableRefCount.this.baseDisposable.add(disposable0);
                    FlowableRefCount.this.doSubscribe(this.val$subscriber, FlowableRefCount.this.baseDisposable);
                }
                catch(Throwable throwable0) {
                    FlowableRefCount.this.lock.unlock();
                    this.val$writeLocked.set(false);
                    throw throwable0;
                }
                FlowableRefCount.this.lock.unlock();
                this.val$writeLocked.set(false);
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

