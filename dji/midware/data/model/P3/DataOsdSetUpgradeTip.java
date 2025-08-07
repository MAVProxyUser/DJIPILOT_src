package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetUpgradeTip extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UPGRADETIP extends Enum {
        public static final enum UPGRADETIP FAIL;
        public static final enum UPGRADETIP START;
        public static final enum UPGRADETIP SUCCESS;
        private int data;
        private static final UPGRADETIP[] kAA;

        static {
        }

        private UPGRADETIP(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static UPGRADETIP find(int v) {
        }

        public int value() {
        }

        public static UPGRADETIP valueOf(String s) {
            return (UPGRADETIP)Enum.valueOf(UPGRADETIP.class, s);
        }

        public static UPGRADETIP[] values() {
        }
    }

    private static DataOsdSetUpgradeTip kAy;
    private UPGRADETIP kAz;

    static {
    }

    public DataOsdSetUpgradeTip Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UPGRADETIP dataOsdSetUpgradeTip$UPGRADETIP0) {
        this.kAz = dataOsdSetUpgradeTip$UPGRADETIP0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.kAz.value();
    }

    public static DataOsdSetUpgradeTip getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

