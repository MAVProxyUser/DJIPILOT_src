package dji.midware.data.model.P3;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DataModule4GCardType extends Enum {
    public static final enum DataModule4GCardType HUAWEI;
    public static final enum DataModule4GCardType NODATA;
    public static final enum DataModule4GCardType NOTIO;
    public static final enum DataModule4GCardType UNKNOWN;
    public static final enum DataModule4GCardType VERIZON;
    public static final enum DataModule4GCardType ZTE;
    private static final DataModule4GCardType[] kxw;
    private int mValue;

    static {
    }

    private DataModule4GCardType(String s, int v, int v1) {
    }

    public static DataModule4GCardType find(int v) {
        DataModule4GCardType dataModule4GCardType0 = DataModule4GCardType.UNKNOWN;
        DataModule4GCardType[] arr_dataModule4GCardType = DataModule4GCardType.values();
        for(int v1 = 0; v1 < arr_dataModule4GCardType.length; ++v1) {
            DataModule4GCardType dataModule4GCardType1 = arr_dataModule4GCardType[v1];
            if(dataModule4GCardType1.mValue == v) {
                return dataModule4GCardType1;
            }
        }
        return dataModule4GCardType0;
    }

    public static DataModule4GCardType valueOf(String s) {
    }

    public static DataModule4GCardType[] values() {
    }
}

