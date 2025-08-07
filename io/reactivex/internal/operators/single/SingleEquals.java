package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

public final class SingleEquals extends Single {
    static class InnerObserver implements SingleObserver {
        final SingleObserver downstream;
        final int index;
        final AtomicInteger nnk;
        final CompositeDisposable set;
        final Object[] values;

        InnerObserver(int v, CompositeDisposable compositeDisposable0, Object[] arr_object, SingleObserver singleObserver0, AtomicInteger atomicInteger0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            do {
                int v = this.nnk.get();
                if(v >= 2) {
                    RxJavaPlugins.onError(throwable0);
                    return;
                }
            }
            while(!this.nnk.compareAndSet(v, 2));
            this.set.dispose();
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final SingleSource nni;
    final SingleSource nnj;

    public SingleEquals(SingleSource singleSource0, SingleSource singleSource1) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        AtomicInteger atomicInteger0 = new AtomicInteger();
        Object[] arr_object = {null, null};
        CompositeDisposable compositeDisposable0 = new CompositeDisposable();
        singleObserver0.onSubscribe(compositeDisposable0);
        InnerObserver singleEquals$InnerObserver0 = new InnerObserver(0, compositeDisposable0, arr_object, singleObserver0, atomicInteger0);
        this.nni.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleEquals$InnerObserver0);
        InnerObserver singleEquals$InnerObserver1 = new InnerObserver(1, compositeDisposable0, arr_object, singleObserver0, atomicInteger0);
        this.nnj.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleEquals$InnerObserver1);
    }
}

