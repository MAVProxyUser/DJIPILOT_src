package dji.event3.sharelib;

import java.util.Map;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;

public class DJIEventBusIndex implements SubscriberInfoIndex {
    private static final Map bGm;

    static {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubscriberInfo subscriberInfo0) {
        Class class0 = subscriberInfo0.getSubscriberClass();
        DJIEventBusIndex.bGm.put(class0, subscriberInfo0);
    }

    @Override  // org.greenrobot.eventbus.meta.SubscriberInfoIndex
    public SubscriberInfo getSubscriberInfo(Class class0) {
    }
}

