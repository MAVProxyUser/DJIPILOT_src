package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushSDRNfParams extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DisLossEvent extends Enum {
        private static final DisLossEvent[] $VALUES;
        public static final enum DisLossEvent GROUND_INTERFERED;
        public static final enum DisLossEvent NONE;
        public static final enum DisLossEvent SIGNAL_BLOCK;
        public static final enum DisLossEvent UAV_INTERFERED;
        private int value;

        static {
        }

        private DisLossEvent(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DisLossEvent find(int v) {
        }

        public int value() {
        }

        public static DisLossEvent valueOf(String s) {
            return (DisLossEvent)Enum.valueOf(DisLossEvent.class, s);
        }

        public static DisLossEvent[] values() {
        }
    }

    private static DataOsdGetPushSDRNfParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int get1KmOffset() {
    }

    public DisLossEvent getDisLossInd() {
    }

    public int getDlPwrAccu() {
        return (int)(((Integer)this.get(6, 1, Integer.class)));
    }

    public static DataOsdGetPushSDRNfParams getInstance() {
    }

    public int getMaxNf10M() {
    }

    public int getMaxNf20M() {
        return (int)(((Integer)this.get(7, 2, Integer.class)));
    }

    public int getMaxNf40M() {
    }

    public int getMinNf10M() {
    }

    public int getMinNf20M() {
    }

    public int getMinNf40M() {
    }

    public int getPathLossOffset() {
    }

    public int getRcLinkOffset() {
    }

    public int getSigBarInd() {
    }

    public int getTxPowerOffset() {
    }
}

