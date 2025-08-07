package dji.publics.DJIObject;

public class DJIPublicObject {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraSnGetted extends Enum {
        public static final enum CameraSnGetted FAIL;
        public static final enum CameraSnGetted SUCCESS;
        private static final CameraSnGetted[] lAN;
        public String sn;

        static {
            CameraSnGetted.SUCCESS = new CameraSnGetted("SUCCESS", 0);
            CameraSnGetted.FAIL = new CameraSnGetted("FAIL", 1);
            CameraSnGetted.lAN = new CameraSnGetted[]{CameraSnGetted.SUCCESS, CameraSnGetted.FAIL};
        }

        private CameraSnGetted(String s, int v) {
        }

        public static CameraSnGetted valueOf(String s) {
        }

        public static CameraSnGetted[] values() {
            return (CameraSnGetted[])CameraSnGetted.lAN.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlycSnGetted extends Enum {
        public static final enum FlycSnGetted FAIL;
        public static final enum FlycSnGetted SUCCESS;
        private static final FlycSnGetted[] lAO;
        public String sn;

        static {
        }

        private FlycSnGetted(String s, int v) {
        }

        public static FlycSnGetted valueOf(String s) {
        }

        public static FlycSnGetted[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RCSnGetted extends Enum {
        public static final enum RCSnGetted FAIL;
        public static final enum RCSnGetted SUCCESS;
        private static final RCSnGetted[] lAP;
        public String sn;

        static {
        }

        private RCSnGetted(String s, int v) {
        }

        public static RCSnGetted valueOf(String s) {
        }

        public static RCSnGetted[] values() {
        }
    }

}

