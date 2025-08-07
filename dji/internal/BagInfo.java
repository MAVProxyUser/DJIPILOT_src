package dji.internal;

import java.util.Arrays;

public interface BagInfo {
    public static class BagFactory {
        public static BagInfo Kkkkkkk(Class class0) {
            return class0 == WaypointGimbalBag.class ? new WaypointGimbalBag() : null;
        }

        public static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BagType bagInfo$BagType0) {
            return dji.internal.BagInfo.1.jiV[bagInfo$BagType0.ordinal()] == 1 ? WaypointGimbalBag.cUS() : null;
        }

        public static BagInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BagType bagInfo$BagType0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BagType extends Enum {
        public static final enum BagType UNKNOWN;
        public static final enum BagType WAYPOINT_GIMBAL;
        private int bagId;
        private static BagType[] jiW;
        private static final BagType[] jiX;

        static {
        }

        private BagType(String s, int v, int v1) {
        }

        public static BagType fromBagId(int v) {
        }

        public int getBagId() {
        }

        public static BagType valueOf(String s) {
            return (BagType)Enum.valueOf(BagType.class, s);
        }

        public static BagType[] values() {
        }
    }

    public static class WaypointGimbalBag implements BagInfo {
        public class AttitudeInfo {
            final WaypointGimbalBag jjb;
            private float pitch;
            private float roll;
            private float yaw;

            public AttitudeInfo(WaypointGimbalBag bagInfo$WaypointGimbalBag0, float f, float f1, float f2) {
            }

            @Override
            public boolean equals(Object object0) {
            }

            public float getPitch() {
            }

            public float getRoll() {
            }

            public float getYaw() {
            }

            @Override
            public int hashCode() {
                return Arrays.hashCode(new float[]{this.roll, this.pitch, this.yaw});
            }

            @Override
            public String toString() {
                return "AttitudeInfo{roll=" + this.roll + ", pitch=" + this.pitch + ", yaw=" + this.yaw + '}';
            }
        }

        private static final int[] jiY;
        private static final int jiZ;
        private AttitudeInfo[] jja;

        static {
            WaypointGimbalBag.jiY = new int[]{-1178216034};
        }

        public WaypointGimbalBag() {
            this.jja = new AttitudeInfo[3];
        }

        public AttitudeInfo[] cUR() {
        }

        public static int[] cUS() {
            return WaypointGimbalBag.jiY;
        }

        @Override  // dji.internal.BagInfo
        public void parse(byte[] arr_b) {
        }

        @Override
        public String toString() {
        }
    }

    void parse(byte[] arg1);

    class dji.internal.BagInfo.1 {
        static final int[] jiV;

        static {
        }
    }

}

