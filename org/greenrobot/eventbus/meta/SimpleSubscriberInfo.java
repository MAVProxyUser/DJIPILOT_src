package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.SubscriberMethod;

public class SimpleSubscriberInfo extends AbstractSubscriberInfo {
    private final SubscriberMethodInfo[] methodInfos;

    public SimpleSubscriberInfo(Class class0, boolean z, SubscriberMethodInfo[] arr_subscriberMethodInfo) {
    }

    @Override  // org.greenrobot.eventbus.meta.SubscriberInfo
    public SubscriberMethod[] getSubscriberMethods() {
        SubscriberMethod[] arr_subscriberMethod;
        synchronized(this) {
            arr_subscriberMethod = new SubscriberMethod[this.methodInfos.length];
            for(int v = 0; v < this.methodInfos.length; ++v) {
                SubscriberMethodInfo subscriberMethodInfo0 = this.methodInfos[v];
                arr_subscriberMethod[v] = this.createSubscriberMethod(subscriberMethodInfo0.methodName, subscriberMethodInfo0.eventType, subscriberMethodInfo0.threadMode, subscriberMethodInfo0.priority, subscriberMethodInfo0.sticky);
            }
        }
        return arr_subscriberMethod;
    }
}

