package dji.common.bus;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.subjects.Subject;

public class EventBus {
    private final Subject subject;

    EventBus(Subject subject0) {
        this.subject = subject0;
    }

    public void post(Object object0) {
    }

    public Observable register() {
    }

    public Observable register(Class class0) {
    }

    public Observable register(Class class0, Class class1) {
    }

    public Observable register(Class class0, Class class1, Class class2) {
    }

    public Observable register(Class class0, Class class1, Class class2, Class class3) {
    }

    public Observable serializedRegister() {
    }

    public Observable serializedRegister(Class class0) {
    }
}

