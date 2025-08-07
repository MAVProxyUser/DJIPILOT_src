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

public class DataCameraSetDisplayModeOfXT2 extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdID extends Enum {
        public static final enum CmdID BLENDING_CMD;
        public static final enum CmdID DISPLAY_MODE_CMD;
        public static final enum CmdID HO_POSITION_CMD;
        public static final enum CmdID OTHER;
        public static final enum CmdID PIP_MODE_CMD;
        public static final enum CmdID VE_POSITION_CMD;
        private int data;
        private static final CmdID[] kkk;

        static {
        }

        private CmdID(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static CmdID find(int v) {
        }

        public int value() {
        }

        public static CmdID valueOf(String s) {
        }

        public static CmdID[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DisplayMode extends Enum {
        public static final enum DisplayMode BLENDING;
        public static final enum DisplayMode IR_ONLY;
        public static final enum DisplayMode OTHER;
        public static final enum DisplayMode PIP;
        public static final enum DisplayMode VISIBLE_ONLY;
        private int data;
        private static final DisplayMode[] kkl;

        static {
        }

        private DisplayMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static DisplayMode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static DisplayMode valueOf(String s) {
        }

        public static DisplayMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PIPMode extends Enum {
        public static final enum PIPMode IR_CENTER;
        public static final enum PIPMode IR_CENTER_BOTTOM;
        public static final enum PIPMode IR_CENTER_LEFT;
        public static final enum PIPMode IR_CENTER_RIGHT;
        public static final enum PIPMode IR_CENTER_TOP;
        public static final enum PIPMode IR_LEFT_BOTTOM;
        public static final enum PIPMode IR_LEFT_TOP;
        public static final enum PIPMode IR_RIGHT_BOTTOM;
        public static final enum PIPMode IR_RIGHT_TOP;
        public static final enum PIPMode LINK_UP;
        public static final enum PIPMode OTHER;
        public static final enum PIPMode SIDE_BY_SIDE;
        private int data;
        private static final PIPMode[] kkm;

        static {
        }

        private PIPMode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static PIPMode find(int v) {
        }

        public int value() {
        }

        public static PIPMode valueOf(String s) {
        }

        public static PIPMode[] values() {
        }
    }

    private int horizontalPosition;
    private DisplayMode kkf;
    private PIPMode kkg;
    private int kkh;
    private CmdID kki;
    private static DataCameraSetDisplayModeOfXT2 kkj;
    private int verticalPosition;

    static {
    }

    private DataCameraSetDisplayModeOfXT2() {
        this.kkf = DisplayMode.PIP;
        this.kkg = PIPMode.IR_RIGHT_BOTTOM;
        this.kkh = 0;
        this.horizontalPosition = 0;
        this.verticalPosition = 0;
        this.kki = CmdID.OTHER;
    }

    public void JG(int v) {
    }

    public void JH(int v) {
        this.verticalPosition = v;
        this.kki = CmdID.VE_POSITION_CMD;
    }

    public void JI(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMode dataCameraSetDisplayModeOfXT2$DisplayMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PIPMode dataCameraSetDisplayModeOfXT2$PIPMode0) {
        this.kkg = dataCameraSetDisplayModeOfXT2$PIPMode0;
        this.kki = CmdID.PIP_MODE_CMD;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[3];
        this._sendData[0] = -104;
        this._sendData[1] = (byte)this.kki.value();
        if(this.kki == CmdID.DISPLAY_MODE_CMD) {
            this._sendData[2] = (byte)this.kkf.value();
            return;
        }
        if(this.kki == CmdID.PIP_MODE_CMD) {
            this._sendData[2] = (byte)this.kkg.value();
            return;
        }
        if(this.kki == CmdID.BLENDING_CMD) {
            this._sendData[2] = (byte)this.kkh;
            return;
        }
        if(this.kki == CmdID.VE_POSITION_CMD) {
            this._sendData[2] = (byte)this.verticalPosition;
            return;
        }
        if(this.kki == CmdID.HO_POSITION_CMD) {
            this._sendData[2] = (byte)this.horizontalPosition;
        }
    }

    public static DataCameraSetDisplayModeOfXT2 getInstance() {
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
        sendPack0.cmdId = CmdIdType.TauParam.value();
        sendPack0.iYL = 2000;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

