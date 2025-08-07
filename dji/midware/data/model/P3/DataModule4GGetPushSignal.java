package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataModule4GGetPushSignal extends DataBase {
    static class Holder {
        private static DataModule4GGetPushSignal INSTANCE;

        static {
        }

        static DataModule4GGetPushSignal access$000() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NetworkType extends Enum {
        private static final NetworkType[] $VALUES;
        public static final enum NetworkType DC_HSPA_PLUS_ZTE;
        public static final enum NetworkType DC_HSPA_ZTE;
        public static final enum NetworkType DC_ZTE;
        public static final enum NetworkType EDGE_ZTE;
        public static final enum NetworkType E_UTRAN;
        public static final enum NetworkType GRPS_ZTE;
        public static final enum NetworkType GSM;
        public static final enum NetworkType GSMCompact;
        public static final enum NetworkType GSM_ZTE;
        public static final enum NetworkType GSMw_EGPRS;
        public static final enum NetworkType HSDPA_ZTE;
        public static final enum NetworkType HSPA_PLUS_ZTE;
        public static final enum NetworkType HSUPA_PLUS_ZTE;
        public static final enum NetworkType HSUPA_ZTE;
        public static final enum NetworkType ILLEGAL_SERVICE_ZTE;
        public static final enum NetworkType LIMIT_SERVICE;
        public static final enum NetworkType LTE_ZTE;
        public static final enum NetworkType NO_SERVICE;
        public static final enum NetworkType UMTS_ZTE;
        public static final enum NetworkType UNKNOWN;
        public static final enum NetworkType UTRAN;
        public static final enum NetworkType UTRAN_HSPA_PLUS;
        public static final enum NetworkType UTRANw_HSDPA;
        public static final enum NetworkType UTRANw_HSDUPA;
        public static final enum NetworkType UTRANw_HSUPA;
        String mName;
        int mType;
        int mValue;

        static {
        }

        private NetworkType(String s, int v, int v1, int v2, String s1) {
        }

        public static NetworkType find(int v, int v1) {
        }

        @Override
        public String toString() {
            return this.mName;
        }

        public int value() {
            return this.mValue;
        }

        public static NetworkType valueOf(String s) {
        }

        public static NetworkType[] values() {
        }
    }

    public static final int OTHER_TYPE;
    public static final int ZTE_TYPE;

    private DataModule4GGetPushSignal() {
    }

    DataModule4GGetPushSignal(dji.midware.data.model.P3.DataModule4GGetPushSignal.1 dataModule4GGetPushSignal$10) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getBand() {
        return (int)(((Integer)this.get(10, 1, Integer.class)));
    }

    public DataModule4GCardType getCardType() {
        return DataModule4GCardType.find(((Integer)this.get(1, 1, Integer.class)).intValue());
    }

    public long getCellId() {
    }

    public static DataModule4GGetPushSignal getInstance() {
    }

    public NetworkType getNetworkType() {
    }

    public int getRSSI() {
        return (int)(((Integer)this.get(12, 1, Integer.class)));
    }

    public int getRsrp() {
    }

    public int getRsrq() {
    }

    public int getSignal() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public int getSnr() {
    }

    public int getVersion() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void notifyPushLoseIndexChanged(boolean z) {
    }

    class dji.midware.data.model.P3.DataModule4GGetPushSignal.1 {
    }

}

