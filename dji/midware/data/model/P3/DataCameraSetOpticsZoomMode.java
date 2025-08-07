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

public class DataCameraSetOpticsZoomMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OpticsZommMode extends Enum {
        public static final enum OpticsZommMode CONTINUOUS;
        public static final enum OpticsZommMode OTHER;
        public static final enum OpticsZommMode SETZOOM;
        public static final enum OpticsZommMode STOPZOOM;
        private static final OpticsZommMode[] klT;
        private int mCmd;

        static {
            OpticsZommMode.CONTINUOUS = new OpticsZommMode("CONTINUOUS", 0, 1);
            OpticsZommMode.SETZOOM = new OpticsZommMode("SETZOOM", 1, 2);
            OpticsZommMode.STOPZOOM = new OpticsZommMode("STOPZOOM", 2, 0xFF);
            OpticsZommMode.OTHER = new OpticsZommMode("OTHER", 3, 100);
            OpticsZommMode.klT = new OpticsZommMode[]{OpticsZommMode.CONTINUOUS, OpticsZommMode.SETZOOM, OpticsZommMode.STOPZOOM, OpticsZommMode.OTHER};
        }

        private OpticsZommMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static OpticsZommMode find(int v) {
        }

        public int getCmd() {
        }

        public static OpticsZommMode valueOf(String s) {
        }

        public static OpticsZommMode[] values() {
            return (OpticsZommMode[])OpticsZommMode.klT.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ZoomSpeed extends Enum {
        public static final enum ZoomSpeed FAST;
        public static final enum ZoomSpeed FASTEST;
        public static final enum ZoomSpeed MID;
        public static final enum ZoomSpeed MIDFAST;
        public static final enum ZoomSpeed MIDSLOW;
        public static final enum ZoomSpeed OTHER;
        public static final enum ZoomSpeed SLOW;
        public static final enum ZoomSpeed SLOWEST;
        private static final ZoomSpeed[] klU;
        private int mCmd;

        static {
        }

        private ZoomSpeed(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ZoomSpeed find(int v) {
        }

        public int getCmd() {
            return this.mCmd;
        }

        public static ZoomSpeed valueOf(String s) {
            return (ZoomSpeed)Enum.valueOf(ZoomSpeed.class, s);
        }

        public static ZoomSpeed[] values() {
        }
    }

    private static final String TAG;
    private int arg1;
    private int arg2;
    private static DataCameraSetOpticsZoomMode klQ;
    private OpticsZommMode klR;
    private ZoomSpeed klS;

    static {
    }

    public DataCameraSetOpticsZoomMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OpticsZommMode dataCameraSetOpticsZoomMode$OpticsZommMode0, ZoomSpeed dataCameraSetOpticsZoomMode$ZoomSpeed0, int v, int v1) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetOpticsZoomMode getInstance() {
        DataCameraSetOpticsZoomMode dataCameraSetOpticsZoomMode0;
        Class class0 = DataCameraSetOpticsZoomMode.class;
        synchronized(class0) {
            if(DataCameraSetOpticsZoomMode.klQ == null) {
                DataCameraSetOpticsZoomMode.klQ = new DataCameraSetOpticsZoomMode();
            }
            dataCameraSetOpticsZoomMode0 = DataCameraSetOpticsZoomMode.klQ;
        }
        return dataCameraSetOpticsZoomMode0;
    }

    public int getSetZoomSpeed() {
    }

    public int getZoomDirection() {
    }

    public int getZoomFocusLenthHigh() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public int getZoomType() {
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
        sendPack0.cmdId = CmdIdType.SetOpticsZoom.value();
        sendPack0.repeatTimes = 1;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

