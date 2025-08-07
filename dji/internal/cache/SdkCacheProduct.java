package dji.internal.cache;

import dji.internal.cache.base.SdkDefaultCache;
import dji.internal.cache.component.Battery;
import dji.internal.cache.component.Camera;
import dji.internal.cache.component.FlightController;
import dji.internal.cache.component.Gimbal;
import dji.internal.cache.component.RemoteController;
import java.util.List;

public class SdkCacheProduct extends SdkDefaultCache {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Key extends Enum {
        public static final enum Key Battery;
        public static final enum Key Camera;
        public static final enum Key FlightController;
        public static final enum Key Gimbal;
        public static final enum Key RemoteController;
        private Class clazz;
        private static final Key[] joW;

        static {
            Key.Battery = new Key("Battery", 0, Battery.class);
            Key.Camera = new Key("Camera", 1, Camera.class);
            Key.FlightController = new Key("FlightController", 2, FlightController.class);
            Key.Gimbal = new Key("Gimbal", 3, Gimbal.class);
            Key.RemoteController = new Key("RemoteController", 4, RemoteController.class);
            Key.joW = new Key[]{Key.Battery, Key.Camera, Key.FlightController, Key.Gimbal, Key.RemoteController};
        }

        private Key(String s, int v, Class class0) {
            super(s, v);
            this.clazz = class0;
        }

        public Class getClazz() {
        }

        public static Key valueOf(String s) {
        }

        public static Key[] values() {
        }
    }

    private List joV;

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key sdkCacheProduct$Key0, int v) {
    }

    public void bPu() {
    }

    public static SdkCacheProduct cXF() {
        return (SdkCacheProduct)SdkCacheCenter.cXD().getValue(dji.internal.cache.SdkCacheCenter.Key.Product);
    }

    public void init() {
    }
}

