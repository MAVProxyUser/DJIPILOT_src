package dji.internal;

public interface PackInfo {
    public static class ImuCoordinateTran implements PackInfo {
        private static final int[] jiY;
        public float jkb;

        static {
        }

        public static int[] cUS() {
            return ImuCoordinateTran.jiY;
        }

        @Override  // dji.internal.PackInfo
        public void parse(byte[] arr_b) {
        }
    }

    public static class PackFactory {
        public static PackInfo Kkkkkk(Class class0) {
        }

        public static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PackType packInfo$PackType0) {
        }

        public static PackInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PackType packInfo$PackType0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PackType extends Enum {
        public static final enum PackType IMU_COORDINATE_TRAN;
        public static final enum PackType UNKNOWN;
        public static final enum PackType USER_FLIGHT_INFO;
        public static final enum PackType WAYPOINT_GIMBAL;
        private static PackType[] jkc;
        private static final PackType[] jkd;
        private int packId;

        static {
        }

        private PackType(String s, int v, int v1) {
        }

        public static PackType fromPackId(int v) {
        }

        public int getPackId() {
        }

        public static PackType valueOf(String s) {
        }

        public static PackType[] values() {
        }
    }

    public static class UserFlightInfoPack implements PackInfo {
        private static final int[] jiY;
        private float jke;
        private float jkf;
        private int jkg;
        private double jkh;
        private double jki;
        private int jkj;

        static {
            UserFlightInfoPack.jiY = new int[]{0xAC30E711};
        }

        public static int[] cUS() {
        }

        public float cVk() {
        }

        public float cVl() {
            return this.jkf;
        }

        public int cVm() {
        }

        public double cVn() {
        }

        public double cVo() {
            return this.jki;
        }

        public int cVp() {
        }

        @Override  // dji.internal.PackInfo
        public void parse(byte[] arr_b) {
        }
    }

    public static class WaypointGimbalPack implements PackInfo {
        public class AttitudeInfo {
            final WaypointGimbalPack jkm;
            private float pitch;
            private float roll;
            private float yaw;

            public AttitudeInfo(WaypointGimbalPack packInfo$WaypointGimbalPack0, float f, float f1, float f2) {
            }

            @Override
            public boolean equals(Object object0) {
            }

            public float getPitch() {
                return this.pitch;
            }

            public float getRoll() {
                return this.roll;
            }

            public float getYaw() {
            }

            @Override
            public int hashCode() {
            }

            @Override
            public String toString() {
            }
        }

        private static final int[] jiY;
        private static final int jiZ;
        private long jkk;
        private AttitudeInfo[] jkl;

        static {
        }

        public static int[] cUS() {
        }

        public AttitudeInfo[] cVq() {
        }

        public boolean isValid() {
        }

        @Override  // dji.internal.PackInfo
        public void parse(byte[] arr_b) {
        }

        @Override
        public String toString() {
        }
    }

    void parse(byte[] arg1);

    class dji.internal.PackInfo.1 {
        static final int[] jka;

        static {
            dji.internal.PackInfo.1.jka = new int[PackType.values().length];
            try {
                dji.internal.PackInfo.1.jka[PackType.WAYPOINT_GIMBAL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.PackInfo.1.jka[PackType.IMU_COORDINATE_TRAN.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.PackInfo.1.jka[PackType.USER_FLIGHT_INFO.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

