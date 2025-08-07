package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.internal.disposables.ArrayCompositeDisposable;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableSequenceEqualSingle extends Single implements FuseToObservable {
    static final class EqualCoordinator extends AtomicInteger implements Disposable {
        final SingleObserver actual;
        volatile boolean cancelled;
        final BiPredicate comparer;
        final ObservableSource first;
        final EqualObserver[] observers;
        final ArrayCompositeDisposable resources;
        final ObservableSource second;
        private static final long serialVersionUID;
        Object v1;
        Object v2;

        EqualCoordinator(SingleObserver singleObserver0, int v, ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0) {
            this.actual = singleObserver0;
            this.first = observableSource0;
            this.second = observableSource1;
            this.comparer = biPredicate0;
            EqualObserver[] arr_observableSequenceEqualSingle$EqualObserver = new EqualObserver[2];
            this.observers = arr_observableSequenceEqualSingle$EqualObserver;
            arr_observableSequenceEqualSingle$EqualObserver[0] = new EqualObserver(this, 0, v);
            arr_observableSequenceEqualSingle$EqualObserver[1] = new EqualObserver(this, 1, v);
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
        }
    }

    static final class EqualObserver implements Observer {
        volatile boolean done;
        Throwable error;
        final int index;
        final EqualCoordinator parent;
        final SpscLinkedArrayQueue queue;

        EqualObserver(EqualCoordinator observableSequenceEqualSingle$EqualCoordinator0, int v, int v1) {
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

    public ObservableSequenceEqualSingle(ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable
    public Observable fuseToObservable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

