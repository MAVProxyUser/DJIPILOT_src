package dji.midware.data.model.P3;

public class DataCameraTauSunburnOpenShutter extends DataCameraTauParamer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SunburnShutterState extends Enum {
        public static final enum SunburnShutterState OFF;
        public static final enum SunburnShutterState ON;
        private int data;
        private static final SunburnShutterState[] kop;

        static {
        }

        private SunburnShutterState(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static SunburnShutterState find(int v) {
        }

        public int value() {
        }

        public static SunburnShutterState valueOf(String s) {
        }

        public static SunburnShutterState[] values() {
        }
    }

    public DataCameraTauSunburnOpenShutter() {
        this.kol = ParamCmd.SUNBURN_OPEN_SHUTTER;
    }
}

