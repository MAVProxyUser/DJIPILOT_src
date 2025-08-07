package dji.midware.data.manager.P3;

import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;

public interface IProductSupportModel {
    public @interface NotSupportType {
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ProductSupportEvent extends Enum {
        public static final enum ProductSupportEvent SUPPORT_CHANGED;
        private static final ProductSupportEvent[] khd;

        static {
        }

        private ProductSupportEvent(String s, int v) {
            super(s, v);
        }

        public static ProductSupportEvent valueOf(String s) {
        }

        public static ProductSupportEvent[] values() {
            return (ProductSupportEvent[])ProductSupportEvent.khd.clone();
        }
    }

    public static final CameraType[] kgT;
    public static final DroneType[] kgU;
    public static final ProductType[] kgV;
    public static final ProductType[] kgW;
    public static final int kgX;
    public static final int kgY;
    public static final int kgZ;
    public static final int kha;
    public static final int khb;
    public static final int khc;

    static {
    }
}

