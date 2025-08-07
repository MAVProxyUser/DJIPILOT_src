package dji.thirdparty.rx.subjects;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.internal.operators.NotificationLite;
import dji.thirdparty.rx.schedulers.TestScheduler;
import java.util.concurrent.TimeUnit;

public final class TestSubject extends Subject {
    private final Worker innerScheduler;
    private final SubjectSubscriptionManager state;

    protected TestSubject(OnSubscribe observable$OnSubscribe0, SubjectSubscriptionManager subjectSubscriptionManager0, TestScheduler testScheduler0) {
    }

    void _onCompleted() {
        if(this.state.active) {
            SubjectObserver[] arr_subjectSubscriptionManager$SubjectObserver = this.state.terminate(NotificationLite.instance().completed());
            for(int v = 0; v < arr_subjectSubscriptionManager$SubjectObserver.length; ++v) {
                arr_subjectSubscriptionManager$SubjectObserver[v].onCompleted();
            }
        }
    }

    void _onError(Throwable throwable0) {
    }

    void _onNext(Object object0) {
    }

    public static TestSubject create(TestScheduler testScheduler0) {

        final class dji.thirdparty.rx.subjects.TestSubject.1 implements Action1 {
            final SubjectSubscriptionManager val$state;

            dji.thirdparty.rx.subjects.TestSubject.1(SubjectSubscriptionManager subjectSubscriptionManager0) {
            }

            public void call(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.subjects.Subject
    public boolean hasObservers() {
        return this.state.observers().length > 0;
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
    }

    public void onCompleted(long v) {

        class dji.thirdparty.rx.subjects.TestSubject.2 implements Action0 {
            dji.thirdparty.rx.subjects.TestSubject.2(TestSubject testSubject0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                TestSubject.this._onCompleted();
            }
        }

    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
    }

    public void onError(Throwable throwable0, long v) {
        dji.thirdparty.rx.subjects.TestSubject.3 testSubject$30 = new Action0(throwable0) {
            final Throwable val$e;

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        };
        this.innerScheduler.schedule(testSubject$30, v, TimeUnit.MILLISECONDS);
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }

    public void onNext(Object object0, long v) {

        class dji.thirdparty.rx.subjects.TestSubject.4 implements Action0 {
            final Object val$v;

            dji.thirdparty.rx.subjects.TestSubject.4(TestSubject testSubject0, Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }

    }
}

