package dji.thirdparty.rx.subjects;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.internal.operators.NotificationLite;

public final class PublishSubject extends Subject {
    private final NotificationLite nl;
    final SubjectSubscriptionManager state;

    protected PublishSubject(OnSubscribe observable$OnSubscribe0, SubjectSubscriptionManager subjectSubscriptionManager0) {
    }

    public static PublishSubject create() {

        final class dji.thirdparty.rx.subjects.PublishSubject.1 implements Action1 {
            final SubjectSubscriptionManager val$state;

            dji.thirdparty.rx.subjects.PublishSubject.1(SubjectSubscriptionManager subjectSubscriptionManager0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
                subjectSubscriptionManager$SubjectObserver0.emitFirst(this.val$state.getLatest(), this.val$state.nl);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public Throwable getThrowable() {
        Object object0 = this.state.getLatest();
        return this.nl.isError(object0) ? this.nl.getError(object0) : null;
    }

    public boolean hasCompleted() {
    }

    @Override  // dji.thirdparty.rx.subjects.Subject
    public boolean hasObservers() {
    }

    public boolean hasThrowable() {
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
}

