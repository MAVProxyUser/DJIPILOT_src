package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicInteger;

public final class SingleEquals extends Single {
    final SingleSource first;
    final SingleSource second;

    public SingleEquals(SingleSource singleSource0, SingleSource singleSource1) {
        this.first = singleSource0;
        this.second = singleSource1;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
        class 1InnerObserver implements SingleObserver {
            final int index;
            final AtomicInteger val$count;
            final SingleObserver val$s;
            final CompositeDisposable val$set;
            final Object[] val$values;

            1InnerObserver(int v, CompositeDisposable compositeDisposable0, Object[] arr_object, AtomicInteger atomicInteger0, SingleObserver singleObserver0) {
                this.val$set = compositeDisposable0;
                this.val$values = arr_object;
                this.val$count = atomicInteger0;
                this.val$s = singleObserver0;
                super();
                this.index = v;
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
                this.val$set.add(disposable0);
            }

            @Override  // dji.thirdparty.io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
                this.val$values[this.index] = object0;
                if(this.val$count.incrementAndGet() == 2) {
                    Boolean boolean0 = Boolean.valueOf(ObjectHelper.equals(this.val$values[0], this.val$values[1]));
                    this.val$s.onSuccess(boolean0);
                }
            }
        }

    }
}

