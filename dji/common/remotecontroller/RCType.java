package dji.common.remotecontroller;

import java.util.ArrayList;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RCType extends Enum {
    private static final RCType[] $VALUES;
    public static final enum RCType A;
    public static final enum RCType B;
    public static final enum RCType UNKNOWN;
    private int type;

    static {
    }

    private RCType(String s, int v, int v1) {
        super(s, v);
        this.type = v1;
    }

    public boolean _equals(int v) {
    }

    public static RCType find(int v) {
    }

    public static RCType getCurrentMode() {
    }

    public static RCType[] getTargetRcs() {
        ArrayList arrayList0 = new ArrayList();
        RCType rCType0 = RCType.getCurrentMode();
        RCType[] arr_rCType = RCType.values();
        for(int v = 0; v < arr_rCType.length; ++v) {
            RCType rCType1 = arr_rCType[v];
            if(rCType1 != rCType0 && rCType1 != RCType.UNKNOWN) {
                arrayList0.add(rCType1);
            }
        }
        return (RCType[])arrayList0.toArray(new RCType[0]);
    }

    public static boolean includeSelf(RCType[] arr_rCType) {
    }

    public static byte mapRcTypesToValue(RCType[] arr_rCType) {
    }

    public static RCType mapValueToRcType(int v) {
        RCType[] arr_rCType = RCType.mapValueToRcTypes(v);
        return arr_rCType.length <= 0 ? null : arr_rCType[0];
    }

    public static RCType[] mapValueToRcTypes(int v) {
        ArrayList arrayList0 = new ArrayList();
        RCType[] arr_rCType = RCType.values();
        for(int v1 = 0; v1 < arr_rCType.length; ++v1) {
            RCType rCType0 = arr_rCType[v1];
            if((rCType0.value() & v) != 0 && rCType0 != RCType.UNKNOWN) {
                arrayList0.add(rCType0);
            }
        }
        return (RCType[])arrayList0.toArray(new RCType[0]);
    }

    public int value() {
    }

    public static RCType valueOf(String s) {
        return (RCType)Enum.valueOf(RCType.class, s);
    }

    public static RCType[] values() {
        return (RCType[])RCType.$VALUES.clone();
    }
}

