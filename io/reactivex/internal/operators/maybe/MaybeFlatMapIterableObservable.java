package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

public final class MaybeFlatMapIterableObservable extends Observable {
    static final class FlatMapIterableObserver extends BasicQueueDisposable implements MaybeObserver {
        volatile boolean cancelled;
        final Observer downstream;
        volatile Iterator it;
        final Function mapper;
        boolean outputFused;
        Disposable upstream;

        FlatMapIterableObserver(Observer observer0, Function function0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.it = null;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
            Object object1;
            Iterator iterator0;
            Observer observer0 = this.downstream;
            try {
                iterator0 = ((Iterable)this.mapper.apply(object0)).iterator();
                boolean z = iterator0.hasNext();
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                observer0.onError(throwable0);
                return;
            }
            if(!z) {
                observer0.onComplete();
                return;
            }
            this.it = iterator0;
            if(this.outputFused) {
                observer0.onNext(null);
                observer0.onComplete();
                return;
            }
            do {
                if(this.cancelled) {
                    return;
                }
                try {
                    object1 = iterator0.next();
                }
                catch(Throwable throwable1) {
                    Exceptions.throwIfFatal(throwable1);
                    observer0.onError(throwable1);
                    return;
                }
                observer0.onNext(object1);
                if(this.cancelled) {
                    return;
                }
                try {
                    boolean z1 = iterator0.hasNext();
                }
                catch(Throwable throwable2) {
                    Exceptions.throwIfFatal(throwable2);
                    observer0.onError(throwable2);
                    return;
                }
            }
            while(z1);
            observer0.onComplete();
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Function mapper;
    final MaybeSource source;

    public MaybeFlatMapIterableObservable(MaybeSource maybeSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

