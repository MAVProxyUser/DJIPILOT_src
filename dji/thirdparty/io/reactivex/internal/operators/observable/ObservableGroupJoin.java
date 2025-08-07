package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.subjects.UnicastSubject;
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
        final Observer actual;
        volatile boolean cancelled;
        final CompositeDisposable disposables;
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

        void cancelAll() {
            this.disposables.dispose();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        void errorAll(Observer observer0) {
            Throwable throwable0 = ExceptionHelper.terminate(this.error);
            for(Object object0: this.lefts.values()) {
                ((UnicastSubject)object0).onError(throwable0);
            }
            this.lefts.clear();
            this.rights.clear();
            observer0.onError(throwable0);
        }

        void fail(Throwable throwable0, Observer observer0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerClose(boolean z, LeftRightEndObserver observableGroupJoin$LeftRightEndObserver0) {
            synchronized(this) {
                this.queue.offer((z ? GroupJoinDisposable.LEFT_CLOSE : GroupJoinDisposable.RIGHT_CLOSE), observableGroupJoin$LeftRightEndObserver0);
            }
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerCloseError(Throwable throwable0) {
            if(ExceptionHelper.addThrowable(this.error, throwable0)) {
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerComplete(LeftRightObserver observableGroupJoin$LeftRightObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerValue(boolean z, Object object0) {
            synchronized(this) {
                this.queue.offer((z ? GroupJoinDisposable.LEFT_VALUE : GroupJoinDisposable.RIGHT_VALUE), object0);
            }
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    interface JoinSupport {
        void innerClose(boolean arg1, LeftRightEndObserver arg2);

        void innerCloseError(Throwable arg1);

        void innerComplete(LeftRightObserver arg1);

        void innerError(Throwable arg1);

        void innerValue(boolean arg1, Object arg2);
    }

    static final class LeftRightEndObserver extends AtomicReference implements Observer, Disposable {
        final int index;
        final boolean isLeft;
        final JoinSupport parent;
        private static final long serialVersionUID;

        LeftRightEndObserver(JoinSupport observableGroupJoin$JoinSupport0, boolean z, int v) {
            this.parent = observableGroupJoin$JoinSupport0;
            this.isLeft = z;
            this.index = v;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            if(DisposableHelper.dispose(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    static final class LeftRightObserver extends AtomicReference implements Observer, Disposable {
        final boolean isLeft;
        final JoinSupport parent;
        private static final long serialVersionUID;

        LeftRightObserver(JoinSupport observableGroupJoin$JoinSupport0, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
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
            DisposableHelper.setOnce(this, disposable0);
        }
    }

    final Function leftEnd;
    final ObservableSource other;
    final BiFunction resultSelector;
    final Function rightEnd;

    public ObservableGroupJoin(ObservableSource observableSource0, ObservableSource observableSource1, Function function0, Function function1, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

