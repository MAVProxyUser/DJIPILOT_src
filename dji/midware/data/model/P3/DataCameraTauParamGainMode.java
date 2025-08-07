package dji.midware.data.model.P3;

public class DataCameraTauParamGainMode extends DataCameraTauParamer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GainMode extends Enum {
        public static final enum GainMode AUTO;
        public static final enum GainMode HIGH;
        public static final enum GainMode LOW;
        public static final enum GainMode OTHER;
        private int data;
        private static final GainMode[] kof;

        static {
        }

        private GainMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static GainMode find(int v) {
        }

        public int value() {
        }

        public static GainMode valueOf(String s) {
        }

        public static GainMode[] values() {
            return (GainMode[])GainMode.kof.clone();
        }
    }

    public DataCameraTauParamGainMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GainMode dataCameraTauParamGainMode$GainMode0) {
    }

    public GainMode getGainMode() {
    }
}

