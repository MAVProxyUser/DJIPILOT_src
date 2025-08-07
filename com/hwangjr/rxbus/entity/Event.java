package com.hwangjr.rxbus.entity;

import java.lang.reflect.InvocationTargetException;

abstract class Event {
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Throwable throwable0) {
        Throwable throwable1 = throwable0.getCause();
        throw throwable1 == null ? new RuntimeException(s + ": " + throwable0.getMessage(), throwable0) : new RuntimeException(s + ": " + throwable1.getMessage(), throwable1);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InvocationTargetException invocationTargetException0) {
    }
}

