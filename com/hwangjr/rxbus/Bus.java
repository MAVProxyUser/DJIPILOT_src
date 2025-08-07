package com.hwangjr.rxbus;

import com.hwangjr.rxbus.entity.EventType;
import com.hwangjr.rxbus.entity.ProducerEvent;
import com.hwangjr.rxbus.entity.SubscriberEvent;
import com.hwangjr.rxbus.finder.Finder;
import com.hwangjr.rxbus.thread.ThreadEnforcer;
import io.reactivex.functions.Consumer;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;

public class Bus {
    public static final String DEFAULT_IDENTIFIER;
    private final ConcurrentMap hUG;
    private final ConcurrentMap hUH;
    private final ThreadEnforcer hUI;
    private final Finder hUJ;
    private final ConcurrentMap hUK;
    private final String identifier;

    public Bus() {
    }

    public Bus(ThreadEnforcer threadEnforcer0) {
        this(threadEnforcer0, "default");
    }

    public Bus(ThreadEnforcer threadEnforcer0, String s) {
    }

    Bus(ThreadEnforcer threadEnforcer0, String s, Finder finder0) {
    }

    public Bus(String s) {
    }

    private Set Kkkkkkkkkkkkkkkk(Class class0) {
    }

    Set Kkkkkkkkkkkkkkkkk(Class class0) {
    }

    Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EventType eventType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubscriberEvent subscriberEvent0, ProducerEvent producerEvent0) {

        class com.hwangjr.rxbus.Bus.1 implements Consumer {
            final SubscriberEvent hUL;
            final Bus hUM;

            com.hwangjr.rxbus.Bus.1(Bus bus0, SubscriberEvent subscriberEvent0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) {
            }
        }

    }

    ProducerEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EventType eventType0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, SubscriberEvent subscriberEvent0) {
    }

    public void post(Object object0) {
    }

    public void register(Object object0) {
    }

    @Override
    public String toString() {
    }

    public void unregister(Object object0) {
    }
}

