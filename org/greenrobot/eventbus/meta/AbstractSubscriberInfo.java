package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.SubscriberMethod;
import org.greenrobot.eventbus.ThreadMode;

public abstract class AbstractSubscriberInfo implements SubscriberInfo {
    private final boolean shouldCheckSuperclass;
    private final Class subscriberClass;
    private final Class superSubscriberInfoClass;

    protected AbstractSubscriberInfo(Class class0, Class class1, boolean z) {
    }

    protected SubscriberMethod createSubscriberMethod(String s, Class class0) {
    }

    protected SubscriberMethod createSubscriberMethod(String s, Class class0, ThreadMode threadMode0) {
    }

    protected SubscriberMethod createSubscriberMethod(String s, Class class0, ThreadMode threadMode0, int v, boolean z) {
    }

    @Override  // org.greenrobot.eventbus.meta.SubscriberInfo
    public Class getSubscriberClass() {
    }

    @Override  // org.greenrobot.eventbus.meta.SubscriberInfo
    public SubscriberInfo getSuperSubscriberInfo() {
    }

    @Override  // org.greenrobot.eventbus.meta.SubscriberInfo
    public boolean shouldCheckSuperclass() {
    }
}

