package dji.thirdparty.rx.observers;

import dji.thirdparty.rx.Observer;
import java.util.ArrayList;
import java.util.List;

public class TestObserver implements Observer {
    private static Observer INERT;
    private final Observer delegate;
    private final ArrayList onCompletedEvents;
    private final ArrayList onErrorEvents;
    private final ArrayList onNextEvents;

    static {
    }

    public TestObserver() {
    }

    public TestObserver(Observer observer0) {
    }

    public void assertReceivedOnNext(List list0) {
    }

    public void assertTerminalEvent() {
    }

    public List getEvents() {
    }

    public List getOnCompletedEvents() {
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
        this.onErrorEvents.add(throwable0);
        this.delegate.onError(throwable0);
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }

    final class dji.thirdparty.rx.observers.TestObserver.1 implements Observer {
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

