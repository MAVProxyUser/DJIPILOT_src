package dji.midware.component;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import dji.log.DJILog;
import dji.midware.ble.BLE.BLEEvent;
import dji.midware.component.basestation.DJIBaseStationDetectHelper;
import dji.midware.component.battery.DJIBatteryDetectHelper;
import dji.midware.component.camera.DJICameraDetectHelper;
import dji.midware.component.camera.DJIGimbalDetectHelper;
import dji.midware.component.camera.DJIPayloadDetectHelper;
import dji.midware.component.rc.DJIRcDetectHelper;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.Dpad.DpadProductManager;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.Event;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCenterPushBatteryBoxInfo;
import dji.midware.data.model.P3.DataGimbalGetPushType.DJIGimbalType;
import dji.midware.data.model.P3.DataGimbalGetPushType;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushPowerStatus;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData.SmartBatteryType;
import dji.midware.data.model.common.DataPushPayLoadStatusUtils.PayloadNeedReloadEvent;
import dji.midware.link.DJILinkDaemonService;
import dji.midware.link.DJILinkType;
import dji.midware.util.DjiSharedPreferencesManager;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIComponentManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BaseStationType extends Enum {
        public static final enum BaseStationType DRTK2;
        public static final enum BaseStationType None;
        public static final enum BaseStationType Unknown;
        private static final BaseStationType[] kbR;

        static {
            BaseStationType.None = new BaseStationType("None", 0);
            BaseStationType.DRTK2 = new BaseStationType("DRTK2", 1);
            BaseStationType.Unknown = new BaseStationType("Unknown", 2);
            BaseStationType.kbR = new BaseStationType[]{BaseStationType.None, BaseStationType.DRTK2, BaseStationType.Unknown};
        }

        private BaseStationType(String s, int v) {
        }

        public static BaseStationType valueOf(String s) {
            return (BaseStationType)Enum.valueOf(BaseStationType.class, s);
        }

        public static BaseStationType[] values() {
            return (BaseStationType[])BaseStationType.kbR.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BatteryBoxComponentType extends Enum {
        public static final enum BatteryBoxComponentType None;
        public static final enum BatteryBoxComponentType SLOT_NUM_12;
        public static final enum BatteryBoxComponentType Unknown;
        private static final BatteryBoxComponentType[] kbS;

        static {
        }

        private BatteryBoxComponentType(String s, int v) {
        }

        public static BatteryBoxComponentType valueOf(String s) {
            return (BatteryBoxComponentType)Enum.valueOf(BatteryBoxComponentType.class, s);
        }

        public static BatteryBoxComponentType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CameraComponentType extends Enum {
        public static final enum CameraComponentType FoldingDroneS;
        public static final enum CameraComponentType FoldingDroneX;
        public static final enum CameraComponentType GD600;
        public static final enum CameraComponentType GD610DualLightCamera;
        public static final enum CameraComponentType GD610TripleLightCamera;
        public static final enum CameraComponentType None;
        public static final enum CameraComponentType P3c;
        public static final enum CameraComponentType P3s;
        public static final enum CameraComponentType P3w;
        public static final enum CameraComponentType P3x;
        public static final enum CameraComponentType P4;
        public static final enum CameraComponentType P4M;
        public static final enum CameraComponentType P4P;
        public static final enum CameraComponentType P4S;
        public static final enum CameraComponentType PayloadCamera;
        public static final enum CameraComponentType Spark;
        public static final enum CameraComponentType TAU336;
        public static final enum CameraComponentType TAU640;
        public static final enum CameraComponentType Unknow;
        public static final enum CameraComponentType WM230;
        public static final enum CameraComponentType WM240;
        public static final enum CameraComponentType WM240Hasselblad;
        public static final enum CameraComponentType WM245;
        public static final enum CameraComponentType WM245DualLightCamera;
        public static final enum CameraComponentType WM247;
        public static final enum CameraComponentType X3;
        public static final enum CameraComponentType X4S;
        public static final enum CameraComponentType X5;
        public static final enum CameraComponentType X5R;
        public static final enum CameraComponentType X5S;
        public static final enum CameraComponentType X7;
        public static final enum CameraComponentType XT2;
        public static final enum CameraComponentType XTI;
        public static final enum CameraComponentType Z3;
        private static final CameraComponentType[] kbT;

        static {
        }

        private CameraComponentType(String s, int v) {
        }

        public static CameraComponentType valueOf(String s) {
        }

        public static CameraComponentType[] values() {
            return (CameraComponentType[])CameraComponentType.kbT.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GimbalComponentType extends Enum {
        public static final enum GimbalComponentType FoldingDroneGimbal;
        public static final enum GimbalComponentType GD600Gimbal;
        public static final enum GimbalComponentType GD610Gimbal;
        public static final enum GimbalComponentType GD620;
        public static final enum GimbalComponentType None;
        public static final enum GimbalComponentType OSMO_2;
        public static final enum GimbalComponentType PayloadGimbal;
        public static final enum GimbalComponentType Ronin;
        public static final enum GimbalComponentType TP1810;
        public static final enum GimbalComponentType Unknow;
        public static final enum GimbalComponentType X4sGimbal;
        public static final enum GimbalComponentType X5sGimbal;
        public static final enum GimbalComponentType X7Gimbal;
        public static final enum GimbalComponentType X9Gimbal;
        public static final enum GimbalComponentType XT2;
        public static final enum GimbalComponentType XtGimbal;
        private static final GimbalComponentType[] kbU;

        static {
            GimbalComponentType.None = new GimbalComponentType("None", 0);
            GimbalComponentType.Ronin = new GimbalComponentType("Ronin", 1);
            GimbalComponentType.X5sGimbal = new GimbalComponentType("X5sGimbal", 2);
            GimbalComponentType.X4sGimbal = new GimbalComponentType("X4sGimbal", 3);
            GimbalComponentType.XtGimbal = new GimbalComponentType("XtGimbal", 4);
            GimbalComponentType.GD600Gimbal = new GimbalComponentType("GD600Gimbal", 5);
            GimbalComponentType.FoldingDroneGimbal = new GimbalComponentType("FoldingDroneGimbal", 6);
            GimbalComponentType.X7Gimbal = new GimbalComponentType("X7Gimbal", 7);
            GimbalComponentType.X9Gimbal = new GimbalComponentType("X9Gimbal", 8);
            GimbalComponentType.PayloadGimbal = new GimbalComponentType("PayloadGimbal", 9);
            GimbalComponentType.OSMO_2 = new GimbalComponentType("OSMO_2", 10);
            GimbalComponentType.GD610Gimbal = new GimbalComponentType("GD610Gimbal", 11);
            GimbalComponentType.GD620 = new GimbalComponentType("GD620", 12);
            GimbalComponentType.XT2 = new GimbalComponentType("XT2", 13);
            GimbalComponentType.TP1810 = new GimbalComponentType("TP1810", 14);
            GimbalComponentType.Unknow = new GimbalComponentType("Unknow", 15);
            GimbalComponentType.kbU = new GimbalComponentType[]{GimbalComponentType.None, GimbalComponentType.Ronin, GimbalComponentType.X5sGimbal, GimbalComponentType.X4sGimbal, GimbalComponentType.XtGimbal, GimbalComponentType.GD600Gimbal, GimbalComponentType.FoldingDroneGimbal, GimbalComponentType.X7Gimbal, GimbalComponentType.X9Gimbal, GimbalComponentType.PayloadGimbal, GimbalComponentType.OSMO_2, GimbalComponentType.GD610Gimbal, GimbalComponentType.GD620, GimbalComponentType.XT2, GimbalComponentType.TP1810, GimbalComponentType.Unknow};
        }

        private GimbalComponentType(String s, int v) {
            super(s, v);
        }

        public static GimbalComponentType valueOf(String s) {
        }

        public static GimbalComponentType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PayloadComponentType extends Enum {
        public static final enum PayloadComponentType None;
        public static final enum PayloadComponentType SkyPort1;
        public static final enum PayloadComponentType SkyPort2;
        private static final PayloadComponentType[] kbV;

        static {
        }

        private PayloadComponentType(String s, int v) {
        }

        public static PayloadComponentType valueOf(String s) {
        }

        public static PayloadComponentType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlatformType extends Enum {
        public static final enum PlatformType A2;
        public static final enum PlatformType A3;
        public static final enum PlatformType FoldingDrone;
        public static final enum PlatformType Inspire;
        public static final enum PlatformType Inspire2;
        public static final enum PlatformType M100;
        public static final enum PlatformType M200;
        public static final enum PlatformType M210;
        public static final enum PlatformType M210RTK;
        public static final enum PlatformType M600;
        public static final enum PlatformType M600Pro;
        public static final enum PlatformType N3;
        public static final enum PlatformType None;
        public static final enum PlatformType OSMO;
        public static final enum PlatformType OSMOMobile;
        public static final enum PlatformType P3c;
        public static final enum PlatformType P3s;
        public static final enum PlatformType P3w;
        public static final enum PlatformType P3x;
        public static final enum PlatformType P4;
        public static final enum PlatformType P4A;
        public static final enum PlatformType P4M;
        public static final enum PlatformType P4P;
        public static final enum PlatformType P4PSDR;
        public static final enum PlatformType P4RTK;
        public static final enum PlatformType PM420;
        public static final enum PlatformType PM420PRO;
        public static final enum PlatformType PM420PRO_RTK;
        public static final enum PlatformType PM430PRO_RTK;
        public static final enum PlatformType Spark;
        public static final enum PlatformType Unknown;
        public static final enum PlatformType WM230;
        public static final enum PlatformType WM240;
        public static final enum PlatformType WM245;
        public static final enum PlatformType WM247;
        private static final PlatformType[] kbW;

        static {
        }

        private PlatformType(String s, int v) {
        }

        public static PlatformType valueOf(String s) {
        }

        public static PlatformType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RcComponentType extends Enum {
        public static final enum RcComponentType Cendence;
        public static final enum RcComponentType CendenceSDR;
        public static final enum RcComponentType FoldingDrone;
        public static final enum RcComponentType Inspire;
        public static final enum RcComponentType Inspire2;
        public static final enum RcComponentType LB2;
        public static final enum RcComponentType None;
        public static final enum RcComponentType P3P4;
        public static final enum RcComponentType P3c;
        public static final enum RcComponentType P3w;
        public static final enum RcComponentType P4A;
        public static final enum RcComponentType P4P;
        public static final enum RcComponentType P4PSdr;
        public static final enum RcComponentType P4RTK;
        public static final enum RcComponentType PM430;
        public static final enum RcComponentType RM500;
        public static final enum RcComponentType Spark;
        public static final enum RcComponentType Unknow;
        public static final enum RcComponentType WM230;
        public static final enum RcComponentType WM240;
        public static final enum RcComponentType WM245;
        private static final RcComponentType[] kbX;

        static {
        }

        private RcComponentType(String s, int v) {
        }

        public static RcComponentType valueOf(String s) {
        }

        public static RcComponentType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SmartBatteryComponentType extends Enum {
        public static final enum SmartBatteryComponentType MgBattery;
        public static final enum SmartBatteryComponentType None;
        public static final enum SmartBatteryComponentType Unknow;
        private static final SmartBatteryComponentType[] kbY;

        static {
        }

        private SmartBatteryComponentType(String s, int v) {
        }

        public static SmartBatteryComponentType valueOf(String s) {
        }

        public static SmartBatteryComponentType[] values() {
        }
    }

    class UpdateTask implements Runnable {
        final DJIComponentManager kbQ;
        private int[] kbZ;
        private int kca;
        private long kcb;

        private UpdateTask(DJIComponentManager dJIComponentManager0) {
        }

        UpdateTask(DJIComponentManager dJIComponentManager0, dji.midware.component.DJIComponentManager.1 dJIComponentManager$10) {
        }

        public boolean dog() {
        }

        public boolean isRunning() {
        }

        public void reset() {
        }

        @Override
        public void run() {
        }

        public void start() {
        }
    }

    private static final String TAG;
    private int count;
    private static final boolean jNV;
    private CameraComponentType kbA;
    private DJICameraDetectHelper kbB;
    private SparseArray kbC;
    private DJIGimbalDetectHelper kbD;
    private SparseArray kbE;
    private DJIPayloadDetectHelper kbF;
    private SparseArray kbG;
    private GimbalComponentType kbH;
    private PayloadComponentType kbI;
    private SmartBatteryComponentType kbJ;
    private SmartBatteryComponentType kbK;
    private BatteryBoxComponentType kbL;
    private BaseStationType kbM;
    private BaseStationType kbN;
    public String kbO;
    private UpdateTask kbP;
    private final String kbp;
    private final String kbq;
    private final String kbr;
    private final String kbs;
    private final String kbt;
    private static final int kbu;
    private static DJIComponentManager kbv;
    private PlatformType kbw;
    private PlatformType kbx;
    private RcComponentType kby;
    private RcComponentType kbz;
    private Context mCtx;
    private Handler mHandler;

    static {
    }

    public CameraComponentType Ir(int v) {
    }

    public PayloadComponentType Is(int v) {
    }

    public GimbalComponentType It(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0) {
        return dJIComponentManager$PlatformType0 == PlatformType.M200 || dJIComponentManager$PlatformType0 == PlatformType.M210 || dJIComponentManager$PlatformType0 == PlatformType.M210RTK || dJIComponentManager$PlatformType0 == PlatformType.PM420 || dJIComponentManager$PlatformType0 == PlatformType.PM420PRO || dJIComponentManager$PlatformType0 == PlatformType.PM420PRO_RTK || dJIComponentManager$PlatformType0 == PlatformType.PM430PRO_RTK;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcComponentType dJIComponentManager$RcComponentType0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIComponentManager dJIComponentManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraComponentType dJIComponentManager$CameraComponentType0) {
        if(dJIComponentManager$CameraComponentType0 != null) {
            DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCtx, "DJIComponentManager_camera", dJIComponentManager$CameraComponentType0.ordinal());
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcComponentType dJIComponentManager$RcComponentType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalComponentType dJIComponentManager$GimbalComponentType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIComponentManager dJIComponentManager0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0, SparseArray sparseArray1, Object object0) {
    }

    public boolean aZM() {
    }

    public boolean acg() {
        return this.kbw != PlatformType.None;
    }

    public void destroy() {
    }

    private CameraComponentType dmA() {
        int v = DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCtx, "DJIComponentManager_camera_second", 0);
        CameraComponentType[] arr_dJIComponentManager$CameraComponentType = CameraComponentType.values();
        return v >= arr_dJIComponentManager$CameraComponentType.length ? CameraComponentType.None : arr_dJIComponentManager$CameraComponentType[v];
    }

    private GimbalComponentType dmB() {
    }

    public PlatformType dmC() {
        return this.kbw;
    }

    public PlatformType dmD() {
        return this.kbx;
    }

    public RcComponentType dmE() {
    }

    public RcComponentType dmF() {
    }

    public CameraComponentType dmG() {
    }

    public SparseArray dmH() {
    }

    public SparseArray dmI() {
    }

    public CameraComponentType dmJ() {
    }

    public GimbalComponentType dmK() {
    }

    public PayloadComponentType dmL() {
    }

    public GimbalComponentType dmM() {
    }

    public SparseArray dmN() {
    }

    public SmartBatteryComponentType dmO() {
    }

    public BatteryBoxComponentType dmP() {
    }

    public BaseStationType dmQ() {
    }

    public void dmR() {
    }

    private boolean dmS() {
    }

    private boolean dmT() {
        RcComponentType dJIComponentManager$RcComponentType0 = this.dnN() ? RcComponentType.P4P : RcComponentType.None;
        if(this.dnO()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.P4PSdr;
        }
        if(this.dnP()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.P4RTK;
        }
        if(this.dnQ()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.P4A;
        }
        if(this.dnK()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.P3P4;
        }
        if(this.dnL()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.P3c;
        }
        if(this.dnM()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.P3w;
        }
        if(this.dnR()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.Inspire2;
        }
        if(this.dnS()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.Cendence;
        }
        if(this.dnT()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.CendenceSDR;
        }
        if(this.dnU()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.Inspire;
        }
        if(this.dnV()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.LB2;
        }
        if(this.dnW()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.FoldingDrone;
        }
        if(this.dnX()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.Spark;
        }
        if(this.dnY()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.WM230;
        }
        if(this.dnZ()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.WM240;
        }
        if(this.doa()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.WM245;
        }
        if(this.dob()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.RM500;
        }
        if(this.doc()) {
            dJIComponentManager$RcComponentType0 = RcComponentType.PM430;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww("DJIComponentManager", "============mRcComponentType: " + dJIComponentManager$RcComponentType0, false);
        RcComponentType dJIComponentManager$RcComponentType1 = this.kby;
        if(dJIComponentManager$RcComponentType1 == dJIComponentManager$RcComponentType0) {
            return false;
        }
        if(dJIComponentManager$RcComponentType1 != RcComponentType.None) {
            this.kbz = this.kby;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kbz);
        }
        if((DpadProductManager.getInstance().aDt()) && dJIComponentManager$RcComponentType0 == RcComponentType.None) {
            DJILog.e("DJIComponentManager", "use old rc component type ", new Object[0]);
            dJIComponentManager$RcComponentType0 = this.kby;
        }
        this.kby = dJIComponentManager$RcComponentType0;
        return true;
    }

    private boolean dmU() {
    }

    private boolean dmV() {
    }

    private boolean dmW() {
    }

    private boolean dmX() {
        boolean z = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kbB.dou(), this.kbC, CameraComponentType.None);
        if(z) {
            CameraComponentType dJIComponentManager$CameraComponentType0 = this.Ir(0);
            if(dJIComponentManager$CameraComponentType0 != null && dJIComponentManager$CameraComponentType0 != CameraComponentType.None) {
                this.kbA = dJIComponentManager$CameraComponentType0;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kbA);
            }
        }
        return z;
    }

    private boolean dmY() {
    }

    private boolean dmZ() {
    }

    private void dmw() {
    }

    private PlatformType dmx() {
        int v = DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCtx, "DJIComponentManager_platform", 0);
        PlatformType[] arr_dJIComponentManager$PlatformType = PlatformType.values();
        return v >= arr_dJIComponentManager$PlatformType.length ? PlatformType.None : arr_dJIComponentManager$PlatformType[v];
    }

    private RcComponentType dmy() {
    }

    private CameraComponentType dmz() {
    }

    private boolean dnA() {
    }

    private boolean dnB() {
    }

    private boolean dnC() {
    }

    private boolean dnD() {
    }

    private boolean dnE() {
        return (ServiceManager.getInstance().isRemoteOK()) && !DataOsdGetPushCommon.getInstance().isPushLosed() && DataOsdGetPushCommon.getInstance().getDroneType() == DroneType.PM420PRO;
    }

    private boolean dnF() {
    }

    private boolean dnG() {
    }

    private boolean dnH() {
    }

    private boolean dnI() {
    }

    private boolean dnJ() {
    }

    private boolean dnK() {
    }

    private boolean dnL() {
        if(this.dnd()) {
            return true;
        }
        return !ServiceManager.getInstance().isOK() ? false : DJIRcDetectHelper.getInstance().doD() == ProductType.litchiC;
    }

    private boolean dnM() {
    }

    private boolean dnN() {
    }

    private boolean dnO() {
    }

    private boolean dnP() {
    }

    private boolean dnQ() {
    }

    private boolean dnR() {
    }

    private boolean dnS() {
        return !ServiceManager.getInstance().isOK() ? false : DJIRcDetectHelper.getInstance().dmE() == RcComponentType.Cendence;
    }

    private boolean dnT() {
    }

    private boolean dnU() {
    }

    private boolean dnV() {
    }

    private boolean dnW() {
    }

    private boolean dnX() {
    }

    private boolean dnY() {
        return ServiceManager.getInstance().isOK() ? ProductType.WM230.equals(DJIRcDetectHelper.getInstance().doD()) : false;
    }

    public boolean dnZ() {
        return ServiceManager.getInstance().isOK() ? ProductType.WM240.equals(DJIRcDetectHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRcDetectHelper.getInstance().doC())) : false;
    }

    private boolean dna() {
    }

    private boolean dnb() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww("DJIComponentManager", "=====isPlatformP3x=====", false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww("DJIComponentManager", "isRemoteOK : " + ServiceManager.getInstance().isRemoteOK(), false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww("DJIComponentManager", "isGetted : " + DataCameraGetPushStateInfo.getInstance().isGetted(), false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww("DJIComponentManager", "CameraType : " + DataCameraGetPushStateInfo.getInstance().getCameraType(0), false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww("DJIComponentManager", "OSD is get : " + DataOsdGetPushCommon.getInstance().getDroneType(), false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww("DJIComponentManager", "OSD type : " + DataOsdGetPushCommon.getInstance().isGetted(), false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww("DJIComponentManager", "========================\r\n", false);
        return (ServiceManager.getInstance().isRemoteOK()) && (DataCameraGetPushStateInfo.getInstance().isGetted()) && DataCameraGetPushStateInfo.getInstance().getCameraType(0) == CameraType.DJICameraTypeFC300X ? true : ProductType.litchiX.equals(DJIRcDetectHelper.getInstance().doD());
    }

    private boolean dnc() {
        return (ServiceManager.getInstance().isRemoteOK()) && (DataCameraGetPushStateInfo.getInstance().isGetted()) && DataCameraGetPushStateInfo.getInstance().getCameraType(0) == CameraType.DJICameraTypeFC300S ? true : ProductType.litchiC.equals(DJIRcDetectHelper.getInstance().doD());
    }

    private boolean dnd() {
        return (ServiceManager.getInstance().isRemoteOK()) && (DataCameraGetPushStateInfo.getInstance().isGetted()) && DataCameraGetPushStateInfo.getInstance().getCameraType(0) == CameraType.DJICameraTypeFC260;
    }

    private boolean dne() {
    }

    private boolean dnf() {
    }

    private boolean dng() {
    }

    private boolean dnh() {
        if((ServiceManager.getInstance().isRemoteOK()) && (DataCameraGetPushStateInfo.getInstance().isGetted()) && DJILinkDaemonService.getInstance().dyH() == DJILinkType.WIFI) {
            CameraType dataCameraGetPushStateInfo$CameraType0 = DataCameraGetPushStateInfo.getInstance().getCameraType(0);
            if(dataCameraGetPushStateInfo$CameraType0 == CameraType.DJICameraTypeFC350 || dataCameraGetPushStateInfo$CameraType0 == CameraType.DJICameraTypeFC550 || dataCameraGetPushStateInfo$CameraType0 == CameraType.DJICameraTypeCV600 || dataCameraGetPushStateInfo$CameraType0 == CameraType.DJICameraTypeFC550Raw) {
                return true;
            }
        }
        DataOsdGetPushPowerStatus dataOsdGetPushPowerStatus0 = DataOsdGetPushPowerStatus.getInstance();
        return (dataOsdGetPushPowerStatus0.isGetted()) && dataOsdGetPushPowerStatus0.getPowerStatus() == 1;
    }

    private boolean dni() {
    }

    private boolean dnj() {
    }

    private boolean dnk() {
    }

    private boolean dnl() {
    }

    private boolean dnm() {
    }

    private boolean dnn() {
    }

    private boolean dno() {
    }

    private boolean dnp() {
    }

    private boolean dnq() {
    }

    private boolean dnr() {
    }

    private boolean dnt() {
    }

    private boolean dnu() {
    }

    private boolean dnv() {
    }

    private boolean dnw() {
    }

    private boolean dnx() {
    }

    private boolean dny() {
    }

    private boolean dnz() {
        return (ServiceManager.getInstance().isRemoteOK()) && !DataOsdGetPushCommon.getInstance().isPushLosed() && DataOsdGetPushCommon.getInstance().getDroneType() == DroneType.M210RTK;
    }

    public boolean doa() {
    }

    public boolean dob() {
        if(!ServiceManager.getInstance().isOK()) {
            DJILog.e("RM500 RCType", "Service Not Connected", new Object[0]);
            return false;
        }
        if(ProductType.RM500.equals(DJIRcDetectHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRcDetectHelper.getInstance().doC()))) {
            DJILog.e("RM500 RCType", "1301 True", new Object[0]);
            return true;
        }
        return false;
    }

    public boolean doc() {
    }

    public boolean dod() {
    }

    private boolean doe() {
        return DJIBatteryDetectHelper.getInstance().dol() == SmartBatteryType.MgBattery;
    }

    private void dof() {
    }

    public static DJIComponentManager getInstance() {
    }

    public void init(Context context0) {

        class dji.midware.component.DJIComponentManager.1 implements Handler.Callback {
            final DJIComponentManager kbQ;

            dji.midware.component.DJIComponentManager.1(DJIComponentManager dJIComponentManager0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
                if(message0.arg1 == 0) {
                    this.kbQ.dmR();
                }
                return false;
            }
        }

    }

    public void onEvent3BackgroundThread(BLEEvent bLE$BLEEvent0) {
    }

    public void onEvent3BackgroundThread(DJIBaseStationDetectHelper dJIBaseStationDetectHelper0) {
    }

    public void onEvent3BackgroundThread(DJIBatteryDetectHelper dJIBatteryDetectHelper0) {
    }

    public void onEvent3BackgroundThread(DJIRcDetectHelper dJIRcDetectHelper0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(Event dataCameraGetPushStateInfo$Event0) {
    }

    public void onEvent3BackgroundThread(DataCenterPushBatteryBoxInfo dataCenterPushBatteryBoxInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataGimbalGetPushType dataGimbalGetPushType0) {
        if(dataGimbalGetPushType0.getType().equals(DJIGimbalType.Ronin)) {
            DJILog.save("DebugNotConnect", "Gimbal Type :Ronin");
            this.dof();
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(PayloadNeedReloadEvent dataPushPayLoadStatusUtils$PayloadNeedReloadEvent0) {
        DJILog.save("DebugNotConnect", "PayloadNeedReloadEvent : " + dataPushPayLoadStatusUtils$PayloadNeedReloadEvent0);
        this.dof();
    }

    public void onEvent3BackgroundThread(DJILinkType dJILinkType0) {
    }

    private void updateValue() {
    }
}

