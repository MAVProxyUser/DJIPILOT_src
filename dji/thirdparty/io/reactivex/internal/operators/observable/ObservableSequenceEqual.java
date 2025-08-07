package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.internal.disposables.ArrayCompositeDisposable;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableSequenceEqual extends Observable {
    static final class EqualCoordinator extends AtomicInteger implements Disposable {
        final Observer actual;
        volatile boolean cancelled;
        final BiPredicate comparer;
        final ObservableSource first;
        final EqualObserver[] observers;
        final ArrayCompositeDisposable resources;
        final ObservableSource second;
        private static final long serialVersionUID;
        Object v1;
        Object v2;

        EqualCoordinator(Observer observer0, int v, ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0) {
            this.actual = observer0;
            this.first = observableSource0;
            this.second = observableSource1;
            this.comparer = biPredicate0;
            EqualObserver[] arr_observableSequenceEqual$EqualObserver = new EqualObserver[2];
            this.observers = arr_observableSequenceEqual$EqualObserver;
            arr_observableSequenceEqual$EqualObserver[0] = new EqualObserver(this, 0, v);
            arr_observableSequenceEqual$EqualObserver[1] = new EqualObserver(this, 1, v);
            this.resources = new ArrayCompositeDisposable(2);
        }

        void cancel(SpscLinkedArrayQueue spscLinkedArrayQueue0, SpscLinkedArrayQueue spscLinkedArrayQueue1) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        boolean setDisposable(Disposable disposable0, int v) {
        }

        void subscribe() {
            this.first.subscribe(this.observers[0]);
            this.second.subscribe(this.observers[1]);
        }
    }

    static final class EqualObserver implements Observer {
        volatile boolean done;
        Throwable error;
        final int index;
        final EqualCoordinator parent;
        final SpscLinkedArrayQueue queue;

        EqualObserver(EqualCoordinator observableSequenceEqual$EqualCoordinator0, int v, int v1) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final int bufferSize;
    final BiPredicate comparer;
    final ObservableSource first;
    final ObservableSource second;

    public ObservableSequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

