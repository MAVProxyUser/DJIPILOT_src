package com.dji.realname;

import com.dji.realname.controller.DJIVerifyPhoneManager;
import com.dji.realname.ui.RealNameVerifyPhoneActivity;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.publics.DJIObject.ActivateAction;
import dji.publics.DJIObject.DJIPublicObject.FlycSnGetted;
import dji.publics.event.ExploreEvent;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import org.greenrobot.eventbus.meta.SimpleSubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;
import org.greenrobot.eventbus.meta.SubscriberMethodInfo;

public class DJIEventBusIndex implements SubscriberInfoIndex {
    private static final Map bGm;

    static {
        DJIEventBusIndex.bGm = new HashMap();
        SubscriberMethodInfo[] arr_subscriberMethodInfo = {new SubscriberMethodInfo("onEvent3MainThread", ActivateAction.class, ThreadMode.MAIN)};
        DJIEventBusIndex.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SimpleSubscriberInfo(RealNameVerifyPhoneActivity.class, true, arr_subscriberMethodInfo));
        SubscriberMethodInfo[] arr_subscriberMethodInfo1 = {new SubscriberMethodInfo("onEvent3BackgroundThread", DJINetWorkStatusEvent.class, ThreadMode.BACKGROUND), new SubscriberMethodInfo("onEvent3BackgroundThread", DataCameraEvent.class, ThreadMode.BACKGROUND), new SubscriberMethodInfo("onEvent3BackgroundThread", FlycSnGetted.class, ThreadMode.BACKGROUND), new SubscriberMethodInfo("onEvent3MainThread", ExploreEvent.class, ThreadMode.MAIN)};
        DJIEventBusIndex.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SimpleSubscriberInfo(DJIVerifyPhoneManager.class, true, arr_subscriberMethodInfo1));
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubscriberInfo subscriberInfo0) {
        Class class0 = subscriberInfo0.getSubscriberClass();
        DJIEventBusIndex.bGm.put(class0, subscriberInfo0);
    }

    @Override  // org.greenrobot.eventbus.meta.SubscriberInfoIndex
    public SubscriberInfo getSubscriberInfo(Class class0) {
    }
}

