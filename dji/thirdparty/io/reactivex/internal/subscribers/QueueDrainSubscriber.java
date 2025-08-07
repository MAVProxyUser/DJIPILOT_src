package dji.thirdparty.io.reactivex.internal.subscribers;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.fuseable.SimplePlainQueue;
import dji.thirdparty.io.reactivex.internal.util.QueueDrain;
import dji.thirdparty.org.reactivestreams.Subscriber;

public abstract class QueueDrainSubscriber extends QueueDrainSubscriberPad4 implements QueueDrain, Subscriber {
    protected final Subscriber actual;
    public volatile boolean cancelled;
    protected volatile boolean done;
    protected Throwable error;
    public final SimplePlainQueue queue;

    public QueueDrainSubscriber(Subscriber subscriber0, SimplePlainQueue simplePlainQueue0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.QueueDrain
    public boolean accept(Subscriber subscriber0, Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.QueueDrain
    public final boolean cancelled() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.QueueDrain
    public final boolean done() {
    }

    public void drain(boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.QueueDrain
    public final boolean enter() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.QueueDrain
    public final Throwable error() {
    }

    public final boolean fastEnter() {
    }

    protected final void fastPathEmitMax(Object object0, boolean z, Disposable disposable0) {
    }

    public final void fastPathOrderedEmitMax(Object object0, boolean z, Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.QueueDrain
    public final int leave(int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.QueueDrain
    public final long produced(long v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.QueueDrain
    public final long requested() {
    }

    public final void requested(long v) {
    }
}

