package dji.internal.logics;

import dji.internal.network.DJIFeatureFlags;
import java.util.Map;

public class ThrottlingManager {
    static class LazyHolder {
        private static final ThrottlingManager INSTANCE;

        static {
        }

        static ThrottlingManager access$100() {
        }
    }

    private Map keyToMinElapsedTimeMap;
    private Map keyToTimestampMap;

    private ThrottlingManager() {
    }

    ThrottlingManager(dji.internal.logics.ThrottlingManager.1 throttlingManager$10) {
    }

    public void destroy() {
    }

    public static ThrottlingManager getInstance() {
        return LazyHolder.access$100();
    }

    public void initWithFeatureFlags(DJIFeatureFlags dJIFeatureFlags0) {
    }

    public boolean shouldTrackThisEventWithKey(String s) {
    }

    class dji.internal.logics.ThrottlingManager.1 {
    }

}

