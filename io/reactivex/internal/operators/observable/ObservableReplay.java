package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableReplay extends ConnectableObservable implements ResettableConnectable, HasUpstreamObservableSource {
    static abstract class BoundedReplayBuffer extends AtomicReference implements ReplayBuffer {
        private static final long serialVersionUID;
        int size;
        Node tail;

        final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node observableReplay$Node0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerDisposable observableReplay$InnerDisposable0) {
        }

        final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node observableReplay$Node0) {
        }

        final void collect(Collection collection0) {
            Node observableReplay$Node0 = this.ejj();
            while(true) {
                observableReplay$Node0 = (Node)observableReplay$Node0.get();
                if(observableReplay$Node0 == null) {
                    return;
                }
                Object object0 = this.leaveTransform(observableReplay$Node0.value);
                if((NotificationLite.isComplete(object0)) || (NotificationLite.isError(object0))) {
                    return;
                }
                collection0.add(NotificationLite.getValue(object0));
            }
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public final void complete() {
        }

        final void eja() {
        }

        Node ejj() {
        }

        Object enterTransform(Object object0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public final void error(Throwable throwable0) {
        }

        boolean hasCompleted() {
        }

        boolean hasError() {
        }

        Object leaveTransform(Object object0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public final void next(Object object0) {
        }

        final void removeFirst() {
        }

        final void removeSome(int v) {
        }

        abstract void truncate();

        void truncateFinal() {
        }
    }

    interface BufferSupplier {
        ReplayBuffer ejk();
    }

    static final class DisposeConsumer implements Consumer {
        private final ObserverResourceWrapper nmh;

        DisposeConsumer(ObserverResourceWrapper observerResourceWrapper0) {
        }

        public void Wwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class InnerDisposable extends AtomicInteger implements Disposable {
        volatile boolean cancelled;
        final Observer child;
        Object index;
        final ReplayObserver parent;
        private static final long serialVersionUID;

        InnerDisposable(ReplayObserver observableReplay$ReplayObserver0, Observer observer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            if(!this.cancelled) {
                this.cancelled = true;
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }

        Object index() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class MulticastReplay extends Observable {
        private final Function njA;
        private final Callable nkf;

        MulticastReplay(Callable callable0, Function function0) {
            this.nkf = callable0;
            this.njA = function0;
        }

        @Override  // io.reactivex.Observable
        public void subscribeActual(Observer observer0) {
        }
    }

    static final class Node extends AtomicReference {
        private static final long serialVersionUID;
        final Object value;

        Node(Object object0) {
        }
    }

    static final class Replay extends ConnectableObservable {
        private final ConnectableObservable nmi;
        private final Observable nmj;

        Replay(ConnectableObservable connectableObservable0, Observable observable0) {
        }

        @Override  // io.reactivex.observables.ConnectableObservable
        public void Wwwwwwwwwwwwwwww(Consumer consumer0) {
        }

        @Override  // io.reactivex.Observable
        public void subscribeActual(Observer observer0) {
            this.nmj.subscribe(observer0);
        }
    }

    interface ReplayBuffer {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerDisposable arg1);

        void complete();

        void error(Throwable arg1);

        void next(Object arg1);
    }

    static final class ReplayBufferSupplier implements BufferSupplier {
        private final int bufferSize;

        ReplayBufferSupplier(int v) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BufferSupplier
        public ReplayBuffer ejk() {
        }
    }

    static final class ReplayObserver extends AtomicReference implements Observer, Disposable {
        final ReplayBuffer buffer;
        boolean done;
        static final InnerDisposable[] nmk;
        static final InnerDisposable[] nml;
        final AtomicReference observers;
        private static final long serialVersionUID;
        final AtomicBoolean shouldConnect;

        static {
        }

        ReplayObserver(ReplayBuffer observableReplay$ReplayBuffer0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerDisposable observableReplay$InnerDisposable0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerDisposable observableReplay$InnerDisposable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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

        void replay() {
            InnerDisposable[] arr_observableReplay$InnerDisposable = (InnerDisposable[])this.observers.get();
            for(int v = 0; v < arr_observableReplay$InnerDisposable.length; ++v) {
                this.buffer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_observableReplay$InnerDisposable[v]);
            }
        }

        void replayFinal() {
        }
    }

    static final class ReplaySource implements ObservableSource {
        private final AtomicReference njU;
        private final BufferSupplier nmf;

        ReplaySource(AtomicReference atomicReference0, BufferSupplier observableReplay$BufferSupplier0) {
            this.njU = atomicReference0;
            this.nmf = observableReplay$BufferSupplier0;
        }

        @Override  // io.reactivex.ObservableSource
        public void subscribe(Observer observer0) {
        }
    }

    static final class ScheduledReplaySupplier implements BufferSupplier {
        private final int bufferSize;
        private final long maxAge;
        private final Scheduler scheduler;
        private final TimeUnit unit;

        ScheduledReplaySupplier(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BufferSupplier
        public ReplayBuffer ejk() {
        }
    }

    static final class SizeAndTimeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        final long maxAge;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        Node ejj() {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        Object enterTransform(Object object0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        Object leaveTransform(Object object0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        void truncate() {
            Node observableReplay$Node2;
            long v = this.scheduler.now(this.unit) - this.maxAge;
            Node observableReplay$Node0 = (Node)this.get();
            Node observableReplay$Node1 = (Node)observableReplay$Node0.get();
            int v1 = 0;
            while(true) {
            label_4:
                observableReplay$Node2 = observableReplay$Node0;
                observableReplay$Node0 = observableReplay$Node1;
                if(observableReplay$Node0 == null) {
                    break;
                }
                if(this.size > this.limit) {
                    ++v1;
                    --this.size;
                    observableReplay$Node1 = (Node)observableReplay$Node0.get();
                    goto label_4;
                }
                if(((Timed)observableReplay$Node0.value).time() > v) {
                    break;
                }
                ++v1;
                --this.size;
                observableReplay$Node1 = (Node)observableReplay$Node0.get();
            }
            if(v1 != 0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableReplay$Node2);
            }
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        void truncateFinal() {
        }
    }

    static final class SizeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        private static final long serialVersionUID;

        SizeBoundReplayBuffer(int v) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
        void truncate() {
        }
    }

    static final class UnBoundedFactory implements BufferSupplier {
        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BufferSupplier
        public ReplayBuffer ejk() {
        }
    }

    static final class UnboundedReplayBuffer extends ArrayList implements ReplayBuffer {
        private static final long serialVersionUID;
        volatile int size;

        UnboundedReplayBuffer(int v) {
            super(v);
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerDisposable observableReplay$InnerDisposable0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public void complete() {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public void error(Throwable throwable0) {
        }

        @Override  // io.reactivex.internal.operators.observable.ObservableReplay$ReplayBuffer
        public void next(Object object0) {
        }
    }

    final AtomicReference current;
    final ObservableSource nmb;
    final BufferSupplier nmf;
    static final BufferSupplier nmg;
    final ObservableSource source;

    static {
    }

    private ObservableReplay(ObservableSource observableSource0, ObservableSource observableSource1, AtomicReference atomicReference0, BufferSupplier observableReplay$BufferSupplier0) {
    }

    @Override  // io.reactivex.observables.ConnectableObservable
    public void Wwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    @Override  // io.reactivex.internal.disposables.ResettableConnectable
    public void Wwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    public static ConnectableObservable Wwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0) {
        return ObservableReplay.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableSource0, ObservableReplay.nmg);
    }

    public static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, Function function0) {
    }

    public static ConnectableObservable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0, int v) {
        return v == 0x7FFFFFFF ? ObservableReplay.Wwwwwwwwwwwwwwwwwwwwwwwwwww(observableSource0) : ObservableReplay.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableSource0, new ReplayBufferSupplier(v));
    }

    public static ConnectableObservable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static ConnectableObservable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
    }

    static ConnectableObservable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableSource observableSource0, BufferSupplier observableReplay$BufferSupplier0) {
    }

    public static ConnectableObservable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectableObservable connectableObservable0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public ObservableSource eiM() {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

