package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableJoin extends AbstractObservableWithUpstream {
    static final class JoinDisposable extends AtomicInteger implements Disposable, JoinSupport {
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
            JoinDisposable.LEFT_VALUE = (int)1;
            JoinDisposable.RIGHT_VALUE = (int)2;
            JoinDisposable.LEFT_CLOSE = (int)3;
            JoinDisposable.RIGHT_CLOSE = (int)4;
        }

        JoinDisposable(Observer observer0, Function function0, Function function1, BiFunction biFunction0) {
        }

        void cancelAll() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        void errorAll(Observer observer0) {
        }

        void fail(Throwable throwable0, Observer observer0, SpscLinkedArrayQueue spscLinkedArrayQueue0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerClose(boolean z, LeftRightEndObserver observableGroupJoin$LeftRightEndObserver0) {
            synchronized(this) {
                this.queue.offer((z ? JoinDisposable.LEFT_CLOSE : JoinDisposable.RIGHT_CLOSE), observableGroupJoin$LeftRightEndObserver0);
            }
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerCloseError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerComplete(LeftRightObserver observableGroupJoin$LeftRightObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerError(Throwable throwable0) {
            if(ExceptionHelper.addThrowable(this.error, throwable0)) {
                this.active.decrementAndGet();
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableGroupJoin$JoinSupport
        public void innerValue(boolean z, Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    final Function leftEnd;
    final ObservableSource other;
    final BiFunction resultSelector;
    final Function rightEnd;

    public ObservableJoin(ObservableSource observableSource0, ObservableSource observableSource1, Function function0, Function function1, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

