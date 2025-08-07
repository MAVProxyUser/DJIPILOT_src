package dji.common.flightcontroller.rtk;

public class RTKCoordinateInfo {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RTKCoordinateType extends Enum {
        private static final RTKCoordinateType[] $VALUES;
        public static final enum RTKCoordinateType C2000;
        public static final enum RTKCoordinateType UNKNOWN;
        public static final enum RTKCoordinateType WGS84;
        public int value;

        static {
            RTKCoordinateType.C2000 = new RTKCoordinateType("C2000", 0, 0);
            RTKCoordinateType.WGS84 = new RTKCoordinateType("WGS84", 1, 1);
            RTKCoordinateType.UNKNOWN = new RTKCoordinateType("UNKNOWN", 2, 0xFF);
            RTKCoordinateType.$VALUES = new RTKCoordinateType[]{RTKCoordinateType.C2000, RTKCoordinateType.WGS84, RTKCoordinateType.UNKNOWN};
        }

        private RTKCoordinateType(String s, int v, int v1) {
        }

        public static RTKCoordinateType find(int v) {
        }

        public int getType() {
            return this.value;
        }

        public static RTKCoordinateType valueOf(String s) {
        }

        public static RTKCoordinateType[] values() {
        }
    }

    private RTKCoordinateType rtkCoordinateType;
    private ReferenceStationSource rtkSignal;

    public RTKCoordinateInfo() {
    }

    public RTKCoordinateInfo(ReferenceStationSource referenceStationSource0, RTKCoordinateType rTKCoordinateInfo$RTKCoordinateType0) {
        this.rtkSignal = referenceStationSource0;
        this.rtkCoordinateType = rTKCoordinateInfo$RTKCoordinateType0;
    }

    public RTKCoordinateType getRtkCoordinateType() {
        return this.rtkCoordinateType;
    }

    public ReferenceStationSource getRtkSignal() {
        return this.rtkSignal;
    }

    @Override
    public String toString() {
    }
}

