package com.hwangjr.rxbus.entity;

public class EventType {
    private final Class clazz;
    private final int hashCode;
    private final String tag;

    public EventType(String s, Class class0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "[EventType " + this.tag + " && " + this.clazz + "]";
    }
}

