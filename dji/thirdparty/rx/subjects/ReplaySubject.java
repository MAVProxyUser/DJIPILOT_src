package dji.thirdparty.rx.subjects;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.operators.NotificationLite;
import dji.thirdparty.rx.internal.util.UtilityFunctions;
import dji.thirdparty.rx.schedulers.Timestamped;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class ReplaySubject extends Subject {
    static final class AddTimestamped implements Func1 {
        final Scheduler scheduler;

        public AddTimestamped(Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }
    }

    static final class BoundedState implements ReplayState {
        final Func1 enterTransform;
        final EvictionPolicy evictionPolicy;
        final Func1 leaveTransform;
        final NodeList list;
        final NotificationLite nl;
        volatile Node tail;
        volatile boolean terminated;

        public BoundedState(EvictionPolicy replaySubject$EvictionPolicy0, Func1 func10, Func1 func11) {
        }

        public void accept(Observer observer0, Node replaySubject$NodeList$Node0) {
        }

        public void acceptTest(Observer observer0, Node replaySubject$NodeList$Node0, long v) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public void complete() {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public void error(Throwable throwable0) {
        }

        public Node head() {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public Object latest() {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public void next(Object object0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public boolean replayObserver(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        public Node replayObserverFromIndex(Node replaySubject$NodeList$Node0, SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public Object replayObserverFromIndex(Object object0, SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        public Node replayObserverFromIndexTest(Node replaySubject$NodeList$Node0, SubjectObserver subjectSubscriptionManager$SubjectObserver0, long v) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public Object replayObserverFromIndexTest(Object object0, SubjectObserver subjectSubscriptionManager$SubjectObserver0, long v) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public int size() {
        }

        public Node tail() {
            return this.tail;
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public boolean terminated() {
            return this.terminated;
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public Object[] toArray(Object[] arr_object) {
        }
    }

    static final class DefaultOnAdd implements Action1 {
        final BoundedState state;

        public DefaultOnAdd(BoundedState replaySubject$BoundedState0) {
        }

        public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
            this.call(((SubjectObserver)object0));
        }
    }

    static final class EmptyEvictionPolicy implements EvictionPolicy {
        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public void evict(NodeList replaySubject$NodeList0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public void evictFinal(NodeList replaySubject$NodeList0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public boolean test(Object object0, long v) {
        }
    }

    interface EvictionPolicy {
        void evict(NodeList arg1);

        void evictFinal(NodeList arg1);

        boolean test(Object arg1, long arg2);
    }

    static final class NodeList {
        static final class Node {
            volatile Node next;
            final Object value;

            Node(Object object0) {
                this.value = object0;
            }
        }

        final Node head;
        int size;
        Node tail;

        public void addLast(Object object0) {
        }

        public void clear() {
            this.tail = this.head;
            this.size = 0;
        }

        public boolean isEmpty() {
        }

        public Object removeFirst() {
        }

        public int size() {
        }
    }

    static final class PairEvictionPolicy implements EvictionPolicy {
        final EvictionPolicy first;
        final EvictionPolicy second;

        public PairEvictionPolicy(EvictionPolicy replaySubject$EvictionPolicy0, EvictionPolicy replaySubject$EvictionPolicy1) {
            this.first = replaySubject$EvictionPolicy0;
            this.second = replaySubject$EvictionPolicy1;
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public void evict(NodeList replaySubject$NodeList0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public void evictFinal(NodeList replaySubject$NodeList0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public boolean test(Object object0, long v) {
            return (this.first.test(object0, v)) || (this.second.test(object0, v));
        }
    }

    static final class RemoveTimestamped implements Func1 {
        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
            return ((Timestamped)object0).getValue();
        }
    }

    interface ReplayState {
        void complete();

        void error(Throwable arg1);

        boolean isEmpty();

        Object latest();

        void next(Object arg1);

        boolean replayObserver(SubjectObserver arg1);

        Object replayObserverFromIndex(Object arg1, SubjectObserver arg2);

        Object replayObserverFromIndexTest(Object arg1, SubjectObserver arg2, long arg3);

        int size();

        boolean terminated();

        Object[] toArray(Object[] arg1);
    }

    static final class SizeEvictionPolicy implements EvictionPolicy {
        final int maxSize;

        public SizeEvictionPolicy(int v) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public void evict(NodeList replaySubject$NodeList0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public void evictFinal(NodeList replaySubject$NodeList0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public boolean test(Object object0, long v) {
        }
    }

    static final class TimeEvictionPolicy implements EvictionPolicy {
        final long maxAgeMillis;
        final Scheduler scheduler;

        public TimeEvictionPolicy(long v, Scheduler scheduler0) {
            this.maxAgeMillis = v;
            this.scheduler = scheduler0;
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public void evict(NodeList replaySubject$NodeList0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public void evictFinal(NodeList replaySubject$NodeList0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$EvictionPolicy
        public boolean test(Object object0, long v) {
        }
    }

    static final class TimedOnAdd implements Action1 {
        final Scheduler scheduler;
        final BoundedState state;

        public TimedOnAdd(BoundedState replaySubject$BoundedState0, Scheduler scheduler0) {
        }

        public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }
    }

    static final class UnboundedReplayState extends AtomicInteger implements ReplayState {
        private final ArrayList list;
        private final NotificationLite nl;
        private volatile boolean terminated;

        public UnboundedReplayState(int v) {
        }

        public void accept(Observer observer0, int v) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public void complete() {
            if(!this.terminated) {
                this.terminated = true;
                this.list.add(this.nl.completed());
                this.getAndIncrement();
            }
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public void error(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public Object latest() {
            int v = this.get();
            if(v > 0) {
                Object object0 = this.list.get(v - 1);
                if(!this.nl.isCompleted(object0) && !this.nl.isError(object0)) {
                    return this.nl.getValue(object0);
                }
                if(v > 1) {
                    Object object1 = this.list.get(v - 2);
                    return this.nl.getValue(object1);
                }
            }
            return null;
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public void next(Object object0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public boolean replayObserver(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        public Integer replayObserverFromIndex(Integer integer0, SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public Object replayObserverFromIndex(Object object0, SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        public Integer replayObserverFromIndexTest(Integer integer0, SubjectObserver subjectSubscriptionManager$SubjectObserver0, long v) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public Object replayObserverFromIndexTest(Object object0, SubjectObserver subjectSubscriptionManager$SubjectObserver0, long v) {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public int size() {
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public boolean terminated() {
            return this.terminated;
        }

        @Override  // dji.thirdparty.rx.subjects.ReplaySubject$ReplayState
        public Object[] toArray(Object[] arr_object) {
        }
    }

    private static final Object[] EMPTY_ARRAY;
    final SubjectSubscriptionManager ssm;
    final ReplayState state;

    static {
    }

    ReplaySubject(OnSubscribe observable$OnSubscribe0, SubjectSubscriptionManager subjectSubscriptionManager0, ReplayState replaySubject$ReplayState0) {
    }

    private boolean caughtUp(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
    }

    public static ReplaySubject create() {
        return ReplaySubject.create(16);
    }

    public static ReplaySubject create(int v) {

        final class dji.thirdparty.rx.subjects.ReplaySubject.1 implements Action1 {
            final UnboundedReplayState val$state;

            dji.thirdparty.rx.subjects.ReplaySubject.1(UnboundedReplayState replaySubject$UnboundedReplayState0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        final class dji.thirdparty.rx.subjects.ReplaySubject.2 implements Action1 {
            final UnboundedReplayState val$state;

            dji.thirdparty.rx.subjects.ReplaySubject.2(UnboundedReplayState replaySubject$UnboundedReplayState0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
                int v;
                __monitor_enter(subjectSubscriptionManager$SubjectObserver0);
                try {
                    if(!subjectSubscriptionManager$SubjectObserver0.first || (subjectSubscriptionManager$SubjectObserver0.emitting)) {
                        goto label_43;
                    }
                    subjectSubscriptionManager$SubjectObserver0.first = false;
                    v = 1;
                    subjectSubscriptionManager$SubjectObserver0.emitting = true;
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                }
                catch(Throwable throwable0) {
                    goto label_46;
                }
                try {
                    UnboundedReplayState replaySubject$UnboundedReplayState0 = this.val$state;
                    while(true) {
                    label_7:
                        int v1 = (int)(((Integer)subjectSubscriptionManager$SubjectObserver0.index()));
                        int v2 = replaySubject$UnboundedReplayState0.get();
                        if(v1 != v2) {
                            subjectSubscriptionManager$SubjectObserver0.index(replaySubject$UnboundedReplayState0.replayObserverFromIndex(Integer.valueOf(v1), subjectSubscriptionManager$SubjectObserver0));
                        }
                        __monitor_enter(subjectSubscriptionManager$SubjectObserver0);
                        goto label_16;
                    }
                }
                catch(Throwable throwable1) {
                }
                int v3 = 0;
                goto label_33;
                try {
                label_16:
                    if(v2 != replaySubject$UnboundedReplayState0.get()) {
                        goto label_20;
                    }
                    subjectSubscriptionManager$SubjectObserver0.emitting = false;
                }
                catch(Throwable throwable2) {
                    goto label_23;
                }
                try {
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                }
                catch(Throwable throwable2) {
                    goto label_24;
                }
                return;
                try {
                label_20:
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                    goto label_7;
                }
                catch(Throwable throwable2) {
                }
            label_23:
                v = 0;
            label_24:
                __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                try {
                    throw throwable2;
                }
                catch(Throwable throwable3) {
                }
                v3 = v;
                throwable1 = throwable3;
            label_33:
                if(v3 == 0) {
                    synchronized(subjectSubscriptionManager$SubjectObserver0) {
                        subjectSubscriptionManager$SubjectObserver0.emitting = false;
                    }
                }
                throw throwable1;
                try {
                label_43:
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                    return;
                label_46:
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                }
                catch(Throwable throwable0) {
                    goto label_46;
                }
                throw throwable0;
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        final class dji.thirdparty.rx.subjects.ReplaySubject.3 implements Action1 {
            final UnboundedReplayState val$state;

            dji.thirdparty.rx.subjects.ReplaySubject.3(UnboundedReplayState replaySubject$UnboundedReplayState0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
                Integer integer0 = (Integer)subjectSubscriptionManager$SubjectObserver0.index();
                if(integer0 == null) {
                    integer0 = (int)0;
                }
                this.val$state.replayObserverFromIndex(integer0, subjectSubscriptionManager$SubjectObserver0);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    static ReplaySubject createUnbounded() {
        BoundedState replaySubject$BoundedState0 = new BoundedState(new EmptyEvictionPolicy(), UtilityFunctions.identity(), UtilityFunctions.identity());
        return ReplaySubject.createWithState(replaySubject$BoundedState0, new DefaultOnAdd(replaySubject$BoundedState0));
    }

    public static ReplaySubject createWithSize(int v) {
    }

    static ReplaySubject createWithState(BoundedState replaySubject$BoundedState0, Action1 action10) {

        final class dji.thirdparty.rx.subjects.ReplaySubject.4 implements Action1 {
            final BoundedState val$state;

            dji.thirdparty.rx.subjects.ReplaySubject.4(BoundedState replaySubject$BoundedState0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
                int v;
                __monitor_enter(subjectSubscriptionManager$SubjectObserver0);
                try {
                    if(!subjectSubscriptionManager$SubjectObserver0.first || (subjectSubscriptionManager$SubjectObserver0.emitting)) {
                        goto label_42;
                    }
                    subjectSubscriptionManager$SubjectObserver0.first = false;
                    v = 1;
                    subjectSubscriptionManager$SubjectObserver0.emitting = true;
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                }
                catch(Throwable throwable0) {
                    goto label_45;
                }
                try {
                    while(true) {
                    label_6:
                        Node replaySubject$NodeList$Node0 = (Node)subjectSubscriptionManager$SubjectObserver0.index();
                        Node replaySubject$NodeList$Node1 = this.val$state.tail();
                        if(replaySubject$NodeList$Node0 != replaySubject$NodeList$Node1) {
                            subjectSubscriptionManager$SubjectObserver0.index(this.val$state.replayObserverFromIndex(replaySubject$NodeList$Node0, subjectSubscriptionManager$SubjectObserver0));
                        }
                        __monitor_enter(subjectSubscriptionManager$SubjectObserver0);
                        goto label_15;
                    }
                }
                catch(Throwable throwable1) {
                }
                int v1 = 0;
                goto label_32;
                try {
                label_15:
                    if(replaySubject$NodeList$Node1 != this.val$state.tail()) {
                        goto label_19;
                    }
                    subjectSubscriptionManager$SubjectObserver0.emitting = false;
                }
                catch(Throwable throwable2) {
                    goto label_22;
                }
                try {
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                }
                catch(Throwable throwable2) {
                    goto label_23;
                }
                return;
                try {
                label_19:
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                    goto label_6;
                }
                catch(Throwable throwable2) {
                }
            label_22:
                v = 0;
            label_23:
                __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                try {
                    throw throwable2;
                }
                catch(Throwable throwable3) {
                }
                v1 = v;
                throwable1 = throwable3;
            label_32:
                if(v1 == 0) {
                    synchronized(subjectSubscriptionManager$SubjectObserver0) {
                        subjectSubscriptionManager$SubjectObserver0.emitting = false;
                    }
                }
                throw throwable1;
                try {
                label_42:
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                    return;
                label_45:
                    __monitor_exit(subjectSubscriptionManager$SubjectObserver0);
                }
                catch(Throwable throwable0) {
                    goto label_45;
                }
                throw throwable0;
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        final class dji.thirdparty.rx.subjects.ReplaySubject.5 implements Action1 {
            final BoundedState val$state;

            dji.thirdparty.rx.subjects.ReplaySubject.5(BoundedState replaySubject$BoundedState0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static ReplaySubject createWithTime(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static ReplaySubject createWithTimeAndSize(long v, TimeUnit timeUnit0, int v1, Scheduler scheduler0) {
        BoundedState replaySubject$BoundedState0 = new BoundedState(new PairEvictionPolicy(new SizeEvictionPolicy(v1), new TimeEvictionPolicy(timeUnit0.toMillis(v), scheduler0)), new AddTimestamped(scheduler0), new RemoveTimestamped());
        return ReplaySubject.createWithState(replaySubject$BoundedState0, new TimedOnAdd(replaySubject$BoundedState0, scheduler0));
    }

    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
    }

    public Object[] getValues(Object[] arr_object) {
    }

    public boolean hasAnyValue() {
    }

    public boolean hasCompleted() {
    }

    @Override  // dji.thirdparty.rx.subjects.Subject
    public boolean hasObservers() {
    }

    public boolean hasThrowable() {
        return this.ssm.nl.isError(this.ssm.getLatest());
    }

    public boolean hasValue() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }

    public int size() {
        return this.state.size();
    }

    int subscriberCount() {
    }
}

