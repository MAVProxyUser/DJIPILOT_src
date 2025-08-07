package dji.midware.data.model.P3;

public class DataCameraTauFFCMode extends DataCameraTauParamer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FFCMode extends Enum {
        public static final enum FFCMode AUTO;
        public static final enum FFCMode MANUAL;
        public static final enum FFCMode OTHER;
        private int data;
        private static final FFCMode[] kod;

        static {
        }

        private FFCMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FFCMode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FFCMode valueOf(String s) {
        }

        public static FFCMode[] values() {
        }
    }

    public DataCameraTauFFCMode() {
        this.kol = ParamCmd.FFC_MODE;
    }

    public DataCameraTauFFCMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FFCMode dataCameraTauFFCMode$FFCMode0) {
    }

    public FFCMode dqU() {
    }
}

