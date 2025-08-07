package dji.thirdparty.rx.subjects;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.internal.operators.NotificationLite;

public final class AsyncSubject extends Subject {
    volatile Object lastValue;
    private final NotificationLite nl;
    final SubjectSubscriptionManager state;

    protected AsyncSubject(OnSubscribe observable$OnSubscribe0, SubjectSubscriptionManager subjectSubscriptionManager0) {
    }

    public static AsyncSubject create() {

        final class dji.thirdparty.rx.subjects.AsyncSubject.1 implements Action1 {
            final SubjectSubscriptionManager val$state;

            dji.thirdparty.rx.subjects.AsyncSubject.1(SubjectSubscriptionManager subjectSubscriptionManager0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((SubjectObserver)object0));
            }
        }

    }

    public Throwable getThrowable() {
    }

    public Object getValue() {
    }

    public boolean hasCompleted() {
    }

    @Override  // dji.thirdparty.rx.subjects.Subject
    public boolean hasObservers() {
    }

    public boolean hasThrowable() {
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
        this.lastValue = this.nl.next(object0);
    }
}

