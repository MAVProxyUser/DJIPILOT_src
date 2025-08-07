package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;

class EventBus implements Publisher, Subscriber {
    private final Executor defaultExecutor;
    private final Map handlerMap;
    private Queue pendingEvents;

    EventBus(Executor executor0) {
    }

    void enablePublishingAndFlushPending() {
    }

    private Set getHandlers(Event event0) {
    }

    static void lambda$publish$0(Map.Entry map$Entry0, Event event0) {
        ((EventHandler)map$Entry0.getKey()).handle(event0);
    }

    @Override  // com.google.firebase.events.Publisher
    public void publish(Event event0) {
        Preconditions.checkNotNull(event0);
        synchronized(this) {
            if(this.pendingEvents != null) {
                this.pendingEvents.add(event0);
                return;
            }
        }
        for(Object object0: this.getHandlers(event0)) {
            ((Executor)((Map.Entry)object0).getValue()).execute(EventBus..Lambda.1.lambdaFactory$(((Map.Entry)object0), event0));
        }
    }

    @Override  // com.google.firebase.events.Subscriber
    public void subscribe(Class class0, EventHandler eventHandler0) {
        this.subscribe(class0, this.defaultExecutor, eventHandler0);
    }

    @Override  // com.google.firebase.events.Subscriber
    public void subscribe(Class class0, Executor executor0, EventHandler eventHandler0) {
    }

    @Override  // com.google.firebase.events.Subscriber
    public void unsubscribe(Class class0, EventHandler eventHandler0) {
    }
}

