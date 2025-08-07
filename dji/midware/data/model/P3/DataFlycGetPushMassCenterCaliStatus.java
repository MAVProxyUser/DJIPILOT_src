package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushMassCenterCaliStatus extends DataBase {
    static class Holder {
        private static DataFlycGetPushMassCenterCaliStatus INSTANCE;

        static {
        }

        static DataFlycGetPushMassCenterCaliStatus access$000() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MassCenterCaliExitReason extends Enum {
        private static final MassCenterCaliExitReason[] $VALUES;
        public static final enum MassCenterCaliExitReason FAIL_BIG_WIND;
        public static final enum MassCenterCaliExitReason FAIL_NOT_IN_HOVER;
        public static final enum MassCenterCaliExitReason MANNUAL_EXIT;
        public static final enum MassCenterCaliExitReason OTHER;
        public static final enum MassCenterCaliExitReason SUCCESS;
        private int mValue;

        static {
        }

        private MassCenterCaliExitReason(String s, int v, int v1) {
        }

        static MassCenterCaliExitReason find(int v) {
            MassCenterCaliExitReason dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason0 = MassCenterCaliExitReason.OTHER;
            MassCenterCaliExitReason[] arr_dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason = MassCenterCaliExitReason.values();
            for(int v1 = 0; v1 < arr_dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason.length; ++v1) {
                MassCenterCaliExitReason dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason1 = arr_dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason[v1];
                if(dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason1.mValue == v) {
                    return dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason1;
                }
            }
            return dataFlycGetPushMassCenterCaliStatus$MassCenterCaliExitReason0;
        }

        public int value() {
            return this.mValue;
        }

        public static MassCenterCaliExitReason valueOf(String s) {
            return (MassCenterCaliExitReason)Enum.valueOf(MassCenterCaliExitReason.class, s);
        }

        public static MassCenterCaliExitReason[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MassCenterCaliState extends Enum {
        private static final MassCenterCaliState[] $VALUES;
        public static final enum MassCenterCaliState CALCULATING;
        public static final enum MassCenterCaliState FAILED;
        public static final enum MassCenterCaliState FINISHED;
        public static final enum MassCenterCaliState OTHER;
        public static final enum MassCenterCaliState STANDBY;
        private int mValue;

        static {
            MassCenterCaliState.STANDBY = new MassCenterCaliState("STANDBY", 0, 0);
            MassCenterCaliState.CALCULATING = new MassCenterCaliState("CALCULATING", 1, 1);
            MassCenterCaliState.FINISHED = new MassCenterCaliState("FINISHED", 2, 2);
            MassCenterCaliState.FAILED = new MassCenterCaliState("FAILED", 3, 3);
            MassCenterCaliState.OTHER = new MassCenterCaliState("OTHER", 4, 0xFF);
            MassCenterCaliState.$VALUES = new MassCenterCaliState[]{MassCenterCaliState.STANDBY, MassCenterCaliState.CALCULATING, MassCenterCaliState.FINISHED, MassCenterCaliState.FAILED, MassCenterCaliState.OTHER};
        }

        private MassCenterCaliState(String s, int v, int v1) {
        }

        static MassCenterCaliState find(int v) {
        }

        public int value() {
        }

        public static MassCenterCaliState valueOf(String s) {
        }

        public static MassCenterCaliState[] values() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public MassCenterCaliExitReason getCaliExitReason() {
    }

    public MassCenterCaliState getCaliState() {
        return this.isGetted() ? MassCenterCaliState.find(((Integer)this.get(0, 1, Integer.class)).intValue()) : MassCenterCaliState.OTHER;
    }

    public static DataFlycGetPushMassCenterCaliStatus getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }
}

