package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataA2PushCommom extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIA2CtrlMode extends Enum {
        public static final enum DJIA2CtrlMode Atti;
        public static final enum DJIA2CtrlMode AttiCL;
        public static final enum DJIA2CtrlMode Manual;
        public static final enum DJIA2CtrlMode P_GPS;
        public static final enum DJIA2CtrlMode P_GPS_CL;
        public static final enum DJIA2CtrlMode P_GPS_HL;
        public static final enum DJIA2CtrlMode SAFE;
        private int _data;
        private static final DJIA2CtrlMode[] khY;

        static {
        }

        private DJIA2CtrlMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIA2CtrlMode find(int v) {
            DJIA2CtrlMode dataA2PushCommom$DJIA2CtrlMode0 = DJIA2CtrlMode.Manual;
            for(int v1 = 0; v1 < DJIA2CtrlMode.values().length; ++v1) {
                if(DJIA2CtrlMode.values()[v1]._equals(v)) {
                    return DJIA2CtrlMode.values()[v1];
                }
            }
            return dataA2PushCommom$DJIA2CtrlMode0;
        }

        public int value() {
        }

        public static DJIA2CtrlMode valueOf(String s) {
        }

        public static DJIA2CtrlMode[] values() {
        }
    }

    private static DataA2PushCommom khX;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dqq() {
    }

    public int dqr() {
    }

    public int dqs() {
        return (int)(((Integer)this.get(6, 4, Integer.class)));
    }

    public DJIA2CtrlMode dqt() {
    }

    public int dqu() {
    }

    public static DataA2PushCommom getInstance() {
    }

    public int getVersion() {
    }
}

