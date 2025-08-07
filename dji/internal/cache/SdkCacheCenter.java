package dji.internal.cache;

import dji.internal.cache.base.SdkDefaultCache;

public class SdkCacheCenter extends SdkDefaultCache {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Key extends Enum {
        public static final enum Key Product;
        private Class clazz;
        private static final Key[] joT;

        static {
        }

        private Key(String s, int v, Class class0) {
        }

        public static Key valueOf(String s) {
        }

        public static Key[] values() {
        }
    }

    static class SingletonHolder {
        private static final SdkCacheCenter joU;

        static {
            SingletonHolder.joU = new SdkCacheCenter(null);
        }

        static SdkCacheCenter cXE() {
        }
    }

    private SdkCacheProduct[] joS;

    private SdkCacheCenter() {
    }

    SdkCacheCenter(dji.internal.cache.SdkCacheCenter.1 sdkCacheCenter$10) {
    }

    public SdkCacheProduct Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key sdkCacheCenter$Key0, int v) {
    }

    private void bPu() {
        Object object0 = this.getValue(Key.Product);
        if(object0 != null) {
            ((SdkCacheProduct)object0).bPu();
        }
        this.clearCache();
    }

    public static SdkCacheCenter cXD() {
    }

    private void init() {
    }

    class dji.internal.cache.SdkCacheCenter.1 {
    }

}

