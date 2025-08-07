package com.hwangjr.rxbus.entity;

public class DeadEvent {
    public final Object event;
    public final Object source;

    public DeadEvent(Object object0, Object object1) {
        this.source = object0;
        this.event = object1;
    }
}

