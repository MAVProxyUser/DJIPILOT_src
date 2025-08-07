package dji.midware.data.model.P3;

public class DataOnBoardSDKSetNavigationLEDParams extends DataOnBoardSDKSetAccessoryCommonParams {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamType extends Enum {
        public static final enum ParamType FLICKER_FREQUENCY;
        public static final enum ParamType ON_OFF;
        public static final enum ParamType POWER;
        private static final ParamType[] kyP;
        private final int mValue;

        static {
        }

        private ParamType(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public int value() {
        }

        public static ParamType valueOf(String s) {
        }

        public static ParamType[] values() {
        }
    }

    private int cMw;

    @Override  // dji.midware.data.model.P3.DataOnBoardSDKSetAccessoryCommonParams
    public DataOnBoardSDKSetAccessoryCommonParams Od(int v) {
        return this.Of(v);
    }

    public DataOnBoardSDKSetNavigationLEDParams Oe(int v) {
    }

    public DataOnBoardSDKSetNavigationLEDParams Of(int v) {
        this.kyL = v;
        return this;
    }

    @Override  // dji.midware.data.model.P3.DataOnBoardSDKSetAccessoryCommonParams
    protected byte[] dvG() {
    }
}

