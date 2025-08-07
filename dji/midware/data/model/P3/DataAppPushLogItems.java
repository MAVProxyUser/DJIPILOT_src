package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import java.util.List;

public class DataAppPushLogItems extends DataBase {
    static class Holder {
        private static final DataAppPushLogItems kil;

        static {
        }

        static DataAppPushLogItems dqw() {
            return Holder.kil;
        }
    }

    public static class LogItem {
        public int index;
        public int kim;
        public int kin;
        public String kio;
        public int kip;
        public String kiq;
        public LogItemDesc kir;

        public int dqx() {
        }

        @Override
        public boolean equals(Object object0) {
        }
    }

    public static class LogItemDesc {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class DataType extends Enum {
            public static final enum DataType Double;
            public static final enum DataType Float;
            public static final enum DataType Int16;
            public static final enum DataType Int32;
            public static final enum DataType Int64;
            public static final enum DataType Int8;
            public static final enum DataType String;
            public static final enum DataType UInt16;
            public static final enum DataType UInt32;
            public static final enum DataType UInt64;
            public static final enum DataType UInt8;
            public static final enum DataType Unknown;
            private static final DataType[] kit;
            private int size;
            private int value;

            static {
            }

            private DataType(String s, int v, int v1, int v2) {
            }

            public static DataType find(int v) {
                DataType dataAppPushLogItems$LogItemDesc$DataType0 = DataType.Unknown;
                DataType[] arr_dataAppPushLogItems$LogItemDesc$DataType = DataType.values();
                for(int v1 = 0; v1 < arr_dataAppPushLogItems$LogItemDesc$DataType.length; ++v1) {
                    DataType dataAppPushLogItems$LogItemDesc$DataType1 = arr_dataAppPushLogItems$LogItemDesc$DataType[v1];
                    if(dataAppPushLogItems$LogItemDesc$DataType1.value == v) {
                        return dataAppPushLogItems$LogItemDesc$DataType1;
                    }
                }
                return dataAppPushLogItems$LogItemDesc$DataType0;
            }

            public int size() {
            }

            public int value() {
            }

            public static DataType valueOf(String s) {
            }

            public static DataType[] values() {
            }
        }

        public byte[] data;
        public DataType kis;
        public int size;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataType dataAppPushLogItems$LogItemDesc$DataType0, String s) {
        }

        public Number getNumber() {
        }

        public String getString() {
        }
    }

    public static class UnsignedLong extends Number {
        private long mValue;

        public UnsignedLong(long v) {
            this.mValue = v;
        }

        public UnsignedLong(String s) {
            this.mValue = this.parseUnsignedLong(s, 10);
        }

        private int compareUnsigned(long v, long v1) {
        }

        @Override
        public double doubleValue() {
        }

        @Override
        public float floatValue() {
        }

        @Override
        public int intValue() {
            return Long.valueOf(this.mValue).intValue();
        }

        @Override
        public long longValue() {
        }

        private long parseUnsignedLong(String s, int v) throws NumberFormatException {
        }

        @Override
        public String toString() {
        }
    }

    private int bVJ;
    private int kij;

    private List OO000000(byte[] arr_b) {
    }

    public LogItem Wwwwww(byte[] arr_b, int v) {
    }

    public void cu(int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataAppPushLogItems getInstance() {
        return Holder.dqw();
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public int getSenderId() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public int getSenderType() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    class dji.midware.data.model.P3.DataAppPushLogItems.1 {
        static final int[] kik;

        static {
        }
    }

}

