package dji.event3.service;

import java.util.Map;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

public class DJIEventBusIndex implements SubscriberInfoIndex {
    private static final Map bGm;

    static {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubscriberInfo subscriberInfo0) {
    }

    @Override  // org.greenrobot.eventbus.meta.SubscriberInfoIndex
    public SubscriberInfo getSubscriberInfo(Class class0) {
        SubscriberInfo subscriberInfo0 = (SubscriberInfo)DJIEventBusIndex.bGm.get(class0);
        return subscriberInfo0 == null ? null : subscriberInfo0;
    }
}

