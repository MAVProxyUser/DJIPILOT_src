package dji.midware.data.model.P3;

public class DataCameraTauParamROI extends DataCameraTauParamer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ROIType extends Enum {
        public static final enum ROIType FULL;
        public static final enum ROIType OTHER;
        public static final enum ROIType SKY_EXCLUDED_33;
        public static final enum ROIType SKY_EXCLUDED_50;
        private int data;
        private static final ROIType[] kog;

        static {
        }

        private ROIType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ROIType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ROIType valueOf(String s) {
        }

        public static ROIType[] values() {
        }
    }

    public DataCameraTauParamROI Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ROIType dataCameraTauParamROI$ROIType0) {
    }

    public ROIType dqY() {
        return this._recData == null || this._recData.length <= 0 ? ROIType.FULL : ROIType.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }
}

