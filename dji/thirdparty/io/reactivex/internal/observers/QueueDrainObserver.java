package dji.thirdparty.io.reactivex.internal.observers;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.util.ObservableQueueDrain;
import dji.thirdparty.io.reactivex.internal.util.QueueDrainHelper;

public abstract class QueueDrainObserver extends QueueDrainSubscriberPad2 implements Observer, ObservableQueueDrain {
    protected final Observer actual;
    public volatile boolean cancelled;
    protected volatile boolean done;
    protected Throwable error;
    public final SimpleQueue queue;

    public QueueDrainObserver(Observer observer0, SimpleQueue simpleQueue0) {
        this.actual = observer0;
        this.queue = simpleQueue0;
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.ObservableQueueDrain
    public void accept(Observer observer0, Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.ObservableQueueDrain
    public final boolean cancelled() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.ObservableQueueDrain
    public final boolean done() {
        return this.done;
    }

    public void drain(boolean z, Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.ObservableQueueDrain
    public final boolean enter() {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.ObservableQueueDrain
    public final Throwable error() {
    }

    public final boolean fastEnter() {
        return this.wip.get() == 0 && (this.wip.compareAndSet(0, 1));
    }

    protected final void fastPathEmit(Object object0, boolean z, Disposable disposable0) {
        Observer observer0 = this.actual;
        SimpleQueue simpleQueue0 = this.queue;
        if(this.wip.get() == 0 && (this.wip.compareAndSet(0, 1))) {
            this.accept(observer0, object0);
            if(this.leave(-1) == 0) {
                return;
            }
        }
        else {
            simpleQueue0.offer(object0);
            if(!this.enter()) {
                return;
            }
        }
        QueueDrainHelper.drainLoop(simpleQueue0, observer0, z, disposable0, this);
    }

    public final void fastPathOrderedEmit(Object object0, boolean z, Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.util.ObservableQueueDrain
    public final int leave(int v) {
    }
}

