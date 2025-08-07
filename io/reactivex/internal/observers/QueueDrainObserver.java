package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.ObservableQueueDrain;

public abstract class QueueDrainObserver extends QueueDrainSubscriberPad2 implements Observer, ObservableQueueDrain {
    public volatile boolean cancelled;
    protected volatile boolean done;
    protected final Observer downstream;
    protected Throwable error;
    public final SimplePlainQueue queue;

    public QueueDrainObserver(Observer observer0, SimplePlainQueue simplePlainQueue0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, boolean z, Disposable disposable0) {
    }

    @Override  // io.reactivex.internal.util.ObservableQueueDrain
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Object object0) {
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, boolean z, Disposable disposable0) {
    }

    @Override  // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean cancelled() {
    }

    @Override  // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean done() {
    }

    @Override  // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean enter() {
    }

    @Override  // io.reactivex.internal.util.ObservableQueueDrain
    public final Throwable error() {
    }

    public final boolean fastEnter() {
    }

    @Override  // io.reactivex.internal.util.ObservableQueueDrain
    public final int leave(int v) {
        return this.wip.addAndGet(v);
    }
}

