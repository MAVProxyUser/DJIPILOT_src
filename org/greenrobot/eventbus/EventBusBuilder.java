package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

public class EventBusBuilder {
    private static final ExecutorService DEFAULT_EXECUTOR_SERVICE;
    boolean eventInheritance;
    ExecutorService executorService;
    boolean ignoreGeneratedIndex;
    boolean logNoSubscriberMessages;
    boolean logSubscriberExceptions;
    boolean sendNoSubscriberEvent;
    boolean sendSubscriberExceptionEvent;
    List skipMethodVerificationForClasses;
    boolean strictMethodVerification;
    List subscriberInfoIndexes;
    boolean throwSubscriberException;

    static {
    }

    public EventBusBuilder addIndex(SubscriberInfoIndex subscriberInfoIndex0) {
    }

    public EventBus build() {
    }

    public EventBusBuilder eventInheritance(boolean z) {
    }

    public EventBusBuilder executorService(ExecutorService executorService0) {
    }

    public EventBusBuilder ignoreGeneratedIndex(boolean z) {
        this.ignoreGeneratedIndex = z;
        return this;
    }

    public EventBus installDefaultEventBus() {
    }

    public EventBusBuilder logNoSubscriberMessages(boolean z) {
    }

    public EventBusBuilder logSubscriberExceptions(boolean z) {
    }

    public EventBusBuilder sendNoSubscriberEvent(boolean z) {
    }

    public EventBusBuilder sendSubscriberExceptionEvent(boolean z) {
    }

    public EventBusBuilder skipMethodVerificationFor(Class class0) {
        if(this.skipMethodVerificationForClasses == null) {
            this.skipMethodVerificationForClasses = new ArrayList();
        }
        this.skipMethodVerificationForClasses.add(class0);
        return this;
    }

    public EventBusBuilder strictMethodVerification(boolean z) {
    }

    public EventBusBuilder throwSubscriberException(boolean z) {
    }
}

