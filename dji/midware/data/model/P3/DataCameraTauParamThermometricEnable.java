package dji.midware.data.model.P3;

public class DataCameraTauParamThermometricEnable extends DataCameraTauParamer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ThermometricType extends Enum {
        public static final enum ThermometricType AREA;
        public static final enum ThermometricType DISABLED;
        public static final enum ThermometricType OTHER;
        public static final enum ThermometricType SPOT;
        private final int _value;
        private static final ThermometricType[] koj;

        static {
        }

        private ThermometricType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static ThermometricType find(int v) {
        }

        public int value() {
        }

        public static ThermometricType valueOf(String s) {
        }

        public static ThermometricType[] values() {
        }
    }

    public DataCameraTauParamThermometricEnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermometricType dataCameraTauParamThermometricEnable$ThermometricType0) {
    }

    public ThermometricType getThermometricType() {
    }
}

