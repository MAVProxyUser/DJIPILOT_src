package dji.midware.data.forbid;

public class NewNfzDesc {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NfzPositionState extends Enum {
        private static final NfzPositionState[] $VALUES;
        public static final enum NfzPositionState INSIDE_LIMIT;
        public static final enum NfzPositionState OTHER;
        public static final enum NfzPositionState OUTSIDE_CAN_ENTER;
        public static final enum NfzPositionState OUTSIDE_CAN_NOT_ENTER;
        public static final enum NfzPositionState UNDER_LIMIT;
        private int data;

        static {
        }

        private NfzPositionState(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static NfzPositionState find(int v) {
        }

        public int value() {
        }

        public static NfzPositionState valueOf(String s) {
            return (NfzPositionState)Enum.valueOf(NfzPositionState.class, s);
        }

        public static NfzPositionState[] values() {
        }
    }

    public boolean isAuthZone;
    public boolean isDrone;
    public boolean isInAvailableLicense;
    public int mAreaId;
    public float mDistance;
    public boolean mHasElevation;
    public int mHeight;
    public NfzPositionState mPosState;
    public int mSubId;

    public boolean isInvalid() {
    }
}

