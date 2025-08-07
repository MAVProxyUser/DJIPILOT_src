package com.dji.industry.pilot.manualflight;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Handler;
import android.util.Pair;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.RtkRepository;
import com.dji.industry.pilot.diagnostic.hms.model.HMSDiagnostics;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.Diagnostics;
import com.dji.industry.pilot.domain.model.DiagnosticsError;
import com.dji.industry.pilot.domain.model.StabilizationState.StabilizationPauseReason;
import com.dji.industry.pilot.domain.model.StabilizationState;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.hwangjr.rxbus.RxBus;
import dji.common.airlink.LteTokenMessage;
import dji.common.battery.SelfHeatingState;
import dji.common.bus.UXSDKEventBus;
import dji.common.error.DJIError;
import dji.common.flightcontroller.FlightMode;
import dji.common.flightcontroller.FlightWindWarning;
import dji.common.flightcontroller.GoHomeExecutionState;
import dji.common.flightcontroller.rtk.RTKConnectionStateWithBaseStationReferenceSource;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.gimbal.BothControlGimbals;
import dji.common.mission.activetrack.ActiveTrackCannotConfirmReason;
import dji.common.mission.activetrack.ActiveTrackMissionEvent;
import dji.common.mission.activetrack.ActiveTrackState;
import dji.common.remotecontroller.HardwareState.FlightModeSwitch;
import dji.internal.diagnostics.DiagnosticsBaseHandler.DJIDiagnosticsError;
import dji.internal.gimbal.OutOfBothControlReason.Reason;
import dji.internal.gimbal.OutOfBothControlReason;
import dji.internal.logics.CommonUtil;
import dji.keysdk.BatteryKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.GetCallback;
import dji.keysdk.callback.KeyListener;
import dji.midware.data.model.P3.DataCameraGetPushShotParams.RcWheelMode;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.TempStatus;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData.SmartBatteryType;
import dji.sdk.base.DJIDiagnostics.DJIDiagnosticsType;
import dji.sdk.mission.activetrack.ActiveTrackMissionOperatorListener;
import dji.sdk.uas.RidWorkingStatusPush;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.PanoramaModeEnterFailedEvent;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class ManualFlyTipsNotifier {
    static class MultiCtrlGimbalMaxLimit {
        public BothControlGimbals eTO;
        public boolean[] eTP;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2) {
        }

        public boolean qz(int v) {
        }
    }

    private final String FLIGHT_MODE_STRING;
    private final String RC_WHEEL_MODE;
    private static final String TAG;
    private final String TEMP_ALARM;
    private CompositeDisposable cCd;
    FlightControllerInteractor csP;
    FlightControllerRepository dGo;
    private DJIKey dMn;
    private DJIKey dSV;
    private DJIKey dUS;
    private DJIKey dUT;
    AirLinkInteractor dYJ;
    private DJIKey dtv;
    private DJIKey duE;
    MissionInteractor dyU;
    KeyManagerDataRepository dzC;
    CameraInteractor dzs;
    private static final int eSC;
    FlightRecordRepository eSD;
    GimbalRepository eSE;
    private DJIKey eSF;
    private DJIKey eSG;
    private DJIKey eSH;
    private DJIKey eSI;
    private DJIKey eSJ;
    private DJIKey eSK;
    private DJIKey eSL;
    private DJIKey eSM;
    private DJIKey eSN;
    private DJIKey eSO;
    private DJIKey eSP;
    private DJIKey eSQ;
    private DJIKey eSR;
    private DJIKey eSS;
    private DJIKey eST;
    private DJIKey eSU;
    private DJIKey eSV;
    private DJIKey eSW;
    private DJIKey eSX;
    private DJIKey eSY;
    private DJIKey eSZ;
    private int eTA;
    private int eTB;
    private int eTC;
    private FlightModeSwitch eTD;
    private int eTE;
    private Subscription eTF;
    private Disposable eTG;
    private FlightMode eTH;
    private SimpleDialog eTI;
    private SimpleDialog eTJ;
    private Disposable eTa;
    private Disposable eTb;
    private Disposable eTc;
    private Disposable eTd;
    private List eTe;
    private StabilizationPauseReason eTf;
    private boolean eTg;
    private ActiveTrackMissionOperatorListener eTh;
    private String[] eTi;
    private Handler eTj;
    private CameraIndex eTk;
    private Handler eTl;
    private Disposable eTm;
    private Disposable eTn;
    private KeyListener eTo;
    private KeyListener eTp;
    private KeyListener eTq;
    private KeyListener eTr;
    private FlightWindWarning eTs;
    private int eTt;
    private int eTu;
    private int eTv;
    private GoHomeExecutionState eTw;
    private List eTx;
    private final String eTy;
    private int eTz;
    PerceptionInteractor edQ;
    RtkRepository euE;
    AircraftInteractor mAircraftInteractor;

    static {
    }

    private static void Illllllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illlllllllllllllllllllllll(Long long0) throws Exception {
    }

    private void Kkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwww(Object object0, Object object1) {
    }

    private void Wwwwwwwwwwwww(Object object0, Object object1) {
    }

    private void Wwwwwwwwwwwwww(Object object0, Object object1) {
        this.eTw = (GoHomeExecutionState)object1;
        if(this.eTw == GoHomeExecutionState.GO_UP_TO_HEIGHT) {
            Builder diagnostics$Builder0 = new Builder(DiagnosticsType.CAMERA);
            Locale locale0 = Locale.US;
            Object[] arr_object = {((int)this.eTv)};
            RxBus.aWN().post(diagnostics$Builder0.gv(String.format(locale0, "Aircraft is returning to the Home Point. Minimum RTH Altitude is %dm. You can reset the RTH Altitude in Remote Controller Settings after cancelling RTH if necessary.", arr_object)).ma(-1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.NOTIFY).mb(DiagnosticsError.CAMERA_FRAME_RATE_UPPER_BOUND.value()).apo());
        }
    }

    private void Wwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    private static Pair Wwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, List list0) {
    }

    private Diagnostics Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSDiagnostics hMSDiagnostics0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair pair0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, List list0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action diagnostics$Action0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StabilizationState stabilizationState0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, List list0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, List list0) {
        manualFlyTipsNotifier0.j(list0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMissionEvent activeTrackMissionEvent0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType0) throws Exception {
        boolean z = dataSmartBatteryGetStaticData$SmartBatteryType0 == SmartBatteryType.TB50Battery && (this.mAircraftInteractor.acr());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSmartBatteryGetStaticData$SmartBatteryType0, SmartBatteryType.TB55Battery, z);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StabilizationState stabilizationState0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, int v) {
    }

    private static SmartBatteryType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType0, SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType1) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, AircraftModel aircraftModel0) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1, ThermalProfile cameraSetting$ThermalProfile0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1, Boolean boolean0, Boolean boolean1) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1, Integer integer2) throws Exception {
    }

    private Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightModeSwitch hardwareState$FlightModeSwitch0, RcModeChannel dataOsdGetPushCommon$RcModeChannel0) throws Exception {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TempStatus dataCameraGetPushStateInfo$TempStatus0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StabilizationPauseReason stabilizationState$StabilizationPauseReason0, Action diagnostics$Action0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, Diagnostics diagnostics0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelfHeatingState selfHeatingState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackCannotConfirmReason activeTrackCannotConfirmReason0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackState activeTrackState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackState activeTrackState0, ActiveTrackState activeTrackState1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutOfBothControlReason outOfBothControlReason0) throws Exception {
        if(outOfBothControlReason0.cZQ() == Reason.NO_PERMISSION) {
            int[] arr_v = outOfBothControlReason0.cZS();
            int[] arr_v1 = outOfBothControlReason0.cZR();
            Builder diagnostics$Builder0 = new Builder(DiagnosticsType.GIMBAL).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.WARNING).ma(-1);
            StringBuilder stringBuilder0 = new StringBuilder();
            for(int v = 0; v < arr_v1.length; ++v) {
                stringBuilder0.append(this.qx(arr_v1[v]));
                if(v < arr_v1.length - 1) {
                    stringBuilder0.append(" ");
                }
            }
            diagnostics$Builder0.gv((arr_v == null || arr_v.length == 0 ? this.getResources().getString(0x7F1113D6, new Object[]{stringBuilder0.toString()}) : this.getResources().getString(0x7F1113D5, new Object[]{stringBuilder0.toString(), stringBuilder0.toString()})));  // string:multi_gimbals_stop_both_ctrl "Lost control of %s. Multi-Gimbal Connection 
                                                                                                                                                                                                                                                                                 // disabled"
            RxBus.aWN().post(diagnostics$Builder0.apo());
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcWheelMode dataCameraGetPushShotParams$RcWheelMode0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType0, SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RidWorkingStatusPush ridWorkingStatusPush0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaModeEnterFailedEvent events$PanoramaModeEnterFailedEvent0) {
        RxBus.aWN().post(new Builder(DiagnosticsType.CAMERA).gv("Aircraft RTH or landing. Unable to enter Pano mode").Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.WARNING).ma(2180).apo());
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightMode flightMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StabilizationState stabilizationState0) {
        if((stabilizationState0.isActive()) && (stabilizationState0.isPaused()) && stabilizationState0.aqW() != null && stabilizationState0.aqW() != StabilizationPauseReason.OTHER) {
            if(this.eTf != null && this.eTf != stabilizationState0.aqW()) {
                LogUtil.d("更新错误", new Object[0]);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eTf, Action.Remove);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stabilizationState0.aqW(), Action.Insert);
            this.eTf = stabilizationState0.aqW();
            return;
        }
        if((stabilizationState0.isActive()) && !stabilizationState0.isPaused()) {
            StabilizationPauseReason stabilizationState$StabilizationPauseReason0 = this.eTf;
            if(stabilizationState$StabilizationPauseReason0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stabilizationState$StabilizationPauseReason0, Action.Remove);
                if(StabilizationPauseReason.GIMBAL_MOVING != this.eTf && StabilizationPauseReason.DRONE_MOVING != this.eTf) {
                    Builder diagnostics$Builder0 = new Builder(DiagnosticsType.VISION);
                    RxBus.aWN().post(diagnostics$Builder0.ma(DiagnosticsError.VISION_STABILIZATION.value()).mb(DiagnosticsError.VISION_STALE_RESUME.value()).gv("Vision stabilization resumed.").Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.NOTIFY).apo());
                    this.eTf = null;
                }
            }
        }
    }

    private void ae(Boolean boolean0) throws Exception {
    }

    private void af(Boolean boolean0) throws Exception {
    }

    private static boolean ag(Boolean boolean0) throws Exception {
    }

    private void ah(Boolean boolean0) throws Exception {
    }

    private void ai(Boolean boolean0) throws Exception {
    }

    private void aj(Boolean boolean0) throws Exception {
    }

    private void ajs() {
    }

    private void ak(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            Builder diagnostics$Builder0 = new Builder(DiagnosticsType.CAMERA).gv("Live stream video frame rate less than 9Hz. Fly with caution.");
            RxBus.aWN().post(diagnostics$Builder0.mb(DiagnosticsError.CAMERA_FRAME_RATE_UPPER_BOUND.value()).apo());
        }
    }

    private void al(Boolean boolean0) throws Exception {
    }

    private void am(Boolean boolean0) throws Exception {
    }

    private void an(Boolean boolean0) throws Exception {
    }

    private void ao(Boolean boolean0) throws Exception {
    }

    private void ap(Boolean boolean0) throws Exception {
    }

    private static void aq(Boolean boolean0) throws Exception {
    }

    private void ar(Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.bav();
            return;
        }
        this.baw();
    }

    private void atQ() {
    }

    private static Boolean bA(Object object0) throws Exception {
    }

    private static OutOfBothControlReason bB(Object object0) throws Exception {
    }

    private static RcWheelMode bC(Object object0) throws Exception {
        return (RcWheelMode)object0;
    }

    private static Boolean bD(Object object0) throws Exception {
    }

    private void baA() {

        class com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.2 implements GetCallback {
            final ManualFlyTipsNotifier eTK;

            com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.2(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
                ManualFlyTipsNotifier.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eTK, ((Integer)object0).intValue());
            }
        }

    }

    private void baB() {

        class com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.3 implements Consumer {
            final ManualFlyTipsNotifier eTK;

            com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.3(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.4 implements Consumer {
            final ManualFlyTipsNotifier eTK;

            com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.4(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void baC() {
    }

    private void baD() {
    }

    private void baE() {
    }

    private void baF() {
    }

    private void baG() {

        class com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.5 implements Consumer {
            final ManualFlyTipsNotifier eTK;

            com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.5() {
                ManualFlyTipsNotifier.this = manualFlyTipsNotifier0;
                super();
            }

            public void Mmm(List list0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private Predicate baH() {
    }

    private void baI() {
    }

    private boolean baJ() {
    }

    private void baK() {
    }

    public void baL() {

        class com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.6 implements Function3 {
            final ManualFlyTipsNotifier eTK;
            private Boolean eTL;
            private ReferenceStationSource eTM;

            com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.6(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
            }

            public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Integer integer0, RTKConnectionStateWithBaseStationReferenceSource rTKConnectionStateWithBaseStationReferenceSource0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function3
            public Object apply(Object object0, Object object1, Object object2) throws Exception {
            }
        }

    }

    private void baM() {
    }

    private void baN() {
    }

    private void baO() {
        CameraIndex cameraIndex0 = this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex.CAMERA_1) ? CameraIndex.CAMERA_1 : null;
        if(cameraIndex0 == null) {
            return;
        }
        Disposable disposable0 = Observable.combineLatest(this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0), this.dzs.IIl(cameraIndex0), this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0), new -..Lambda.ManualFlyTipsNotifier.l3ZA57cnxyMemQkBcxdmTkjCLnE(this)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ManualFlyTipsNotifier.jUhNdJdmVDcAzr3x58AU83iRyWs(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void baP() {
    }

    private void baQ() {
    }

    private void baR() {
    }

    private void baS() {
    }

    private void baT() {
    }

    private void baU() {
        this.eTE = FlightModeTipType.CHANNEL_UNKNOWN.value();
        this.eTn = Observable.combineLatest(this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eSI, false).map(-..Lambda.ManualFlyTipsNotifier.gsL84BLfnQ7Zsv_wA5FkjTSLc3Q.INSTANCE), this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtv, false).map(-..Lambda.ManualFlyTipsNotifier.O_H7Ba5k-2Cfzzfc3UlxMYGZWsE.INSTANCE), new -..Lambda.ManualFlyTipsNotifier.zXaaIm62NLxQDIz8WcoK5SXQ7Os(this)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ManualFlyTipsNotifier.TmQkLqBJLt1gQzNYjKhA7YHTkrI(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.eTn);
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.duE).map(-..Lambda.ManualFlyTipsNotifier.eO_ub29fSxUkuUwYV977aGXohX0.INSTANCE).subscribe(new -..Lambda.ManualFlyTipsNotifier.47aYMaG0lbkTpoDpY08MPzFzCzc(this)));
    }

    private void baV() {
    }

    private void baW() {
    }

    private void baX() {
    }

    private void baY() {
    }

    private void baZ() {
    }

    private void bas() {
        Subscription subscription0 = this.eTF;
        if(subscription0 != null) {
            subscription0.unsubscribe();
            this.eTF = null;
        }
        -..Lambda.ManualFlyTipsNotifier.bPcwL0Er2071kJnXewQ3K5NlcAQ -$$Lambda$ManualFlyTipsNotifier$bPcwL0Er2071kJnXewQ3K5NlcAQ0 = new -..Lambda.ManualFlyTipsNotifier.bPcwL0Er2071kJnXewQ3K5NlcAQ(this);
        this.eTF = UXSDKEventBus.getInstance().register(PanoramaModeEnterFailedEvent.class).subscribe(-$$Lambda$ManualFlyTipsNotifier$bPcwL0Er2071kJnXewQ3K5NlcAQ0);
    }

    private void bat() {
    }

    private void bau() {
    }

    private void bav() {
    }

    private void baw() {
    }

    private void bax() {
        if(this.dzs.acD()) {
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.csP.aej().onErrorReturnItem(Boolean.valueOf(true)).subscribe(new Consumer() {
                final ManualFlyTipsNotifier eTK;

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
                }
            }));
            if(this.dzs.aoC()) {
                Builder diagnostics$Builder0 = new Builder(DiagnosticsType.GIMBAL);
                RxBus.aWN().post(diagnostics$Builder0.mb(DiagnosticsError.Z30_MAIN_GIMBAL.value()).gv("Tip: For better experience, please install the Z30 on the first gimbal and the XT on the second gimbal.").apo());
            }
        }
    }

    private void bay() {
    }

    private void baz() {
    }

    private void bba() {
    }

    private void bbb() {
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eSP).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(LteTokenMessage.NULL).subscribe(-..Lambda.ManualFlyTipsNotifier.XY75GnaeE2KUhsFdALA7SQRLeDQ.INSTANCE));
    }

    private void bbc() {
        if(this.mAircraftInteractor.acr()) {
            BatteryKey batteryKey0 = BatteryKey.create("BatteryType", 0);
            BatteryKey batteryKey1 = BatteryKey.create("BatteryType", 1);
            Disposable disposable0 = this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryKey0).onErrorReturnItem(SmartBatteryType.Others).map(-..Lambda.ManualFlyTipsNotifier.xJuDuaA4NWKPSzqTXChMlNeFsq0.INSTANCE).zipWith(this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(batteryKey1).onErrorReturnItem(SmartBatteryType.Others).map(-..Lambda.ManualFlyTipsNotifier.T_t95JkkLGuOgXUzqwt0n8rZ8ig.INSTANCE), -..Lambda.ManualFlyTipsNotifier.23rFlZaur2vswj7q5syF76CtYrU.INSTANCE).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ManualFlyTipsNotifier.oiyiTkwxTw2uNjvE3HEQkF-cm6Q(this));
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }
    }

    private void bbd() {
    }

    public void bbe() {
    }

    private void bbf() {
    }

    static String bbg() {
    }

    private static RidWorkingStatusPush bi(Object object0) throws Exception {
    }

    private static SmartBatteryType bj(Object object0) throws Exception {
    }

    private static SmartBatteryType bk(Object object0) throws Exception {
    }

    private static void bl(Object object0) throws Exception {
    }

    private void bm(Object object0) throws Exception {
    }

    private void bn(Object object0) throws Exception {
    }

    private static Boolean bo(Object object0) throws Exception {
    }

    private Boolean bp(Object object0) throws Exception {
    }

    private static Boolean bq(Object object0) throws Exception {
    }

    private static Integer br(Object object0) throws Exception {
    }

    private static Integer bs(Object object0) throws Exception {
    }

    private void bt(Object object0) throws Exception {
    }

    private static String bu(Object object0) throws Exception {
    }

    private static RcModeChannel bv(Object object0) throws Exception {
    }

    private static FlightModeSwitch bw(Object object0) throws Exception {
        return (FlightModeSwitch)object0;
    }

    private static SelfHeatingState bx(Object object0) throws Exception {
    }

    private static TempStatus by(Object object0) throws Exception {
    }

    private static Boolean bz(Object object0) throws Exception {
    }

    private Resources getResources() {
        return Pandora.getContext().getResources();
    }

    private List h(List list0) {
    }

    private void hs(boolean z) {
    }

    private void i(List list0) {
    }

    private void j(List list0) {
    }

    private void ji(String s) {
    }

    private void jj(String s) throws Exception {
        boolean z = s.contains("Atti");
        Diagnostics diagnostics0 = new Builder(DiagnosticsType.FLIGHT_CONTROLLER).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.NOTIFY).gv("ATTI mode").Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((z ? Action.Insert : Action.Remove)).cA(true).apo();
        RxBus.aWN().post(diagnostics0);
        if(z) {
            PilotVoiceNotifyManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType.ATTI);
            this.baI();
        }
    }

    private void k(List list0) {
    }

    private void l(List list0) {
    }

    public static void lambda$-WhFNprUNXhhnAFeDqwuq469NE0(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static void lambda$0WNZTJ1eqWVOQPoZhivAFDWkRIQ(ManualFlyTipsNotifier manualFlyTipsNotifier0, CameraIndex cameraIndex0) {
    }

    public static void lambda$0v6Uih4f5ITFUpU6E4ipGjLYdxQ(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static Boolean lambda$0xfVF8gyFPB6GlRrEZokeXUZ0Ws(Object object0) {
    }

    public static SmartBatteryType lambda$23rFlZaur2vswj7q5syF76CtYrU(SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType0, SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType1) {
    }

    public static void lambda$2BZ292mZLTGD4NHCl0B6OKpuqPQ(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static void lambda$2XcOz51zfq-Yfsq8-PP1AQmbG2c(ManualFlyTipsNotifier manualFlyTipsNotifier0, StabilizationState stabilizationState0) {
        manualFlyTipsNotifier0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stabilizationState0);
    }

    public static void lambda$47aYMaG0lbkTpoDpY08MPzFzCzc(ManualFlyTipsNotifier manualFlyTipsNotifier0, String s) {
    }

    public static Boolean lambda$4r-d0hqCDsDOis8ynMXkl3XmoSs(Integer integer0, Integer integer1) {
        return ManualFlyTipsNotifier.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(integer0, integer1);
    }

    public static void lambda$6B_KVPkuz7MweQ8Kjjtp3iWJGQU(ManualFlyTipsNotifier manualFlyTipsNotifier0, Object object0) {
        manualFlyTipsNotifier0.bm(object0);
    }

    public static Boolean lambda$6lb7XI5u4B71PasBBsqctktV6_w(Object object0) {
    }

    public static void lambda$8-o8FOoWVBBAmKPwg4-Ox4RZPMQ(ManualFlyTipsNotifier manualFlyTipsNotifier0, Long long0) {
    }

    public static Boolean lambda$A9VddcsIVaaK3LO0Ik9grLAAjaA(ManualFlyTipsNotifier manualFlyTipsNotifier0, Object object0) {
    }

    public static TempStatus lambda$AFN3hb0peXqrAUkdj3o-JrDO-fY(Object object0) {
    }

    public static void lambda$AUS3fnbcboewDOlA1_nqO4Y0XAQ(ManualFlyTipsNotifier manualFlyTipsNotifier0, DialogInterface dialogInterface0) {
        manualFlyTipsNotifier0.Kkkkkkkk(dialogInterface0);
    }

    public static void lambda$AcC1OeA4SM_IIqw3gNdL1rBq_xs(ManualFlyTipsNotifier manualFlyTipsNotifier0, CameraIndex cameraIndex0, Boolean boolean0) {
    }

    public static void lambda$Ba30VWFpwO7lsQKCfRGAjlaSxU0(ManualFlyTipsNotifier manualFlyTipsNotifier0, SelfHeatingState selfHeatingState0) {
        manualFlyTipsNotifier0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(selfHeatingState0);
    }

    public static void lambda$BcloMXMc_ukwnJ55UhmWyxvZXmc(ManualFlyTipsNotifier manualFlyTipsNotifier0, OutOfBothControlReason outOfBothControlReason0) {
    }

    public static Pair lambda$CfSh3sFC8HnvMXhckU-iQui8n3c(Boolean boolean0, Boolean boolean1) {
    }

    public static void lambda$CfXC4Kr0rwFZ05wzq0kRBV4Lx6o(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static Integer lambda$DNy-6P7o8kbxzTorPpv-bDJHeeo(Object object0) {
    }

    public static boolean lambda$Ekyz4ZEl3OSbuAVGtmptifbEKvw(List list0) {
    }

    public static void lambda$KdjfPAzbve8qraIfV_MwFfOF_Qo(ManualFlyTipsNotifier manualFlyTipsNotifier0, CameraIndex cameraIndex0) {
    }

    public static void lambda$LixeffzrmDGHwIDd82NwRxavLCc(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$M4ICu2q0yXZ65Sv1AWsEWL2IYYU(ManualFlyTipsNotifier manualFlyTipsNotifier0, RidWorkingStatusPush ridWorkingStatusPush0) {
        manualFlyTipsNotifier0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ridWorkingStatusPush0);
    }

    public static void lambda$NBzZjIHUzn_63fTT27VmUQ_EK78(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
        manualFlyTipsNotifier0.ar(boolean0);
    }

    public static void lambda$Nw9TZTwPq9ncUNoL3InYH3xJETk(ManualFlyTipsNotifier manualFlyTipsNotifier0, ActiveTrackMissionEvent activeTrackMissionEvent0) {
        manualFlyTipsNotifier0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activeTrackMissionEvent0);
    }

    public static RcModeChannel lambda$O_H7Ba5k-2Cfzzfc3UlxMYGZWsE(Object object0) {
    }

    public static void lambda$QLdzEZqHmV3De5AAAT_9uLoFVbw(ManualFlyTipsNotifier manualFlyTipsNotifier0, Object object0, Object object1) {
    }

    public static Integer lambda$QlKC83_93zGDQuwa_nuwULe5xfA(Object object0) {
        return (Integer)object0;
    }

    public static void lambda$Sb_NzDZmDgLvwT38OXn7fp8OrLw(ManualFlyTipsNotifier manualFlyTipsNotifier0, Pair pair0) {
        manualFlyTipsNotifier0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pair0);
    }

    public static SmartBatteryType lambda$T_t95JkkLGuOgXUzqwt0n8rZ8ig(Object object0) {
    }

    public static void lambda$TmQkLqBJLt1gQzNYjKhA7YHTkrI(ManualFlyTipsNotifier manualFlyTipsNotifier0, int v) {
    }

    public static Boolean lambda$TpmxEfecykrGXxUnua6zHSPOGCo(Object object0) {
    }

    public static void lambda$VafzarxENIYq2-JjugRMBbnZ5W4(Boolean boolean0) {
    }

    public static void lambda$WEqPpsabPMk4A3DGGRKwRL5FTpo(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static RidWorkingStatusPush lambda$WRE3k_vNJtiikd1eHu0TUuIGmLA(Object object0) {
    }

    public static void lambda$Wclvs1ek3AI97Hc6DrvoLUD2vCc(ManualFlyTipsNotifier manualFlyTipsNotifier0, int v, TempStatus dataCameraGetPushStateInfo$TempStatus0) {
    }

    public static List lambda$WsxgGQyW7vODT9NUo3WZWgnvAzs(ManualFlyTipsNotifier manualFlyTipsNotifier0, List list0) {
    }

    public static void lambda$XY75GnaeE2KUhsFdALA7SQRLeDQ(Object object0) {
        ManualFlyTipsNotifier.bl(object0);
    }

    public static void lambda$YOoo2-ryvSd_Ym0B01eAncve1YM(ManualFlyTipsNotifier manualFlyTipsNotifier0, Object object0, Object object1) {
    }

    public static void lambda$YrSStBI0m9aEXj7vBacYQ7klDqQ(ManualFlyTipsNotifier manualFlyTipsNotifier0, Object object0) {
    }

    public static void lambda$a0xliB5QuPDWRMlnf9wbD80AbDY(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static Boolean lambda$a6fuwehV272CXMd4Kv8QWmXAulc(ManualFlyTipsNotifier manualFlyTipsNotifier0, Integer integer0, Integer integer1, Integer integer2) {
    }

    public static boolean lambda$axtJUT9FA2ESusUCd9b44rGh0UY(Boolean boolean0) {
    }

    public static void lambda$bOihbuidTsez8AhBqGL4TJuKM2g(ManualFlyTipsNotifier manualFlyTipsNotifier0, Object object0, Object object1) {
    }

    public static void lambda$bPcwL0Er2071kJnXewQ3K5NlcAQ(ManualFlyTipsNotifier manualFlyTipsNotifier0, PanoramaModeEnterFailedEvent events$PanoramaModeEnterFailedEvent0) {
    }

    public static String lambda$eO_ub29fSxUkuUwYV977aGXohX0(Object object0) {
    }

    public static void lambda$fySWye1x9uM2_VF51JX_ervzKmM(ManualFlyTipsNotifier manualFlyTipsNotifier0, ActiveTrackState activeTrackState0) {
    }

    public static FlightModeSwitch lambda$gsL84BLfnQ7Zsv_wA5FkjTSLc3Q(Object object0) {
    }

    public static void lambda$hD9ATTfDrDHSPbbaCCCRBR9cy38(ManualFlyTipsNotifier manualFlyTipsNotifier0, Object object0) {
    }

    public static void lambda$icitAs-PBrERBtDldReq1bUOZ2E(ManualFlyTipsNotifier manualFlyTipsNotifier0, ActiveTrackMissionEvent activeTrackMissionEvent0) {
    }

    public static void lambda$jUhNdJdmVDcAzr3x58AU83iRyWs(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static void lambda$jWskxPbb5_hocCVXOz6t0YwosHg(ManualFlyTipsNotifier manualFlyTipsNotifier0, Object object0, Object object1) {
    }

    public static void lambda$jrZF6dvXpIIZBtqDmn6SXG_JhMY(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static Boolean lambda$jsBbme6tugg_m2RAhUw0K74eE8M(Integer integer0, Integer integer1, Boolean boolean0, Boolean boolean1) {
    }

    public static void lambda$kwfNapT-kYSRSAfhQMTqhRATcW8(ManualFlyTipsNotifier manualFlyTipsNotifier0, RcWheelMode dataCameraGetPushShotParams$RcWheelMode0) {
    }

    public static Boolean lambda$l3ZA57cnxyMemQkBcxdmTkjCLnE(ManualFlyTipsNotifier manualFlyTipsNotifier0, Integer integer0, Integer integer1, ThermalProfile cameraSetting$ThermalProfile0) {
        return manualFlyTipsNotifier0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(integer0, integer1, cameraSetting$ThermalProfile0);
    }

    public static Boolean lambda$n6f5AVlzatsh05bLbwfbyO9o0jw(Object object0) {
    }

    public static ObservableSource lambda$nMYSXH8GkykZjfDXCIZT3WRDgr8(ManualFlyTipsNotifier manualFlyTipsNotifier0, List list0) {
        return manualFlyTipsNotifier0.p(list0);
    }

    public static void lambda$oiyiTkwxTw2uNjvE3HEQkF-cm6Q(ManualFlyTipsNotifier manualFlyTipsNotifier0, SmartBatteryType dataSmartBatteryGetStaticData$SmartBatteryType0) {
        manualFlyTipsNotifier0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSmartBatteryGetStaticData$SmartBatteryType0);
    }

    public static Boolean lambda$qB8IyA7g0cfnxXIbROZEv5rLkhY(Object object0) {
        return (Boolean)object0;
    }

    public static void lambda$rcB7OKfIkHzXlxIA3p1dN3Rtt6U(ManualFlyTipsNotifier manualFlyTipsNotifier0, CameraIndex cameraIndex0) {
        manualFlyTipsNotifier0.u(cameraIndex0);
    }

    public static OutOfBothControlReason lambda$sRfNvqIzKUUiLQ8hdxGiFZSFylg(Object object0) {
        return (OutOfBothControlReason)object0;
    }

    public static RcWheelMode lambda$tKzwOU1CnzbHxKDKFRFqoveSJqE(Object object0) {
    }

    public static SmartBatteryType lambda$xJuDuaA4NWKPSzqTXChMlNeFsq0(Object object0) {
        return (SmartBatteryType)object0;
    }

    public static SelfHeatingState lambda$yGgDqR3rxY6x-iaVFaiOeQJbEhA(Object object0) {
    }

    public static ObservableSource lambda$ySirBGduH6DYCKUbBnxWJRooukI(ManualFlyTipsNotifier manualFlyTipsNotifier0, List list0, AircraftModel aircraftModel0) {
    }

    public static void lambda$yhM8chDZ0Oo6f6HPI6FwJWoGtpc(ManualFlyTipsNotifier manualFlyTipsNotifier0, Boolean boolean0) {
    }

    public static Integer lambda$zXaaIm62NLxQDIz8WcoK5SXQ7Os(ManualFlyTipsNotifier manualFlyTipsNotifier0, FlightModeSwitch hardwareState$FlightModeSwitch0, RcModeChannel dataOsdGetPushCommon$RcModeChannel0) {
    }

    private void m(List list0) {
    }

    private void n(List list0) {
    }

    private static boolean o(List list0) throws Exception {
        if(list0.isEmpty()) {
            return true;
        }
        Iterator iterator0 = list0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            HMSDiagnostics hMSDiagnostics0 = (HMSDiagnostics)object0;
            DJIDiagnosticsType dJIDiagnostics$DJIDiagnosticsType0 = hMSDiagnostics0.getType();
            if(dJIDiagnostics$DJIDiagnosticsType0 == DJIDiagnosticsType.RTK) {
                iterator0.remove();
                continue;
            }
            if(dJIDiagnostics$DJIDiagnosticsType0 == DJIDiagnosticsType.BATTERY) {
                int v = hMSDiagnostics0.als();
                if(v != DJIDiagnosticsError.BATTERY_DISCHARGE_OVER_CURRENT.value() && v != DJIDiagnosticsError.BATTERY_DISCHARGE_OVER_HEAT.value() && v != DJIDiagnosticsError.BATTERY_LOW_TEMPERATURE.value() && v != DJIDiagnosticsError.BATTERY_CELL_BROKEN.value() && v != DJIDiagnosticsError.SINGLE_BATTERY_MODE.value() && v != DJIDiagnosticsError.FAKE_BATTERY_MODE.value()) {
                    continue;
                }
                iterator0.remove();
                continue;
            }
            if(dJIDiagnostics$DJIDiagnosticsType0 == DJIDiagnosticsType.GIMBAL) {
                int v1 = hMSDiagnostics0.als();
                if(v1 != DJIDiagnosticsError.GIMBAL_CONNECT_TO_FC_ERROR.value() && v1 != DJIDiagnosticsError.GIMBAL_GYROSCOPE_ERROR.value() && v1 != DJIDiagnosticsError.GIMBAL_PITCH_ERROR.value() && v1 != DJIDiagnosticsError.GIMBAL_YAW_ERROR.value() && v1 != DJIDiagnosticsError.GIMBAL_ROLL_ERROR.value()) {
                    continue;
                }
                iterator0.remove();
                continue;
            }
            if(dJIDiagnostics$DJIDiagnosticsType0 == DJIDiagnosticsType.CAMERA) {
                if(!CommonUtil.isGD610Camera(hMSDiagnostics0.getComponentIndex())) {
                    continue;
                }
                int v2 = hMSDiagnostics0.als();
                if(v2 != DJIDiagnosticsError.CAMERA_NO_SD_CARD.value() && v2 != DJIDiagnosticsError.CAMERA_OVER_HEAT.value() && v2 != DJIDiagnosticsError.CAMERA_SENSOR_ERROR.value() && v2 != DJIDiagnosticsError.CAMERA_SD_CARD_ERROR.value() && v2 != DJIDiagnosticsError.CAMERA_SD_CARD_NO_SPACE.value() && v2 != DJIDiagnosticsError.CAMERA_SD_CARD_FULL.value() && v2 != DJIDiagnosticsError.CAMERA_SD_CARD_READ_ONLY.value() && v2 != DJIDiagnosticsError.CAMERA_SD_CARD_NOT_FORMATTED.value()) {
                    continue;
                }
                iterator0.remove();
                continue;
            }
            if(dJIDiagnostics$DJIDiagnosticsType0 == DJIDiagnosticsType.VISION) {
                int v3 = hMSDiagnostics0.als();
                if(v3 != DJIDiagnosticsError.VISION_SENSOR_COMMUNICATION_ERROR.value() && v3 != DJIDiagnosticsError.VISION_SENSOR_CALIBRATION_ERROR.value() && v3 != DJIDiagnosticsError.VISION_SENSOR_ERROR.value() && v3 != DJIDiagnosticsError.VISION_SYSTEM_ERROR.value()) {
                    continue;
                }
                iterator0.remove();
                continue;
            }
            if(dJIDiagnostics$DJIDiagnosticsType0 != DJIDiagnosticsType.FLIGHT_CONTROLLER && dJIDiagnostics$DJIDiagnosticsType0 != DJIDiagnosticsType.ON_SCREEN_DISPLAY) {
                continue;
            }
            iterator0.remove();
        }
        return true;
    }

    public void onEventMultiGimbalStabilizationStateChanged(Integer integer0) {
    }

    public void onReceiveDiagnostics(Diagnostics diagnostics0) {
    }

    private ObservableSource p(List list0) throws Exception {
    }

    private String qx(int v) {
    }

    private void qy(int v) {
    }

    private Disposable s(CameraIndex cameraIndex0) {
    }

    public void start() {
        this.cCd = new CompositeDisposable();
        this.eTj = new Handler(Pandora.getContext().getMainLooper());
        this.eTl = new Handler(Pandora.getContext().getMainLooper());
        this.eTx = new ArrayList();
        this.ajs();
        this.bau();
        this.bax();
        if(KeyManager.getInstance() != null) {
            this.bat();
            this.baA();
            this.baP();
            this.baW();
        }
        this.baG();
        this.baB();
        this.baK();
        this.baM();
        this.baN();
        RxBusUtil.register(this);
        this.baO();
        this.baT();
        this.baX();
        this.baE();
        this.baY();
        this.baZ();
        this.bbb();
        this.bbd();
        this.baz();
        this.baC();
        this.baV();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eSV, 1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eSW, 2);
        if(CommonUtil.isPM420Platform()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.eST);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.eSU);
        }
        this.bas();
        this.baL();
        this.baD();
        this.bbe();
        this.bbf();
    }

    public void stop() {
    }

    private void t(CameraIndex cameraIndex0) {
    }

    private void u(CameraIndex cameraIndex0) {
    }

    private void v(CameraIndex cameraIndex0) throws Exception {
        CameraIndex cameraIndex1 = this.eTk;
        if(cameraIndex1 == cameraIndex0) {
            return;
        }
        if(cameraIndex1 == CameraIndex.UNKNOWN && !this.dYJ.isLteUsing()) {
            return;
        }
        this.eTk = cameraIndex0;
        this.baF();
    }

    class com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.7 {
        static final int[] eTN;

        static {
            com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.7.eTN = new int[SmartBatteryType.values().length];
            try {
                com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.7.eTN[SmartBatteryType.TB50Battery.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.7.eTN[SmartBatteryType.TB55Battery.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.7.eTN[SmartBatteryType.Others.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.ManualFlyTipsNotifier.7.eTN[SmartBatteryType.MgBattery.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

