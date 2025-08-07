package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import org.reactivestreams.Subscriber;

public abstract class QueueDrainSubscriber extends QueueDrainSubscriberPad4 implements FlowableSubscriber, QueueDrain {
    public volatile boolean cancelled;
    protected volatile boolean done;
    protected final Subscriber downstream;
    protected Throwable error;
    public final SimplePlainQueue queue;

    public QueueDrainSubscriber(Subscriber subscriber0, SimplePlainQueue simplePlainQueue0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, boolean z, Disposable disposable0) {
        Subscriber subscriber0 = this.downstream;
        SimplePlainQueue simplePlainQueue0 = this.queue;
        if(this.fastEnter()) {
            long v = this.requested.get();
            if(v == 0L) {
                this.cancelled = true;
                disposable0.dispose();
                subscriber0.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
            if(simplePlainQueue0.isEmpty()) {
                if((this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subscriber0, object0)) && v != 0x7FFFFFFFFFFFFFFFL) {
                    this.produced(1L);
                }
                if(this.leave(-1) == 0) {
                    return;
                }
            }
            else {
                simplePlainQueue0.offer(object0);
            }
        }
        else {
            simplePlainQueue0.offer(object0);
            if(!this.enter()) {
                return;
            }
        }
        QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(simplePlainQueue0, subscriber0, z, disposable0, this);
    }

    protected final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, boolean z, Disposable disposable0) {
    }

    @Override  // io.reactivex.internal.util.QueueDrain
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Object object0) {
    }

    @Override  // io.reactivex.internal.util.QueueDrain
    public final boolean cancelled() {
    }

    @Override  // io.reactivex.internal.util.QueueDrain
    public final boolean done() {
    }

    @Override  // io.reactivex.internal.util.QueueDrain
    public final boolean enter() {
    }

    @Override  // io.reactivex.internal.util.QueueDrain
    public final Throwable error() {
    }

    public final boolean fastEnter() {
    }

    @Override  // io.reactivex.internal.util.QueueDrain
    public final int leave(int v) {
        return this.wip.addAndGet(v);
    }

    @Override  // io.reactivex.internal.util.QueueDrain
    public final long produced(long v) {
        return this.requested.addAndGet(-v);
    }

    @Override  // io.reactivex.internal.util.QueueDrain
    public final long requested() {
        return this.requested.get();
    }

    public final void requested(long v) {
        if(SubscriptionHelper.validate(v)) {
            BackpressureHelper.add(this.requested, v);
        }
    }
}

