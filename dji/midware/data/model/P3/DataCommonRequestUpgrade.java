package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonRequestUpgrade extends DataBase implements DJIDataSyncListener {
    public static class DJIUpgradeFileMethod implements Cloneable {
        public boolean isSupportBigPackage;
        public boolean isSupportCopyData;
        public boolean isSupportMultiFile;
        public boolean isSupportSingalFileSerial;

        @Override
        public final Object clone() {
        }

        public byte getBuffer() {
        }

        public void parse(byte b) {
        }

        public void reset() {
        }
    }

    public static class DJIUpgradeTranMethod implements Cloneable {
        public boolean isSupportFTP;
        public boolean isSupportV1;

        @Override
        public Object clone() {
        }

        public byte getBuffer() {
        }

        public void parse(byte b) {
        }

        public void reset() {
        }
    }

    private static DataCommonRequestUpgrade instance;
    private int mEncrypt;
    private int mReceiveId;
    private DeviceType mReceiveType;
    private DJIUpgradeFileMethod upgradeFileMethod;
    private DJIUpgradeTranMethod upgradeTranMethod;

    static {
    }

    public DataCommonRequestUpgrade() {
        this.mEncrypt = 0;
        this.mReceiveType = DeviceType.RC;
        this.mReceiveId = 0;
        this.upgradeTranMethod = new DJIUpgradeTranMethod();
        this.upgradeFileMethod = new DJIUpgradeFileMethod();
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonRequestUpgrade getInstance() {
    }

    public DJIUpgradeFileMethod getTranFileEntry() {
    }

    public DJIUpgradeTranMethod getTranMethodEntry() {
    }

    public DeviceType getmReceiveType() {
    }

    public DataCommonRequestUpgrade setReceiveId(int v) {
    }

    public DataCommonRequestUpgrade setReceiveType(DeviceType deviceType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public void start(DJIDataCallBack dJIDataCallBack0, int v, int v1) {
    }
}

