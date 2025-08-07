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

public class DataCameraSetFocusParam extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ZoomMode extends Enum {
        public static final enum ZoomMode CONTINUOUS;
        public static final enum ZoomMode POSITION;
        public static final enum ZoomMode STEP;
        private int data;
        private static final ZoomMode[] kll;

        static {
        }

        private ZoomMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ZoomMode find(int v) {
        }

        public int value() {
        }

        public static ZoomMode valueOf(String s) {
        }

        public static ZoomMode[] values() {
        }
    }

    private static DataCameraSetFocusParam kkW;
    private boolean kkX;
    private ZoomMode kkY;
    private boolean kkZ;
    private float kla;
    private float klb;
    private boolean klc;
    private int kld;
    private boolean kle;
    private ZoomMode klf;
    private boolean klg;
    private float klh;
    private float kli;
    private boolean klj;
    private int klk;

    static {
    }

    public DataCameraSetFocusParam JS(int v) {
    }

    public DataCameraSetFocusParam JT(int v) {
    }

    public DataCameraSetFocusParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomMode dataCameraSetFocusParam$ZoomMode0) {
    }

    public DataCameraSetFocusParam Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomMode dataCameraSetFocusParam$ZoomMode0) {
    }

    public DataCameraSetFocusParam cS(float f) {
    }

    public DataCameraSetFocusParam cT(float f) {
    }

    public DataCameraSetFocusParam cU(float f) {
    }

    public DataCameraSetFocusParam cV(float f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float dqI() {
    }

    public float dqJ() {
    }

    public static DataCameraSetFocusParam getInstance() {
    }

    public DataCameraSetFocusParam rf(boolean z) {
        this.kkX = z;
        return this;
    }

    public DataCameraSetFocusParam rg(boolean z) {
        this.kkZ = z;
        return this;
    }

    public DataCameraSetFocusParam rh(boolean z) {
        this.klc = z;
        return this;
    }

    public DataCameraSetFocusParam ri(boolean z) {
        this.kle = z;
        return this;
    }

    public DataCameraSetFocusParam rj(boolean z) {
        this.klg = z;
        return this;
    }

    public DataCameraSetFocusParam rk(boolean z) {
    }

    public void start() {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CAMERA.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.CAMERA.value();
        sendPack0.cmdId = CmdIdType.SetZoomParams.value();
        super.start(sendPack0);
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

