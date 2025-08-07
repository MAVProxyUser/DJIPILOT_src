package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableGroupJoin extends AbstractObservableWithUpstream {
    static final class GroupJoinDisposable extends AtomicInteger implements Disposable, JoinSupport {
        static final Integer LEFT_CLOSE;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_CLOSE;
        static final Integer RIGHT_VALUE;
        final AtomicInteger active;
        volatile boolean cancelled;
        final CompositeDisposable disposables;
        final Observer downstream;
        final AtomicReference error;
        final Function leftEnd;
        int leftIndex;
        final Map lefts;
        final SpscLinkedArrayQueue queue;
        final BiFunction resultSelector;
        final Function rightEnd;
        int rightIndex;
        final Map rights;
        private static final long serialVersionUID;

        static {
        }

        GroupJoinDisposable(Observer observer0, Function function0, Function function1, BiFunction biFunction0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftRightObserver observableGroupJoin$LeftRightObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Observer observer0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, LeftRightEndObserver observableGroupJoin$LeftRightEndObserver0) {
        }

        void cancelAll() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerCloseError(Throwable throwable0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerError(Throwable throwable0) {
            if(ExceptionHelper.addThrowable(this.error, throwable0)) {
                this.active.decrementAndGet();
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerValue(boolean z, Object object0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    interface JoinSupport {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftRightObserver arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, LeftRightEndObserver arg2);

        void innerCloseError(Throwable arg1);

        void innerError(Throwable arg1);

        void innerValue(boolean arg1, Object arg2);
    }

    static final class LeftRightEndObserver extends AtomicReference implements Observer, Disposable {
        final int index;
        final boolean isLeft;
        final JoinSupport parent;
        private static final long serialVersionUID;

        LeftRightEndObserver(JoinSupport observableGroupJoin$JoinSupport0, boolean z, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.isLeft, this);
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class LeftRightObserver extends AtomicReference implements Observer, Disposable {
        final boolean isLeft;
        final JoinSupport parent;
        private static final long serialVersionUID;

        LeftRightObserver(JoinSupport observableGroupJoin$JoinSupport0, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Function leftEnd;
    final ObservableSource other;
    final BiFunction resultSelector;
    final Function rightEnd;

    public ObservableGroupJoin(ObservableSource observableSource0, ObservableSource observableSource1, Function function0, Function function1, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

