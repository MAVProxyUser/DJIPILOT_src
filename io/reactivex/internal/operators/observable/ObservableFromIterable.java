package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

public final class ObservableFromIterable extends Observable {
    static final class FromIterableDisposable extends BasicQueueDisposable {
        boolean checkNext;
        volatile boolean disposed;
        boolean done;
        final Observer downstream;
        boolean fusionMode;
        final Iterator it;

        FromIterableDisposable(Observer observer0, Iterator iterator0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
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

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }

        void run() {
            Object object1;
            do {
                if(this.isDisposed()) {
                    return;
                }
                try {
                    Object object0 = this.it.next();
                    object1 = ObjectHelper.requireNonNull(object0, "The iterator returned a null value");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.downstream.onError(throwable0);
                    return;
                }
                this.downstream.onNext(object1);
                if(this.isDisposed()) {
                    return;
                }
                try {
                    boolean z = this.it.hasNext();
                }
                catch(Throwable throwable1) {
                    Exceptions.throwIfFatal(throwable1);
                    this.downstream.onError(throwable1);
                    return;
                }
            }
            while(z);
            if(!this.isDisposed()) {
                this.downstream.onComplete();
            }
        }
    }

    final Iterable source;

    public ObservableFromIterable(Iterable iterable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        Iterator iterator0;
        try {
            iterator0 = this.source.iterator();
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, observer0);
            return;
        }
        try {
            boolean z = iterator0.hasNext();
        }
        catch(Throwable throwable1) {
            Exceptions.throwIfFatal(throwable1);
            EmptyDisposable.error(throwable1, observer0);
            return;
        }
        if(!z) {
            EmptyDisposable.complete(observer0);
            return;
        }
        FromIterableDisposable observableFromIterable$FromIterableDisposable0 = new FromIterableDisposable(observer0, iterator0);
        observer0.onSubscribe(observableFromIterable$FromIterableDisposable0);
        if(!observableFromIterable$FromIterableDisposable0.fusionMode) {
            observableFromIterable$FromIterableDisposable0.run();
        }
    }
}

