package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.exceptions.MissingBackpressureException;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableJoin extends AbstractFlowableWithUpstream {
    static final class JoinSubscription extends AtomicInteger implements JoinSupport, Subscription {
        static final Integer LEFT_CLOSE;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_CLOSE;
        static final Integer RIGHT_VALUE;
        final AtomicInteger active;
        final Subscriber actual;
        volatile boolean cancelled;
        final CompositeDisposable disposables;
        final AtomicReference error;
        final Function leftEnd;
        int leftIndex;
        final Map lefts;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        final BiFunction resultSelector;
        final Function rightEnd;
        int rightIndex;
        final Map rights;
        private static final long serialVersionUID;

        static {
        }

        JoinSubscription(Subscriber subscriber0, Function function0, Function function1, BiFunction biFunction0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAll() {
        }

        void drain() {
            Object object4;
            Publisher publisher1;
            Object object2;
            Publisher publisher0;
            if(this.getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue0 = this.queue;
            Subscriber subscriber0 = this.actual;
            int v = 1;
            while(true) {
            label_5:
                if(this.cancelled) {
                    spscLinkedArrayQueue0.clear();
                    return;
                }
                if(((Throwable)this.error.get()) != null) {
                    spscLinkedArrayQueue0.clear();
                    this.cancelAll();
                    this.errorAll(subscriber0);
                    return;
                }
                int v1 = this.active.get() == 0 ? 1 : 0;
                Integer integer0 = (Integer)spscLinkedArrayQueue0.poll();
                int v2 = integer0 == null ? 1 : 0;
                if(v1 != 0 && v2 != 0) {
                    this.lefts.clear();
                    this.rights.clear();
                    this.disposables.dispose();
                    subscriber0.onComplete();
                    return;
                }
                if(v2 != 0) {
                    v = this.addAndGet(-v);
                    if(v != 0) {
                        goto label_5;
                    }
                    return;
                }
                Object object0 = spscLinkedArrayQueue0.poll();
                if(integer0 == JoinSubscription.LEFT_VALUE) {
                    int v3 = this.leftIndex;
                    this.leftIndex = v3 + 1;
                    this.lefts.put(Integer.valueOf(v3), object0);
                    try {
                        publisher0 = (Publisher)ObjectHelper.requireNonNull(this.leftEnd.apply(object0), "The leftEnd returned a null Publisher");
                    }
                    catch(Throwable throwable0) {
                        this.fail(throwable0, subscriber0, spscLinkedArrayQueue0);
                        return;
                    }
                    LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber0 = new LeftRightEndSubscriber(this, true, v3);
                    this.disposables.add(flowableGroupJoin$LeftRightEndSubscriber0);
                    publisher0.subscribe(flowableGroupJoin$LeftRightEndSubscriber0);
                    if(((Throwable)this.error.get()) != null) {
                        spscLinkedArrayQueue0.clear();
                        this.cancelAll();
                        this.errorAll(subscriber0);
                        return;
                    }
                    long v4 = this.requested.get();
                    Iterator iterator0 = this.rights.values().iterator();
                    long v5 = 0L;
                    while(iterator0.hasNext()) {
                        Object object1 = iterator0.next();
                        try {
                            object2 = ObjectHelper.requireNonNull(this.resultSelector.apply(object0, object1), "The resultSelector returned a null value");
                        }
                        catch(Throwable throwable1) {
                            this.fail(throwable1, subscriber0, spscLinkedArrayQueue0);
                            return;
                        }
                        if(v5 != v4) {
                            subscriber0.onNext(object2);
                            ++v5;
                            continue;
                        }
                        MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not emit value due to lack of requests");
                        ExceptionHelper.addThrowable(this.error, missingBackpressureException0);
                        spscLinkedArrayQueue0.clear();
                        this.cancelAll();
                        this.errorAll(subscriber0);
                        return;
                    }
                    if(v5 == 0L) {
                        goto label_5;
                    }
                    BackpressureHelper.produced(this.requested, v5);
                    goto label_5;
                }
                if(integer0 == JoinSubscription.RIGHT_VALUE) {
                    int v6 = this.rightIndex;
                    this.rightIndex = v6 + 1;
                    this.rights.put(Integer.valueOf(v6), object0);
                    try {
                        publisher1 = (Publisher)ObjectHelper.requireNonNull(this.rightEnd.apply(object0), "The rightEnd returned a null Publisher");
                    }
                    catch(Throwable throwable2) {
                        this.fail(throwable2, subscriber0, spscLinkedArrayQueue0);
                        return;
                    }
                    LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber1 = new LeftRightEndSubscriber(this, false, v6);
                    this.disposables.add(flowableGroupJoin$LeftRightEndSubscriber1);
                    publisher1.subscribe(flowableGroupJoin$LeftRightEndSubscriber1);
                    if(((Throwable)this.error.get()) != null) {
                        spscLinkedArrayQueue0.clear();
                        this.cancelAll();
                        this.errorAll(subscriber0);
                        return;
                    }
                    long v7 = this.requested.get();
                    Iterator iterator1 = this.lefts.values().iterator();
                    long v8 = 0L;
                    while(iterator1.hasNext()) {
                        Object object3 = iterator1.next();
                        try {
                            object4 = ObjectHelper.requireNonNull(this.resultSelector.apply(object3, object0), "The resultSelector returned a null value");
                        }
                        catch(Throwable throwable3) {
                            this.fail(throwable3, subscriber0, spscLinkedArrayQueue0);
                            return;
                        }
                        if(v8 != v7) {
                            subscriber0.onNext(object4);
                            ++v8;
                            continue;
                        }
                        MissingBackpressureException missingBackpressureException1 = new MissingBackpressureException("Could not emit value due to lack of requests");
                        ExceptionHelper.addThrowable(this.error, missingBackpressureException1);
                        spscLinkedArrayQueue0.clear();
                        this.cancelAll();
                        this.errorAll(subscriber0);
                        return;
                    }
                    if(v8 == 0L) {
                        goto label_5;
                    }
                    BackpressureHelper.produced(this.requested, v8);
                    goto label_5;
                }
                if(integer0 == JoinSubscription.LEFT_CLOSE) {
                    this.lefts.remove(Integer.valueOf(((LeftRightEndSubscriber)object0).index));
                    this.disposables.remove(((LeftRightEndSubscriber)object0));
                    goto label_5;
                }
                if(integer0 != JoinSubscription.RIGHT_CLOSE) {
                    goto label_5;
                }
                this.rights.remove(Integer.valueOf(((LeftRightEndSubscriber)object0).index));
                this.disposables.remove(((LeftRightEndSubscriber)object0));
            }
        }

        void errorAll(Subscriber subscriber0) {
        }

        void fail(Throwable throwable0, Subscriber subscriber0, SimpleQueue simpleQueue0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerClose(boolean z, LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber0) {
            synchronized(this) {
                this.queue.offer((z ? JoinSubscription.LEFT_CLOSE : JoinSubscription.RIGHT_CLOSE), flowableGroupJoin$LeftRightEndSubscriber0);
            }
            this.drain();
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerCloseError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerComplete(LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerError(Throwable throwable0) {
            if(ExceptionHelper.addThrowable(this.error, throwable0)) {
                this.active.decrementAndGet();
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerValue(boolean z, Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Function leftEnd;
    final Publisher other;
    final BiFunction resultSelector;
    final Function rightEnd;

    public FlowableJoin(Publisher publisher0, Publisher publisher1, Function function0, Function function1, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

