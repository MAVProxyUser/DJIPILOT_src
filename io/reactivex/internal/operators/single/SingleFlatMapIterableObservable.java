package io.reactivex.internal.operators.single;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;

public final class SingleFlatMapIterableObservable extends Observable {
    static final class FlatMapIterableObserver extends BasicIntQueueDisposable implements SingleObserver {
        volatile boolean cancelled;
        final Observer downstream;
        volatile Iterator it;
        final Function mapper;
        boolean outputFused;
        private static final long serialVersionUID;
        Disposable upstream;

        FlatMapIterableObserver(Observer observer0, Function function0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            Iterator iterator0 = this.it;
            if(iterator0 != null) {
                Object object0 = iterator0.next();
                Object object1 = ObjectHelper.requireNonNull(object0, "The iterator returned a null value");
                if(!iterator0.hasNext()) {
                    this.it = null;
                }
                return object1;
            }
            return null;
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Function mapper;
    final SingleSource source;

    public SingleFlatMapIterableObservable(SingleSource singleSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

