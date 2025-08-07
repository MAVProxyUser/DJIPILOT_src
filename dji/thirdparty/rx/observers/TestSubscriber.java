package dji.thirdparty.rx.observers;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.CompositeException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class TestSubscriber extends Subscriber {
    private static final Observer INERT;
    private volatile Thread lastSeenThread;
    private final CountDownLatch latch;
    private final TestObserver testObserver;

    static {
    }

    public TestSubscriber() {
        this(-1L);
    }

    public TestSubscriber(long v) {
    }

    public TestSubscriber(Observer observer0) {
    }

    public TestSubscriber(Observer observer0, long v) {
    }

    public TestSubscriber(Subscriber subscriber0) {
        this(subscriber0, -1L);
    }

    public void assertCompleted() {
    }

    public void assertError(Class class0) {
    }

    public void assertError(Throwable throwable0) {
        List list0 = this.testObserver.getOnErrorEvents();
        if(list0.size() != 0) {
            if(list0.size() <= 1) {
                if(throwable0.equals(list0.get(0))) {
                    return;
                }
                AssertionError assertionError0 = new AssertionError("Exceptions differ; expected: " + throwable0 + ", actual: " + list0.get(0));
                assertionError0.initCause(((Throwable)list0.get(0)));
                throw assertionError0;
            }
            AssertionError assertionError1 = new AssertionError("Multiple errors: " + list0.size());
            assertionError1.initCause(new CompositeException(list0));
            throw assertionError1;
        }
        throw new AssertionError("No errors");
    }

    public void assertNoErrors() {
    }

    public void assertNoTerminalEvent() {
    }

    public void assertNoValues() {
    }

    public void assertNotCompleted() {
    }

    public void assertReceivedOnNext(List list0) {
    }

    public void assertTerminalEvent() {
    }

    public void assertUnsubscribed() {
    }

    public void assertValue(Object object0) {
        this.assertReceivedOnNext(Collections.singletonList(object0));
    }

    public void assertValueCount(int v) {
        int v1 = this.testObserver.getOnNextEvents().size();
        if(v1 == v) {
            return;
        }
        throw new AssertionError("Number of onNext events differ; expected: " + v + ", actual: " + v1);
    }

    public void assertValues(Object[] arr_object) {
    }

    public void awaitTerminalEvent() {
    }

    public void awaitTerminalEvent(long v, TimeUnit timeUnit0) {
    }

    public void awaitTerminalEventAndUnsubscribeOnTimeout(long v, TimeUnit timeUnit0) {
    }

    public static TestSubscriber create() {
    }

    public static TestSubscriber create(long v) {
    }

    public static TestSubscriber create(Observer observer0) {
    }

    public static TestSubscriber create(Observer observer0, long v) {
        return new TestSubscriber(observer0, v);
    }

    public static TestSubscriber create(Subscriber subscriber0) {
    }

    public Thread getLastSeenThread() {
    }

    public List getOnCompletedEvents() {
        return this.testObserver.getOnCompletedEvents();
    }

    public List getOnErrorEvents() {
    }

    public List getOnNextEvents() {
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

    public void requestMore(long v) {
    }

    final class dji.thirdparty.rx.observers.TestSubscriber.1 implements Observer {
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

}

