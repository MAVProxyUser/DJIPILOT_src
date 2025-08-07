package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

public final class SingleDelay extends Single {
    final Scheduler scheduler;
    final SingleSource source;
    final long time;
    final TimeUnit unit;

    public SingleDelay(SingleSource singleSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
        singleObserver0.onSubscribe(sequentialDisposable0);
        dji.thirdparty.io.reactivex.internal.operators.single.SingleDelay.1 singleDelay$10 = new SingleObserver(sequentialDisposable0, singleObserver0) {
            final SingleObserver val$s;
            final SequentialDisposable val$sd;

            {
                SingleDelay.this = singleDelay0;
                this.val$sd = sequentialDisposable0;
                this.val$s = singleObserver0;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {

                class dji.thirdparty.io.reactivex.internal.operators.single.SingleDelay.1.2 implements Runnable {
                    final Throwable val$e;

                    dji.thirdparty.io.reactivex.internal.operators.single.SingleDelay.1.2(Throwable throwable0) {
                        dji.thirdparty.io.reactivex.internal.operators.single.SingleDelay.1.this = singleDelay$10;
                        this.val$e = throwable0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSuccess(Object object0) {

                class dji.thirdparty.io.reactivex.internal.operators.single.SingleDelay.1.1 implements Runnable {
                    final Object val$value;

                    dji.thirdparty.io.reactivex.internal.operators.single.SingleDelay.1.1(dji.thirdparty.io.reactivex.internal.operators.single.SingleDelay.1 singleDelay$10, Object object0) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        };
        this.source.subscribe(singleDelay$10);
    }
}

