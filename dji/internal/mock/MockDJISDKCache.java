package dji.internal.mock;

import dji.sdksharedlib.DJISDKCache;

public class MockDJISDKCache extends DJISDKCache {
    static class SingletonHolder {
        private static MockDJISDKCache jFd;

        static {
            SingletonHolder.jFd = new MockDJISDKCache(null);
        }

        static MockDJISDKCache ddQ() {
        }
    }

    private static final String TAG;

    private MockDJISDKCache() {
    }

    MockDJISDKCache(dji.internal.mock.MockDJISDKCache.1 mockDJISDKCache$10) {
    }

    public void ddP() {
    }

    public static MockDJISDKCache getInstance() {
    }

    @Override  // dji.sdksharedlib.DJISDKCache
    public void init() {
    }

    class dji.internal.mock.MockDJISDKCache.1 {
    }

}

