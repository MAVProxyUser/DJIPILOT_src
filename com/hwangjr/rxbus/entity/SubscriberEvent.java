package com.hwangjr.rxbus.entity;

import com.hwangjr.rxbus.thread.EventThread;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class SubscriberEvent extends Event {
    private final EventThread hUQ;
    private Subject hUS;
    private final int hashCode;
    private final Method method;
    private final Object target;
    private boolean valid;

    public SubscriberEvent(Object object0, Method method0, EventThread eventThread0) {
    }

    @Override  // com.hwangjr.rxbus.entity.Event
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Throwable throwable0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubscriberEvent subscriberEvent0) {
    }

    @Override  // com.hwangjr.rxbus.entity.Event
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InvocationTargetException invocationTargetException0) {
    }

    private void cnD() {
        this.hUS = PublishSubject.ekT();
        this.hUS.observeOn(EventThread.getScheduler(this.hUQ)).subscribe(new Consumer() {
            final SubscriberEvent hUT;

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) {
                try {
                    if(SubscriberEvent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hUT)) {
                        this.hUT.eh(object0);
                        return;
                    }
                }
                catch(InvocationTargetException invocationTargetException0) {
                    this.hUT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Could not dispatch event: " + object0.getClass() + " to subscriber " + this.hUT, invocationTargetException0);
                    return;
                }
            }
        });
    }

    public Subject cnE() {
    }

    public void eg(Object object0) {
    }

    protected void eh(Object object0) throws InvocationTargetException {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        return this.getClass() != object0.getClass() ? false : (this.method.equals(((SubscriberEvent)object0).method)) && this.target == ((SubscriberEvent)object0).target;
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

