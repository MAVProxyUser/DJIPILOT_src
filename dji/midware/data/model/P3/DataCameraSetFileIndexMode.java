package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetFileIndexMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileIndexMode extends Enum {
        public static final enum FileIndexMode CONTINUOUS;
        public static final enum FileIndexMode RESET;
        private int data;
        private static final FileIndexMode[] kkH;

        static {
        }

        private FileIndexMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static FileIndexMode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FileIndexMode valueOf(String s) {
        }

        public static FileIndexMode[] values() {
        }
    }

    private static DataCameraSetFileIndexMode kkF;
    private FileIndexMode kkG;
    private Storage mStorage;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileIndexMode dataCameraSetFileIndexMode$FileIndexMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetFileIndexMode getInstance() {
        DataCameraSetFileIndexMode dataCameraSetFileIndexMode0;
        Class class0 = DataCameraSetFileIndexMode.class;
        synchronized(class0) {
            if(DataCameraSetFileIndexMode.kkF == null) {
                DataCameraSetFileIndexMode.kkF = new DataCameraSetFileIndexMode();
            }
            dataCameraSetFileIndexMode0 = DataCameraSetFileIndexMode.kkF;
        }
        return dataCameraSetFileIndexMode0;
    }

    public void setStorageLocation(Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CAMERA.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.CAMERA.value();
        sendPack0.cmdId = CmdIdType.SetFileIndexMode.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

