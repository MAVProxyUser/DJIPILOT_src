package com.hwangjr.rxbus.entity;

import com.hwangjr.rxbus.thread.EventThread;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ProducerEvent extends Event {
    private final EventThread hUQ;
    private final int hashCode;
    private final Method method;
    private final Object target;
    private boolean valid;

    public ProducerEvent(Object object0, Method method0, EventThread eventThread0) {
    }

    @Override  // com.hwangjr.rxbus.entity.Event
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Throwable throwable0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProducerEvent producerEvent0) throws InvocationTargetException {
    }

    @Override  // com.hwangjr.rxbus.entity.Event
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InvocationTargetException invocationTargetException0) {
    }

    public Flowable cnB() {
        return Flowable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlowableOnSubscribe() {
            final ProducerEvent hUR;

            @Override  // io.reactivex.FlowableOnSubscribe
            public void subscribe(FlowableEmitter flowableEmitter0) throws Exception {
            }
        }, BackpressureStrategy.BUFFER).Wwwwwwwwwwwwwwwwwwwwwwwwwww(EventThread.getScheduler(this.hUQ));
    }

    private Object cnC() throws InvocationTargetException {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        return this.getClass() != object0.getClass() ? false : (this.method.equals(((ProducerEvent)object0).method)) && this.target == ((ProducerEvent)object0).target;
    }

    public Object getTarget() {
    }

    @Override
    public int hashCode() {
        return this.hashCode;
    }

    public void invalidate() {
    }

    public boolean isValid() {
    }

    @Override
    public String toString() {
    }
}

