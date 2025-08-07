package dji.thirdparty.rx.subjects;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.internal.operators.NotificationLite;

public final class BehaviorSubject extends Subject {
    private static final Object[] EMPTY_ARRAY;
    private final NotificationLite nl;
    private final SubjectSubscriptionManager state;

    static {
    }

    protected BehaviorSubject(OnSubscribe observable$OnSubscribe0, SubjectSubscriptionManager subjectSubscriptionManager0) {
    }

    public static BehaviorSubject create() {
    }

    public static BehaviorSubject create(Object object0) {
    }

    private static BehaviorSubject create(Object object0, boolean z) {

        final class dji.thirdparty.rx.subjects.BehaviorSubject.1 implements Action1 {
            final SubjectSubscriptionManager val$state;

            dji.thirdparty.rx.subjects.BehaviorSubject.1(SubjectSubscriptionManager subjectSubscriptionManager0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public Object[] getValues() {
        Object[] arr_object = this.getValues(BehaviorSubject.EMPTY_ARRAY);
        return arr_object == BehaviorSubject.EMPTY_ARRAY ? new Object[0] : arr_object;
    }

    public Object[] getValues(Object[] arr_object) {
    }

    public boolean hasCompleted() {
    }

    @Override  // dji.thirdparty.rx.subjects.Subject
    public boolean hasObservers() {
    }

    public boolean hasThrowable() {
        return this.nl.isError(this.state.getLatest());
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

    int subscriberCount() {
    }
}

