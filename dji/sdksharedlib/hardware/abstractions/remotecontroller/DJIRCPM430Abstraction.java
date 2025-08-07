package dji.sdksharedlib.hardware.abstractions.remotecontroller;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import dji.common.airlink.PhysicalSource;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.error.DJIRemoteControllerError;
import dji.common.remotecontroller.HardwareState.FiveDButton;
import dji.common.remotecontroller.HardwareState.RightDial;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.common.remotecontroller.RCMode;
import dji.common.util.CallbackUtils;
import dji.internal.RcPM430UsersConfigHelper;
import dji.internal.airlink.CameraVideoStream;
import dji.internal.logics.CommonUtil;
import dji.internal.remotecontroller.DataSyncInfo;
import dji.internal.rtk.RequestType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetRK3399SerialNumber;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus;
import dji.midware.data.model.P3.DataMultiRcControlAuthorityLostNotice;
import dji.midware.data.model.P3.DataRTKGetSecCode;
import dji.midware.data.model.P3.DataRcGetPushDataSync;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.data.model.P3.DataRcGetPushSdkKeyInfo;
import dji.midware.data.model.P3.DataRcSlaveStickMode.StickMode;
import dji.midware.data.model.P3.DataRcSlaveStickMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BackgroundLooper;
import dji.nfz.AccManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class DJIRCPM430Abstraction extends DJIRCRM500Abstraction {
    static class DelayedSendHandler extends Handler {
        public static final int mdA;
        public static final int mdB;
        public static final int mdC;
        private WeakReference mdD;
        private AtomicBoolean mdE;

        public DelayedSendHandler(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
            super(BackgroundLooper.getLooper());
            this.mdE = new AtomicBoolean(false);
            this.mdD = new WeakReference(dJIRCPM430Abstraction0);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
            this.dVV();
            this.mdE.set(true);
            this.sendMessage(this.obtainMessage(0x100, professionalRC$CustomizableButton0));
            this.sendMessageDelayed(this.obtainMessage(0x200), 400L);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
        }

        public void dVV() {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    protected static final int MAIN_INDEX;
    protected static final int SECONDARY_INDEX;
    private static final String TAG;
    private static final int dfp;
    private static final int lYQ;
    private static final int mcF;
    private static final int mcG;
    private static final long mcI;
    private String mcJ;
    private boolean mcK;
    private final boolean mcL;
    private int mcM;
    protected CameraType mdh;
    protected CameraType mdi;
    protected CameraType mdj;
    private boolean mdk;
    private boolean mdl;
    private DJIParamAccessListener mdn;
    private DJIParamAccessListener mdo;
    protected static final int mdr;
    protected static final int mds;
    protected CameraType mdt;
    private boolean mdu;
    private RcPM430UsersConfigHelper mdv;
    private DelayedSendHandler mdw;
    private Ccode mdx;

    @Setter("controllingGimbalIndex")
    public void IIllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.TD(v)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        PhysicalSource physicalSource0 = this.TF(v);
        CameraVideoStream cameraVideoStream0 = new CameraVideoStream(this.TE(v));
        cameraVideoStream0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(physicalSource0);
        CacheHelper.setValue(KeyHelper.getOcuSyncLinkKey("MasterLiveVideoCamera"), cameraVideoStream0, new DJISetCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    public void IIlllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCFoldingDroneAbstraction
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected PhysicalSource Kkkkkkkkkkkkkkk(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType dataCameraGetPushStateInfo$CameraType0) {
        if(dataCameraGetPushStateInfo$CameraType0 != null && dataCameraGetPushStateInfo$CameraType0 != dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType.OTHER) {
            if(dataCameraGetPushStateInfo$CameraType0 == CacheHelper.AR("LeftCameraType")) {
                return PhysicalSource.LEFT_CAM;
            }
            if(dataCameraGetPushStateInfo$CameraType0 == CacheHelper.AR("RightCameraType")) {
                return PhysicalSource.RIGHT_CAM;
            }
            return dataCameraGetPushStateInfo$CameraType0 == CacheHelper.AR("FPVCameraType") ? PhysicalSource.FPV_CAM : PhysicalSource.UNKNOWN;
        }
        return PhysicalSource.UNKNOWN;
    }

    private boolean TD(int v) {
    }

    private CameraType TE(int v) {
    }

    protected PhysicalSource TF(int v) {
    }

    public void Wwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private int Wwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    private ButtonAction Wwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction professionalRC$ButtonAction0) {
        if(professionalRC$ButtonAction0 != ButtonAction.NOT_DEFINED && professionalRC$ButtonAction0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Event(professionalRC$ButtonAction0), this.Bf("buttonEventOfProfessionalRc"));
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s) {
    }

    private CustomizableButton Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FiveDButton hardwareState$FiveDButton0) {
    }

    static RcPM430UsersConfigHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, String s) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, boolean z) {
        return settingsDefinitions$CameraType0 != CameraType.OTHER || (z);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, String s, String s1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ArrayList arrayList0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.7 implements DJIDataCallBack {
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.7(DJIRCPM430Abstraction dJIRCPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, boolean z) {
    }

    static ButtonAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, CustomizableButton professionalRC$CustomizableButton0) {
    }

    static Ccode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, Ccode ccode0) {
        dJIRCPM430Abstraction0.mdx = ccode0;
        return ccode0;
    }

    private DataRTKGetSecCode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestType requestType0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, String s) {
        return dJIRCPM430Abstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
        dJIRCPM430Abstraction0.dVQ();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, ButtonAction professionalRC$ButtonAction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0, UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRCPM430Abstraction dJIRCPM430Abstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction
    protected RightDial Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataRcGetPushParams dataRcGetPushParams0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StickMode dataRcSlaveStickMode$StickMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomizableButton professionalRC$CustomizableButton0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
    }

    @Action("SyncData")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSyncInfo dataSyncInfo0) {
        if(!CommonUtil.isAllRemoteRcsOnline()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIRemoteControllerError.SOME_REMOTE_RC_NOT_CONNECT);
            return;
        }
        if(!CommonUtil.isAllRemoteAppsOnline()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIRemoteControllerError.SOME_REMOTE_APP_NOT_CONNECT);
            return;
        }
        new DataRcGetPushDataSync().send(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJIRemoteControllerError.class), dataSyncInfo0.aqt());
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private DJIDataCallBack bG(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.4 implements DJIDataCallBack {
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.4(DJIRCPM430Abstraction dJIRCPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dJ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.10 implements DJIDataCallBack {
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.10(DJIRCPM430Abstraction dJIRCPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void dN(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.6 implements DJIDataCallBack {
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.6(DJIRCPM430Abstraction dJIRCPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction
    protected String dVD() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction
    protected boolean dVF() {
    }

    private void dVQ() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCWM240Abstraction
    protected boolean dVR() {
    }

    private void dVS() {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.3 implements InnerCallback {
            final DJIRCPM430Abstraction mdy;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.3(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction
    protected int dVT() {
        return 5000;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCRM500Abstraction
    public void destroy() {
    }

    private String dfP() {
    }

    private void eh(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.11 implements DJIDataCallBack {
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.11(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCPM430Abstraction.this = dJIRCPM430Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            private void dVU() {
            }

            public static void lambda$OvkrzbDkVnBg_lOaqjJze7bbsRg(dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.11 dJIRCPM430Abstraction$110) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("reset_professional_rc")
    public void ei(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.mdv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void ej(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Action("commit_changes")
    public void ek(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(this.ey(dJISDKCacheHWAbstraction$InnerCallback0)) {
            return;
        }
        this.mdv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIRCPM430Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdy).cVy();
                String s = DJIRCPM430Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdy).cVA();
                DJIRCPM430Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdy, s);
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void el(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void em(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.8 implements DJIDataCallBack {
            final DataRcSlaveStickMode mcS;
            final DJIRCPM430Abstraction mdy;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.8(DataRcSlaveStickMode dataRcSlaveStickMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIRCPM430Abstraction.this = dJIRCPM430Abstraction0;
                this.mcS = dataRcSlaveStickMode0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("current_config_index_of_current_user")
    public void en(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(this.ey(dJISDKCacheHWAbstraction$InnerCallback0)) {
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(Integer.valueOf(this.mdv.getCurrentConfigIndex()));
    }

    public void eo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("NetworkRtkActivateA")
    public void ev(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(TextUtils.isEmpty(AccManager.dKm())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.NOT_LOGGED_IN);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestType.ACTIVATE_ACCOUNT).start(this.bG(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void ew(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void ex(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.5 implements DJIDataCallBack {
            final DJIRCPM430Abstraction mdy;
            final DataCommonGetRK3399SerialNumber mdz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.5(DJIRCPM430Abstraction dJIRCPM430Abstraction0, DataCommonGetRK3399SerialNumber dataCommonGetRK3399SerialNumber0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean ey(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void onEvent3BackgroundThread(DataGetPushMultiRcAuthOwnerStatus dataGetPushMultiRcAuthOwnerStatus0) {
    }

    public void onEvent3BackgroundThread(DataMultiRcControlAuthorityLostNotice dataMultiRcControlAuthorityLostNotice0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushSdkKeyInfo dataRcGetPushSdkKeyInfo0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCAbstraction
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private String wD(String s) {
        return s == null || s.getBytes().length != 14 ? s : s + "\u0000\u0000";
    }

    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.14 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.1 implements DJIParamAccessListener {
        final DJIRCPM430Abstraction mdy;

        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.1(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.2 implements DJIParamAccessListener {
        final DJIRCPM430Abstraction mdy;

        dji.sdksharedlib.hardware.abstractions.remotecontroller.DJIRCPM430Abstraction.2(DJIRCPM430Abstraction dJIRCPM430Abstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            if((CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, dJISDKCacheParamValue1)) && !((Boolean)dJISDKCacheParamValue1.getData()).booleanValue()) {
                switch(dJISDKCacheKey0.getIndex()) {
                    case 0: {
                        DJIRCPM430Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdy, false);
                        return;
                    }
                    case 1: {
                        DJIRCPM430Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdy, false);
                        return;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                DJIRCPM430Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mdy, false);
            }
        }
    }

}

