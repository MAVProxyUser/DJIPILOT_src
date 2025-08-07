package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.io.reactivex.observables.ConnectableObservable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableReplay extends ConnectableObservable implements HasUpstreamObservableSource {
    static abstract class BoundedReplayBuffer extends AtomicReference implements ReplayBuffer {
        private static final long serialVersionUID;
        int size;
        Node tail;

        final void addLast(Node observableReplay$Node0) {
            this.tail.set(observableReplay$Node0);
            this.tail = observableReplay$Node0;
            ++this.size;
        }

        final void collect(Collection collection0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public final void complete() {
        }

        Object enterTransform(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public final void error(Throwable throwable0) {
            this.addLast(new Node(this.enterTransform(NotificationLite.error(throwable0))));
            this.truncateFinal();
        }

        boolean hasCompleted() {
        }

        boolean hasError() {
        }

        Object leaveTransform(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public final void next(Object object0) {
        }

        final void removeFirst() {
        }

        final void removeSome(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public final void replay(InnerDisposable observableReplay$InnerDisposable0) {
        }

        final void setFirst(Node observableReplay$Node0) {
        }

        abstract void truncate();

        void truncateFinal() {
        }
    }

    interface BufferSupplier {
        ReplayBuffer call();
    }

    static final class InnerDisposable extends AtomicInteger implements Disposable {
        volatile boolean cancelled;
        final Observer child;
        Object index;
        final ReplayObserver parent;
        private static final long serialVersionUID;

        InnerDisposable(ReplayObserver observableReplay$ReplayObserver0, Observer observer0) {
            this.parent = observableReplay$ReplayObserver0;
            this.child = observer0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        Object index() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class Node extends AtomicReference {
        private static final long serialVersionUID;
        final Object value;

        Node(Object object0) {
        }
    }

    interface ReplayBuffer {
        void complete();

        void error(Throwable arg1);

        void next(Object arg1);

        void replay(InnerDisposable arg1);
    }

    static final class ReplayObserver implements Observer, Disposable {
        static final InnerDisposable[] EMPTY;
        static final InnerDisposable[] TERMINATED;
        final ReplayBuffer buffer;
        boolean done;
        final AtomicReference observers;
        final AtomicBoolean shouldConnect;
        volatile Disposable subscription;

        static {
        }

        ReplayObserver(ReplayBuffer observableReplay$ReplayBuffer0) {
        }

        boolean add(InnerDisposable observableReplay$InnerDisposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(!this.done) {
                this.done = true;
                this.buffer.complete();
                this.replayFinal();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(!this.done) {
                this.done = true;
                this.buffer.error(throwable0);
                this.replayFinal();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        void remove(InnerDisposable observableReplay$InnerDisposable0) {
        }

        void replay() {
        }

        void replayFinal() {
            InnerDisposable[] arr_observableReplay$InnerDisposable = (InnerDisposable[])this.observers.getAndSet(ReplayObserver.TERMINATED);
            for(int v = 0; v < arr_observableReplay$InnerDisposable.length; ++v) {
                this.buffer.replay(arr_observableReplay$InnerDisposable[v]);
            }
        }
    }

    static final class SizeAndTimeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        final long maxAge;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
            this.scheduler = scheduler0;
            this.limit = v;
            this.maxAge = v1;
            this.unit = timeUnit0;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        Object enterTransform(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        Object leaveTransform(Object object0) {
            return ((Timed)object0).value();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        void truncate() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        void truncateFinal() {
        }
    }

    static final class SizeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        private static final long serialVersionUID;

        SizeBoundReplayBuffer(int v) {
            this.limit = v;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        void truncate() {
        }
    }

    static final class UnboundedReplayBuffer extends ArrayList implements ReplayBuffer {
        private static final long serialVersionUID;
        volatile int size;

        UnboundedReplayBuffer(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public void complete() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public void error(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public void next(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public void replay(InnerDisposable observableReplay$InnerDisposable0) {
        }
    }

    static final BufferSupplier DEFAULT_UNBOUNDED_FACTORY;
    final BufferSupplier bufferFactory;
    final AtomicReference current;
    final ObservableSource onSubscribe;
    final ObservableSource source;

    static {
    }

    private ObservableReplay(ObservableSource observableSource0, ObservableSource observableSource1, AtomicReference atomicReference0, BufferSupplier observableReplay$BufferSupplier0) {
        this.onSubscribe = observableSource0;
        this.source = observableSource1;
        this.current = atomicReference0;
        this.bufferFactory = observableReplay$BufferSupplier0;
    }

    @Override  // dji.thirdparty.io.reactivex.observables.ConnectableObservable
    public void connect(Consumer consumer0) {
    }

    public static ConnectableObservable create(ObservableSource observableSource0, int v) {

        final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.4 implements BufferSupplier {
            final int val$bufferSize;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.4(int v) {
                this.val$bufferSize = v;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$BufferSupplier
            public ReplayBuffer call() {
            }
        }

    }

    public static ConnectableObservable create(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static ConnectableObservable create(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {

        final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.5 implements BufferSupplier {
            final int val$bufferSize;
            final long val$maxAge;
            final Scheduler val$scheduler;
            final TimeUnit val$unit;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.5(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
            }

            @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$BufferSupplier
            public ReplayBuffer call() {
            }
        }

    }

    static ConnectableObservable create(ObservableSource observableSource0, BufferSupplier observableReplay$BufferSupplier0) {
        AtomicReference atomicReference0 = new AtomicReference();
        return RxJavaPlugins.onAssembly(new ObservableReplay(new ObservableSource(atomicReference0, observableReplay$BufferSupplier0) {
            final BufferSupplier val$bufferFactory;
            final AtomicReference val$curr;

            @Override  // dji.thirdparty.io.reactivex.ObservableSource
            public void subscribe(Observer observer0) {
            }
        }, observableSource0, atomicReference0, observableReplay$BufferSupplier0));
    }

    public static ConnectableObservable createFrom(ObservableSource observableSource0) {
    }

    public static Observable multicastSelector(Callable callable0, Function function0) {

        final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.2 extends Observable {
            final Callable val$connectableFactory;
            final Function val$selector;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.2(Callable callable0, Function function0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observable
            public void subscribeActual(Observer observer0) {

                class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.2.1 implements Consumer {
                    final ObserverResourceWrapper val$srw;

                    dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.2.1(dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.2 observableReplay$20, ObserverResourceWrapper observerResourceWrapper0) {
                    }

                    public void accept(Disposable disposable0) {
                    }

                    @Override  // dji.thirdparty.io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }
                }

            }
        }

    }

    public static ConnectableObservable observeOn(ConnectableObservable connectableObservable0, Scheduler scheduler0) {
        return RxJavaPlugins.onAssembly(new ConnectableObservable(connectableObservable0, connectableObservable0.observeOn(scheduler0)) {
            final ConnectableObservable val$co;
            final Observable val$observable;

            @Override  // dji.thirdparty.io.reactivex.observables.ConnectableObservable
            public void connect(Consumer consumer0) {
            }

            @Override  // dji.thirdparty.io.reactivex.Observable
            public void subscribeActual(Observer observer0) {
                this.val$observable.subscribe(observer0);
            }
        });
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public ObservableSource source() {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }

    final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay.1 implements BufferSupplier {
        @Override  // dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay$BufferSupplier
        public ReplayBuffer call() {
        }
    }

}

