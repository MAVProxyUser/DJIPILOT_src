package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class SingleTimeout extends Single {
    final SingleSource other;
    final Scheduler scheduler;
    final SingleSource source;
    final long timeout;
    final TimeUnit unit;

    public SingleTimeout(SingleSource singleSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, SingleSource singleSource1) {
        this.source = singleSource0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
        this.other = singleSource1;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {

        class dji.thirdparty.io.reactivex.internal.operators.single.SingleTimeout.1 implements Runnable {
            final AtomicBoolean val$once;
            final SingleObserver val$s;
            final CompositeDisposable val$set;

            dji.thirdparty.io.reactivex.internal.operators.single.SingleTimeout.1(SingleTimeout singleTimeout0, AtomicBoolean atomicBoolean0, CompositeDisposable compositeDisposable0, SingleObserver singleObserver0) {
            }

            @Override
            public void run() {

                class dji.thirdparty.io.reactivex.internal.operators.single.SingleTimeout.1.1 implements SingleObserver {
                    dji.thirdparty.io.reactivex.internal.operators.single.SingleTimeout.1.1() {
                        dji.thirdparty.io.reactivex.internal.operators.single.SingleTimeout.1.this = singleTimeout$10;
                        super();
                    }

                    @Override  // dji.thirdparty.io.reactivex.SingleObserver
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.io.reactivex.SingleObserver
                    public void onSubscribe(Disposable disposable0) {
                        dji.thirdparty.io.reactivex.internal.operators.single.SingleTimeout.1.this.val$set.add(disposable0);
                    }

                    @Override  // dji.thirdparty.io.reactivex.SingleObserver
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }


        class dji.thirdparty.io.reactivex.internal.operators.single.SingleTimeout.2 implements SingleObserver {
            final AtomicBoolean val$once;
            final SingleObserver val$s;
            final CompositeDisposable val$set;

            dji.thirdparty.io.reactivex.internal.operators.single.SingleTimeout.2(AtomicBoolean atomicBoolean0, CompositeDisposable compositeDisposable0, SingleObserver singleObserver0) {
                SingleTimeout.this = singleTimeout0;
                this.val$once = atomicBoolean0;
                this.val$set = compositeDisposable0;
                this.val$s = singleObserver0;
                super();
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
        }

    }
}

