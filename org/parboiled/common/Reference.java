package org.parboiled.common;

public class Reference {
    private Object value;

    public Reference() {
    }

    public Reference(Object object0) {
    }

    public boolean clear() {
    }

    public Object get() {
    }

    public Object getAndClear() {
    }

    public Object getAndSet(Object object0) {
        Object object1 = this.value;
        this.value = object0;
        return object1;
    }

    public boolean isNotSet() {
    }

    public boolean isSet() {
    }

    public boolean set(Object object0) {
        this.value = object0;
        return true;
    }

    public Object setAndGet(Object object0) {
        this.value = object0;
        return object0;
    }
}

