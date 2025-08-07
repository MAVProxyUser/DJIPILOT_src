package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdRc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetCustomFuction extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class C3SDRExtCustomButton extends Enum {
        public static final enum C3SDRExtCustomButton DIAL;
        public static final enum C3SDRExtCustomButton DIAL_KEY;
        public static final enum C3SDRExtCustomButton FLYMODE;
        public static final enum C3SDRExtCustomButton FOCUS;
        public static final enum C3SDRExtCustomButton LJS;
        public static final enum C3SDRExtCustomButton PAUSE;
        public static final enum C3SDRExtCustomButton PHOTO;
        public static final enum C3SDRExtCustomButton POWER;
        public static final enum C3SDRExtCustomButton RECORD;
        public static final enum C3SDRExtCustomButton RET;
        public static final enum C3SDRExtCustomButton RJS;
        private static final C3SDRExtCustomButton[] kCU;

        static {
        }

        private C3SDRExtCustomButton(String s, int v) {
        }

        public static C3SDRExtCustomButton valueOf(String s) {
        }

        public static C3SDRExtCustomButton[] values() {
            return (C3SDRExtCustomButton[])C3SDRExtCustomButton.kCU.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJICustomType extends Enum {
        public static final enum DJICustomType AEMFSwitch;
        public static final enum DJICustomType AFMF;
        public static final enum DJICustomType AeLock;
        public static final enum DJICustomType ApertureAdd;
        public static final enum DJICustomType ApertureMinus;
        public static final enum DJICustomType Apeture;
        public static final enum DJICustomType AutoHighLight;
        public static final enum DJICustomType Battery;
        public static final enum DJICustomType BeaconOn;
        public static final enum DJICustomType CUSTOM100;
        public static final enum DJICustomType CUSTOM101;
        public static final enum DJICustomType CUSTOM102;
        public static final enum DJICustomType CUSTOM103;
        public static final enum DJICustomType CUSTOM104;
        public static final enum DJICustomType CUSTOM105;
        public static final enum DJICustomType CUSTOM106;
        public static final enum DJICustomType CUSTOM107;
        public static final enum DJICustomType CUSTOM108;
        public static final enum DJICustomType CUSTOM109;
        public static final enum DJICustomType CUSTOM150;
        public static final enum DJICustomType CUSTOM151;
        public static final enum DJICustomType CUSTOM152;
        public static final enum DJICustomType CUSTOM153;
        public static final enum DJICustomType CUSTOM154;
        public static final enum DJICustomType CUSTOM155;
        public static final enum DJICustomType CUSTOM156;
        public static final enum DJICustomType CUSTOM157;
        public static final enum DJICustomType CUSTOM158;
        public static final enum DJICustomType CUSTOM159;
        public static final enum DJICustomType CUSTOM160;
        public static final enum DJICustomType CUSTOM161;
        public static final enum DJICustomType CUSTOM162;
        public static final enum DJICustomType CUSTOM163;
        public static final enum DJICustomType CUSTOM164;
        public static final enum DJICustomType CameraSetting;
        public static final enum DJICustomType CameraZoom;
        public static final enum DJICustomType CenterFocus;
        public static final enum DJICustomType CenterMetering;
        public static final enum DJICustomType ClearRoute;
        public static final enum DJICustomType ClearTipsForConsume;
        public static final enum DJICustomType CloseDownVPS;
        public static final enum DJICustomType CloseFrontAss;
        public static final enum DJICustomType CloseRadarMap;
        public static final enum DJICustomType CloseTips;
        public static final enum DJICustomType ColorOscilloScope;
        public static final enum DJICustomType CompositionMode;
        public static final enum DJICustomType Dial;
        public static final enum DJICustomType DownVisionLight;
        public static final enum DJICustomType EV;
        public static final enum DJICustomType EnterGSMode;
        public static final enum DJICustomType EvAdd;
        public static final enum DJICustomType EvMinus;
        public static final enum DJICustomType ExitFixWing;
        public static final enum DJICustomType ExitGSMode;
        public static final enum DJICustomType FFC;
        public static final enum DJICustomType FightHubLiveVideo;
        public static final enum DJICustomType FixWing;
        public static final enum DJICustomType FlyExp;
        public static final enum DJICustomType FlyMode;
        public static final enum DJICustomType Focus;
        public static final enum DJICustomType FocusPeaking;
        public static final enum DJICustomType ForceMapSwitch;
        public static final enum DJICustomType ForeArm;
        public static final enum DJICustomType FpvPitch;
        public static final enum DJICustomType FullScreen;
        public static final enum DJICustomType GetGimbalControl;
        public static final enum DJICustomType GimbalCenter;
        public static final enum DJICustomType GimbalDirec;
        public static final enum DJICustomType GimbalDown;
        public static final enum DJICustomType GimbalDownCenter;
        public static final enum DJICustomType GimbalExp;
        public static final enum DJICustomType GimbalMode;
        public static final enum DJICustomType GimbalPitch;
        public static final enum DJICustomType GimbalPitchCenterDown;
        public static final enum DJICustomType GimbalPitchDowm;
        public static final enum DJICustomType GimbalPitchYawCenter;
        public static final enum DJICustomType GimbalRecenter;
        public static final enum DJICustomType GimbalRoll;
        public static final enum DJICustomType GimbalYaw;
        public static final enum DJICustomType GimbalYawRecenter;
        public static final enum DJICustomType GridLine;
        public static final enum DJICustomType Histogram;
        public static final enum DJICustomType IRIS;
        public static final enum DJICustomType IR_CUT;
        public static final enum DJICustomType ISO;
        public static final enum DJICustomType IndexShutterISOSwitch;
        public static final enum DJICustomType JoyStickFly;
        public static final enum DJICustomType LiveViewExpand;
        public static final enum DJICustomType MapSwitch;
        public static final enum DJICustomType MasterSlaveGroup;
        public static final enum DJICustomType MenuSetting;
        public static final enum DJICustomType NOT_DEFINED;
        public static final enum DJICustomType Navigation;
        public static final enum DJICustomType Navigation1;
        public static final enum DJICustomType Navigation2;
        public static final enum DJICustomType NetworkMode;
        public static final enum DJICustomType OTHER;
        public static final enum DJICustomType OnBoardInterfaceFour;
        public static final enum DJICustomType OnBoardInterfaceOne;
        public static final enum DJICustomType OnBoardInterfaceThree;
        public static final enum DJICustomType OnBoardInterfaceTwo;
        public static final enum DJICustomType OnBoardInterfaceZero;
        public static final enum DJICustomType OneKeyTakeOffLanding;
        public static final enum DJICustomType OverExposure;
        public static final enum DJICustomType PALETTE_SWITCH;
        public static final enum DJICustomType Pause;
        public static final enum DJICustomType PlayBack;
        public static final enum DJICustomType PointFocus;
        public static final enum DJICustomType QuickCircle;
        public static final enum DJICustomType QuickSetting;
        public static final enum DJICustomType Record;
        public static final enum DJICustomType Return;
        public static final enum DJICustomType ReviewWarning;
        public static final enum DJICustomType SHUT;
        public static final enum DJICustomType Shoot;
        public static final enum DJICustomType SmartGear;
        public static final enum DJICustomType Spotlight;
        public static final enum DJICustomType SwitchFrequence;
        public static final enum DJICustomType SwitchGimbalFpv;
        public static final enum DJICustomType SwitchGimbalMode;
        public static final enum DJICustomType SwitchGimbalView1;
        public static final enum DJICustomType SwitchGimbalView2;
        public static final enum DJICustomType SwitchGimbalView3;
        public static final enum DJICustomType SwitchIRAndVL;
        public static final enum DJICustomType SwitchWideZoom;
        public static final enum DJICustomType TemperatureAlert;
        public static final enum DJICustomType Thermometric;
        public static final enum DJICustomType TorsGyro;
        public static final enum DJICustomType Transformation;
        public static final enum DJICustomType UpdateHomeDrone;
        public static final enum DJICustomType UpdateHomeRC;
        public static final enum DJICustomType UpdateHomeStartFly;
        public static final enum DJICustomType VertVelocity;
        public static final enum DJICustomType Vision1;
        public static final enum DJICustomType Vision2;
        public static final enum DJICustomType VisionSwitch;
        private int data;
        private static final DJICustomType[] kCV;

        static {
        }

        private DJICustomType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJICustomType find(int v) {
        }

        public static DJICustomType find(String s) {
        }

        public int value() {
        }

        public static DJICustomType valueOf(String s) {
        }

        public static DJICustomType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ProCustomButton extends Enum {
        public static final enum ProCustomButton APER;
        public static final enum ProCustomButton BA;
        public static final enum ProCustomButton BB;
        public static final enum ProCustomButton BC;
        public static final enum ProCustomButton BD;
        public static final enum ProCustomButton BE;
        public static final enum ProCustomButton BF;
        public static final enum ProCustomButton BG;
        public static final enum ProCustomButton BH;
        public static final enum ProCustomButton C1;
        public static final enum ProCustomButton C1_AND_FIVE_D_DOWN;
        public static final enum ProCustomButton C1_AND_FIVE_D_LEFT;
        public static final enum ProCustomButton C1_AND_FIVE_D_RIGHT;
        public static final enum ProCustomButton C1_AND_FIVE_D_UP;
        public static final enum ProCustomButton C2;
        public static final enum ProCustomButton C2_AND_FIVE_D_DOWN;
        public static final enum ProCustomButton C2_AND_FIVE_D_LEFT;
        public static final enum ProCustomButton C2_AND_FIVE_D_RIGHT;
        public static final enum ProCustomButton C2_AND_FIVE_D_UP;
        public static final enum ProCustomButton C3;
        public static final enum ProCustomButton C4;
        public static final enum ProCustomButton FIVE_D_DOWN;
        public static final enum ProCustomButton FIVE_D_LEFT;
        public static final enum ProCustomButton FIVE_D_PRESSED;
        public static final enum ProCustomButton FIVE_D_RIGHT;
        public static final enum ProCustomButton FIVE_D_UP;
        public static final enum ProCustomButton ISO;
        public static final enum ProCustomButton LS;
        public static final enum ProCustomButton LW;
        public static final enum ProCustomButton Menu;
        public static final enum ProCustomButton RS;
        public static final enum ProCustomButton RW;
        public static final enum ProCustomButton SET;
        public static final enum ProCustomButton SHUT;
        public static final enum ProCustomButton TD;
        private static final ProCustomButton[] kCW;

        static {
        }

        private ProCustomButton(String s, int v) {
            super(s, v);
        }

        public static ProCustomButton find(String s) {
        }

        public static int findIndex(ProCustomButton dataRcSetCustomFuction$ProCustomButton0) {
        }

        public static ProCustomButton valueOf(String s) {
            return (ProCustomButton)Enum.valueOf(ProCustomButton.class, s);
        }

        public static ProCustomButton[] values() {
            return (ProCustomButton[])ProCustomButton.kCW.clone();
        }
    }

    private static DataRcSetCustomFuction kCP;
    private int kCQ;
    private int kCR;
    private int kCS;
    private byte[] kCT;

    static {
    }

    public DataRcSetCustomFuction Pf(int v) {
    }

    public DataRcSetCustomFuction Pg(int v) {
    }

    public DataRcSetCustomFuction Ph(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProCustomButton dataRcSetCustomFuction$ProCustomButton0) {
        if(dataRcSetCustomFuction$ProCustomButton0 != ProCustomButton.LW && dataRcSetCustomFuction$ProCustomButton0 != ProCustomButton.RW) {
            return;
        }
        ProCustomButton[] arr_dataRcSetCustomFuction$ProCustomButton = ProCustomButton.values();
        int v1 = -1;
        int v2 = -1;
        for(int v = 0; v < arr_dataRcSetCustomFuction$ProCustomButton.length; ++v) {
            if(arr_dataRcSetCustomFuction$ProCustomButton[v] == ProCustomButton.LW) {
                v1 = v;
            }
            else if(arr_dataRcSetCustomFuction$ProCustomButton[v] == ProCustomButton.RW) {
                v2 = v;
            }
        }
        if(v1 != -1 && v2 != -1) {
            if(dataRcSetCustomFuction$ProCustomButton0 == ProCustomButton.LW) {
                this.kCT[v2] = (byte)(DJICustomType.GimbalPitch.value() + DJICustomType.GimbalYaw.value() - this.kCT[v1]);
                return;
            }
            if(dataRcSetCustomFuction$ProCustomButton0 == ProCustomButton.RW) {
                this.kCT[v1] = (byte)(DJICustomType.GimbalPitch.value() + DJICustomType.GimbalYaw.value() - this.kCT[v2]);
            }
        }
    }

    public DataRcSetCustomFuction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProCustomButton dataRcSetCustomFuction$ProCustomButton0) {
        ProCustomButton[] arr_dataRcSetCustomFuction$ProCustomButton = ProCustomButton.values();
        for(int v = 0; v < arr_dataRcSetCustomFuction$ProCustomButton.length; ++v) {
            if(arr_dataRcSetCustomFuction$ProCustomButton[v] == dataRcSetCustomFuction$ProCustomButton0) {
                this.kCT[v] = (byte)DJICustomType.OTHER.value();
                return this;
            }
        }
        return this;
    }

    public DataRcSetCustomFuction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProCustomButton dataRcSetCustomFuction$ProCustomButton0, int v) {
        ProCustomButton[] arr_dataRcSetCustomFuction$ProCustomButton = ProCustomButton.values();
        byte[] arr_b = new byte[arr_dataRcSetCustomFuction$ProCustomButton.length];
        for(int v1 = 0; v1 < arr_dataRcSetCustomFuction$ProCustomButton.length; ++v1) {
            arr_b[v1] = arr_dataRcSetCustomFuction$ProCustomButton[v1] == dataRcSetCustomFuction$ProCustomButton0 ? ((byte)v) : -1;
        }
        this.kCT = arr_b;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataRcSetCustomFuction$ProCustomButton0);
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetCustomFuction getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.RC.value();
        sendPack0.cmdId = CmdIdType.SetCustomFuction.value();
        sendPack0.data = this.getSendData();
        sendPack0.iYL = 1000;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

