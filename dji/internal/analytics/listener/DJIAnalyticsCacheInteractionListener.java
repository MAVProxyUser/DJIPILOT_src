package dji.internal.analytics.listener;

import dji.sdksharedlib.listener.DJISDKCacheInteractionCallback.EventType;
import dji.sdksharedlib.listener.DJISDKCacheInteractionCallback;
import java.util.HashMap;
import java.util.Map;

public class DJIAnalyticsCacheInteractionListener implements DJISDKCacheInteractionCallback {
    class EventStrategy {
        public String category;
        public String component;

        public EventStrategy(String s, String s1) {
            this.component = s;
            this.category = s1;
        }
    }

    private static final HashMap MAP;
    private static DJIAnalyticsCacheInteractionListener ourInstance;

    static {
        DJIAnalyticsCacheInteractionListener.MAP = new HashMap();
        DJIAnalyticsCacheInteractionListener.ourInstance = new DJIAnalyticsCacheInteractionListener();
    }

    public static DJIAnalyticsCacheInteractionListener getInstance() {
    }

    private Map metaDataWithKeyPath(String s, int v, String s1, int v1, String s2, boolean z, Object object0) {
        Map map0 = new HashMap();
        map0.put(s, s2);
        map0.put("componentIndex", Integer.valueOf(v));
        map0.put("usingKeyManager", Boolean.valueOf(z));
        if(s1 != null) {
            map0.put("subComponentName", s1);
            map0.put("subComponentIndex", Integer.valueOf(v1));
        }
        if(object0 != null) {
            map0.put("setValue", object0.toString());
        }
        return map0;
    }

    @Override  // dji.sdksharedlib.listener.DJISDKCacheInteractionCallback
    public void onEvent(String s, int v, String s1, int v1, String s2, boolean z, EventType dJISDKCacheInteractionCallback$EventType0, Object object0) {
    }
}

