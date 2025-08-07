package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdGetPushChannalStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CHANNEL_STATUS extends Enum {
        private static final CHANNEL_STATUS[] $VALUES;
        public static final enum CHANNEL_STATUS Excellent;
        public static final enum CHANNEL_STATUS Good;
        public static final enum CHANNEL_STATUS Medium;
        public static final enum CHANNEL_STATUS OTHER;
        public static final enum CHANNEL_STATUS Poor;
        private int data;

        static {
        }

        private CHANNEL_STATUS(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static CHANNEL_STATUS find(int v) {
            CHANNEL_STATUS dataOsdGetPushChannalStatus$CHANNEL_STATUS0 = CHANNEL_STATUS.OTHER;
            for(int v1 = 0; v1 < CHANNEL_STATUS.values().length; ++v1) {
                if(CHANNEL_STATUS.values()[v1]._equals(v)) {
                    return CHANNEL_STATUS.values()[v1];
                }
            }
            return dataOsdGetPushChannalStatus$CHANNEL_STATUS0;
        }

        public int value() {
        }

        public static CHANNEL_STATUS valueOf(String s) {
        }

        public static CHANNEL_STATUS[] values() {
        }
    }

    private static DataOsdGetPushChannalStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CHANNEL_STATUS getChannelStatus() {
        return this._recData == null || this._recData.length == 0 ? CHANNEL_STATUS.OTHER : CHANNEL_STATUS.find(((Integer)this.get(0, 1, Integer.class)).intValue());
    }

    public static DataOsdGetPushChannalStatus getInstance() {
    }
}

