package com.dji.industry.pilot.manualflight;

import android.text.TextUtils;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.common.ErrorConsumer;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.RemoteControllerDataRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.event.DataUpgradeEvent;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.event.GimbalControlEvent;
import com.dji.industry.pilot.domain.event.HDMIDisplayEvent;
import com.dji.industry.pilot.domain.event.ManualUpgradeDbEvent;
import com.dji.industry.pilot.domain.event.XT2NotSupportEvent;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.AircraftBindingStatus;
import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraAperture;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraExposureCompensation;
import com.dji.industry.pilot.domain.model.CameraSetting.CameraExposureMode;
import com.dji.industry.pilot.domain.model.CameraSetting.Orientation;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.RcResponseForGimbalControl;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.model.SystemHDMIMode;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoDisplay;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.flightbase.livevideo.VideoCameraManager;
import com.dji.industry.pilot.flightbase.setting.common.liveshare.ShareLiveVideoHelper;
import com.dji.industry.pilot.flightbase.setting.rc.Rc5DButtonView;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.camera.ThermalMeasurementMode;
import dji.common.flightcontroller.GoHomeAssessment;
import dji.common.flightcontroller.LEDsSettings.Builder;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.flightcontroller.MotorStartFailedState;
import dji.common.gimbal.Axis;
import dji.common.gimbal.ResetDirection;
import dji.common.remotecontroller.GimbalAxis;
import dji.common.remotecontroller.HardwareState.FiveDButton;
import dji.common.remotecontroller.Information;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class ManualPresenter implements LiveVideoDisplay, Presenter {
    private static final String TAG;
    private DisplayMode cKM;
    RemoteControllerRepository cNd;
    CameraRepository cNe;
    private final float cnj;
    FlightControllerInteractor csP;
    FlightControllerDataRepository dBu;
    AccessoryRepository dMP;
    DatabaseUpgradeManager dSN;
    private Disposable dSc;
    AirLinkInteractor dYJ;
    private boolean dYi;
    RemoteControllerInteractor dsQ;
    GimbalInteractor dsR;
    private CameraIndex duJ;
    private DJIKey dvq;
    MissionInteractor dyU;
    CameraInteractor dzs;
    private static final String eFS;
    private View eTT;
    private static final int eTV;
    private static final int[] eTW;
    ActivationInteractor eTX;
    MediaRepository eTY;
    PayloadDataRepository eTZ;
    private final float eUA;
    private boolean eUB;
    private MotorStartFailedState eUC;
    private SwitchFrequencyBtnActHandler eUD;
    private ThermalPalette[] eUE;
    private ThermalPalette eUF;
    private ThermalMeasurementMode eUG;
    private RemoteControllerMode eUH;
    private ShareLiveVideoHelper eUI;
    private int eUJ;
    private int eUK;
    private IOStatesOnBoard eUL;
    private int eUa;
    private Disposable eUb;
    private Disposable eUc;
    private Disposable eUd;
    private Disposable eUe;
    private Disposable eUf;
    private ThumbnailLoader eUg;
    private ManualFlyTipsNotifier eUh;
    private GimbalControlEvent eUi;
    private boolean eUj;
    private boolean eUk;
    private boolean eUl;
    private boolean eUm;
    private CameraMode eUn;
    private CameraMode eUo;
    private static CameraMode eUp;
    private static CameraMode eUq;
    private static Map eUr;
    private boolean eUs;
    private boolean eUt;
    private DJIKey eUu;
    private CompositeDisposable eUv;
    private CompositeDisposable eUw;
    private CompositeDisposable eUx;
    private float eUy;
    private float eUz;
    PerceptionInteractor edQ;
    KeyManagerDataRepository edR;
    private AircraftModel epR;
    FlightHubInteractor exl;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public ManualPresenter(View manualContract$View0) {
    }

    private ObservableSource IIl(Integer integer0) throws Exception {
    }

    private void IIll(Integer integer0) throws Exception {
    }

    private static void IIlll(Integer integer0) throws Exception {
        HDMIDisplayEvent hDMIDisplayEvent0 = new HDMIDisplayEvent();
        hDMIDisplayEvent0.cp(true);
        hDMIDisplayEvent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SystemHDMIMode.find(integer0.intValue()));
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("event_toggle_hdmi_display", hDMIDisplayEvent0);
    }

    private ObservableSource Kkkkkkkkkkkkkkkkkkkkkkkkkk(boolean z, Boolean boolean0) throws Exception {
    }

    private static void Llllllllllll(Throwable throwable0) throws Exception {
    }

    private void O000(Integer integer0) throws Exception {
    }

    private static ObservableSource O0000(Integer integer0) throws Exception {
    }

    private void O00000(Integer integer0) throws Exception {
    }

    private static ObservableSource O000000(Integer integer0) throws Exception {
    }

    private void O0000000(Integer integer0) throws Exception {
    }

    private void O00000000(Integer integer0) throws Exception {
    }

    private static Integer O000000000(Integer integer0) throws Exception {
    }

    private static void O0000000000(Integer integer0) throws Exception {
    }

    private static void OO000000(ObservableEmitter observableEmitter0) throws Exception {
        observableEmitter0.onNext(Integer.valueOf(SharedPreferencesUtil.getInt("pref_key_system_hdmi_mode", 0, false)));
        observableEmitter0.onComplete();
    }

    private static void Ooo(Throwable throwable0) throws Exception {
    }

    private static Boolean Oooo(Throwable throwable0) throws Exception {
        if(!(throwable0 instanceof UnavailableException)) {
            LogUtil.e(throwable0.getMessage(), new Object[0]);
            ToastBox.iT(0x7F1100FE);  // string:app_setting_failure "Failed to set, please try again."
        }
        LogUtil.e(("setGimbalWorkMode " + throwable0.getMessage()), new Object[0]);
        return Boolean.valueOf(false);
    }

    private void Ooooo(Throwable throwable0) throws Exception {
    }

    private static void Oooooo(Throwable throwable0) throws Exception {
    }

    private void Ooooooo(Throwable throwable0) throws Exception {
        LogUtil.e(this.getClass().getName(), "setIOState error:" + throwable0.getMessage());
    }

    private void Oooooooo(Throwable throwable0) throws Exception {
    }

    private void Ooooooooo(Throwable throwable0) throws Exception {
    }

    private void Oooooooooo(Throwable throwable0) throws Exception {
    }

    private static void Ooooooooooo(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public int QQOOOOO(CameraIndex cameraIndex0) {
    }

    private static void Ss(Throwable throwable0) throws Exception {
    }

    private static void Sss(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable Wwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
        return this.dBu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0).observeOn(AndroidSchedulers.eiu()).doOnError(new -..Lambda.ManualPresenter.k2V1rKKqz5PN6d87e5OB_y80B34(this));
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable Wwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneEvent droneEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Throwable throwable0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Throwable throwable0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraExposureMode cameraSetting$CameraExposureMode0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Throwable throwable0) throws Exception {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingStatus aircraftBindingStatus0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event professionalRC$Event0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Orientation cameraSetting$Orientation0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingStatus aircraftBindingStatus0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event professionalRC$Event0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneEvent droneEvent0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraExposureMode cameraSetting$CameraExposureMode0) throws Exception {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Information information0) throws Exception {
    }

    static CameraIndex Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraAperture cameraSetting$CameraAperture0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraExposureMode cameraSetting$CameraExposureMode0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Information information0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event professionalRC$Event0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Orientation[] arr_cameraSetting$Orientation) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings lEDsSettings0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalAxis gimbalAxis0) {
    }

    private ThermalPalette Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalPalette[] arr_settingsDefinitions$ThermalPalette, ThermalPalette settingsDefinitions$ThermalPalette0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Event professionalRC$Event0, IOStatesOnBoard iOStatesOnBoard0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CameraExposureCompensation cameraSetting$CameraExposureCompensation0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CameraAperture[] arr_cameraSetting$CameraAperture) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Orientation[] arr_cameraSetting$Orientation) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMode settingsDefinitions$DisplayMode0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalPalette settingsDefinitions$ThermalPalette0) throws Exception {
        this.eUF = settingsDefinitions$ThermalPalette0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode thermalMeasurementMode0) throws Exception {
        this.eUG = thermalMeasurementMode0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoHomeAssessment goHomeAssessment0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FiveDButton hardwareState$FiveDButton0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event professionalRC$Event0, Boolean boolean0) throws Exception {
        LogUtil.e("Ken", "set result:" + boolean0 + ", type:" + professionalRC$Event0.getProfessionalRCEventType().name());
        if(boolean0.booleanValue()) {
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_io_onboard_item_value_change", this.eUL);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalPalette[] arr_settingsDefinitions$ThermalPalette) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcResponseForGimbalControl rcResponseForGimbalControl0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, ResetDirection resetDirection0) {

        class com.dji.industry.pilot.manualflight.ManualPresenter.1 implements Function {
            final ManualPresenter eUM;

            com.dji.industry.pilot.manualflight.ManualPresenter.1(ManualPresenter manualPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.manualflight.ManualPresenter.2 implements Function {
            final ManualPresenter eUM;

            com.dji.industry.pilot.manualflight.ManualPresenter.2(ManualPresenter manualPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Event professionalRC$Event0, int v) {
        if(professionalRC$Event0 == null) {
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.qw(v).flatMap(new -..Lambda.ManualPresenter.4-aROZTLRIZUYKSzEqCfZVjIcZY(this, v, professionalRC$Event0)).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.ManualPresenter.T_p7YtGrQGeY4gIlyI-BTcWA5lQ(this, professionalRC$Event0)));
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable Zr() {
    }

    private void aA(Boolean boolean0) throws Exception {
    }

    private void aB(Boolean boolean0) throws Exception {
        GimbalControlEvent gimbalControlEvent0 = new GimbalControlEvent(this.eUH, boolean0.booleanValue());
        if(!gimbalControlEvent0.equals(this.eUi)) {
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_gimbal_control_change", gimbalControlEvent0);
            this.eUi = gimbalControlEvent0;
        }
    }

    private ObservableSource aC(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void aCH() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void aCI() {
    }

    private ObservableSource aD(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aDt() {
        return "DJI Smart Controller".equalsIgnoreCase(this.dsQ.getDisplayName());
    }

    private ObservableSource aE(Boolean boolean0) throws Exception {
        return boolean0.booleanValue() ? Observable.just(Boolean.valueOf(false)) : this.x(CameraIndex.CAMERA_2).flatMap(new -..Lambda.ManualPresenter.uCXF2Cih0biusQ6PhLtOyDd4nWk(this));
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aEu() {
    }

    private ObservableSource aF(Boolean boolean0) throws Exception {
    }

    private void aG(Boolean boolean0) throws Exception {
    }

    private ObservableSource aH(Boolean boolean0) throws Exception {
    }

    private ObservableSource aI(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aIZ() {
        return this.cNd.Zp().observeOn(AndroidSchedulers.eiu());
    }

    private static void aJ(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aJd() {
    }

    private ObservableSource aK(Boolean boolean0) throws Exception {
    }

    private RemoteControllerDataRepository aKX() {
    }

    private static void aL(Boolean boolean0) throws Exception {
    }

    private static void aM(Boolean boolean0) throws Exception {
    }

    private static void aN(Boolean boolean0) throws Exception {
        LogUtil.d("ManualPresenter", "setAperture result:" + boolean0);
    }

    private static boolean aO(Boolean boolean0) throws Exception {
    }

    private ObservableSource aP(Boolean boolean0) throws Exception {
    }

    private void aQ(Boolean boolean0) throws Exception {
    }

    private void aR(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aRS() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aRT() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void aRU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aSb() {
    }

    private void aSt() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aZG() {
        return (this.dzs.Zi()) || (CommonUtil.isDualStreamSupported(CameraIndex.CAMERA_1.value()));
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aZH() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aZI() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aZJ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public int aZK() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aZL() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aZM() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aZN() {
        return this.dsQ.Zq();
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aZO() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aZP() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aZQ() {
        return this.eUl;
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aZR() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void aZS() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void aZT() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aZU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aZV() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aZW() {
        if(this.edR == null) {
            return Observable.error(new UnavailableException("key manager is not support"));
        }
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("LEDsEnabledSettings");
        return this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).map(-..Lambda.ManualPresenter.TftKQRbymN1O8Jl7JpSymc_G46Q.INSTANCE).onErrorReturnItem(new Builder().build()).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void aZX() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void aZY() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void aZZ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public List acL() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean adU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable adj() {
        return this.csP.adj().onErrorReturn(new Function() {
            final ManualPresenter eUM;

            public Location2D Illlllllllllllllllll(Throwable throwable0) throws Exception {
                ToastBox.showToast(throwable0.getMessage());
                return null;
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Illlllllllllllllllll(((Throwable)object0));
            }
        }).observeOn(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable adl() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aeO() {
        return this.csP.aeO();
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aec() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aee() {
    }

    private Observable aep() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aer() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aet() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable afU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable afY() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable agL() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable agP() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable agW() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable agq() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable aiL() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aow() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean aqj() {
    }

    private static void as(Boolean boolean0) throws Exception {
    }

    private static void at(Boolean boolean0) throws Exception {
    }

    private void au(Boolean boolean0) throws Exception {
        this.eUt = boolean0.booleanValue();
    }

    private void av(Boolean boolean0) throws Exception {
    }

    private static void aw(Boolean boolean0) throws Exception {
    }

    private boolean awR() {
    }

    private static void ax(Boolean boolean0) throws Exception {
    }

    private ObservableSource ay(Boolean boolean0) throws Exception {
        return this.aZJ();
    }

    private static boolean az(Boolean boolean0) throws Exception {
    }

    private static LEDsSettings bE(Object object0) throws Exception {
    }

    private static Boolean bF(Object object0) throws Exception {
    }

    private Boolean bG(Object object0) throws Exception {
    }

    private static Information bH(Object object0) throws Exception {
    }

    private static String bI(Object object0) throws Exception {
    }

    private static Integer bJ(Object object0) throws Exception {
    }

    private static GoHomeAssessment bK(Object object0) throws Exception {
    }

    private void bL(Object object0) throws Exception {
    }

    private void bM(Object object0) throws Exception {
        this.dYi = ((Boolean)object0).booleanValue();
        if(this.dYi) {
            this.eTT.aYZ();
        }
    }

    private static FiveDButton bN(Object object0) throws Exception {
    }

    private static DisplayMode bO(Object object0) throws Exception {
    }

    private static ThermalMeasurementMode bP(Object object0) throws Exception {
    }

    private static ThermalPalette bQ(Object object0) throws Exception {
        return (ThermalPalette)object0;
    }

    private static ThermalPalette[] bR(Object object0) throws Exception {
    }

    private static Boolean bS(Object object0) throws Exception {
        return Boolean.valueOf(((Boolean)object0).booleanValue());
    }

    private static void bT(Object object0) throws Exception {
        String s = ((CameraType)object0).name();
        LogUtil.d("ManualPresenter", "cameraType:" + s);
        Rc5DButtonView.hT(s);
    }

    private ObservableSource bU(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void baa() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void bab() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void bac() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void bad() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void bae() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void baf() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean bag() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public String bah() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean bai() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public CameraMode baj() {
        return CameraMode.find(this.dzs.Sss(this.duJ));
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean bak() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean bal() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public RcModeChannel bam() {
        return RcModeChannel.valueOf(this.csP.aeb());
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void ban() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean bao() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void bap() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void baq() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void bar() {
    }

    private void bbA() {
    }

    private void bbB() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dYJ.abY().delay(1L, TimeUnit.SECONDS).flatMap(new -..Lambda.ManualPresenter.BvvO2QPsxV80nW5JA00kH5VyXUY(this)).subscribe(-..Lambda.ManualPresenter.9In7ZkRP5z6WLfWBa2lX91tEiOY.INSTANCE));
    }

    private void bbC() {
    }

    public void bbD() {
        Boolean boolean0 = Boolean.valueOf(false);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex.CAMERA_1).flatMap(-..Lambda.ManualPresenter.YNI2T4VmbcvkywX0qqdYNfeEQPc.INSTANCE).onErrorReturnItem(boolean0).flatMap(new -..Lambda.ManualPresenter.xMfk3OknjfN80g1coIPjmEMXQMs(this)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ManualPresenter.v-qMFF7G8pQ9iBvoXdi_w9lDbnk(this)));
        if(this.aZG()) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzs.Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex.CAMERA_2).flatMap(-..Lambda.ManualPresenter.LgrFMCgyjP0WlnAoCjD_0Hyu-7Y.INSTANCE).onErrorReturnItem(boolean0).flatMap(new -..Lambda.ManualPresenter.vKbSLdtPhpApQiicS8n4OExLfPU(this)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ManualPresenter.d8BccQ2KQ8vC0HhPHSBvO32p_ew(this)));
        }
    }

    private Observable bbE() {
        return this.adU() ? this.x(CameraIndex.CAMERA_1).flatMap(new -..Lambda.ManualPresenter.Gi4lRPoMUAYyx7cGkdQvzFa4SLE(this)) : this.x(this.duJ).flatMap(new -..Lambda.ManualPresenter.sFhyA_U6-BG1oXAVvaq4tAB6RqM(this));
    }

    private void bbF() {
    }

    private void bbG() {
        if(this.aZM()) {
            if(this.eUc != null && !this.eUc.isDisposed()) {
                this.eUc.dispose();
            }
            if(this.eUH != GlobalParamsManager.getInstance().agy()) {
                this.eUH = GlobalParamsManager.getInstance().agy();
            }
            this.eUc = this.aZN().flatMap(new -..Lambda.ManualPresenter.SG6XKA51SO2U2NrQyVD1y_wd-H4(this)).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.ManualPresenter.zHnuhVfycXEvZzquVubzyueY9KU(this), -..Lambda.ManualPresenter.H-IIW4BJi2I0PsAJ_M7kIKBuRrg.INSTANCE);
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eUc);
        }
    }

    private void bbH() {
    }

    private boolean bbI() {
        if(this.mAircraftInteractor.acg() != this.eUB) {
            this.eUB = this.mAircraftInteractor.acg();
            return this.eUB;
        }
        return false;
    }

    private boolean bbJ() {
    }

    private void bbK() {
    }

    private void bbL() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.aer().subscribe(new -..Lambda.ManualPresenter.2BlRHa-fqHBfZ6jiH6AD5MFe_yw(this)));
    }

    private void bbM() {
    }

    private void bbN() {
        Disposable disposable0 = this.csP.aeN().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ManualPresenter.cUa0AHo0uCwZxwSs5GPZ1DBO-Z0(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void bbO() {
    }

    private void bbP() {
    }

    private void bbk() {
    }

    private void bbl() {
    }

    private void bbm() {
        this.bby();
        this.eUx = new CompositeDisposable();
        this.bbu();
    }

    private void bbn() {
    }

    private void bbo() {
    }

    private void bbp() {
    }

    private boolean bbq() {
    }

    private void bbr() {
    }

    private void bbs() {
    }

    private void bbt() {
    }

    private void bbu() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("AreMotorsOn");
        Disposable disposable0 = this.edR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ManualPresenter.ywLCRLW87kJ9FHFlJm-hsNhyY0Q(this), new -..Lambda.ManualPresenter.qpJCeiiK_WCumnBrqLQ7i4zzTg8(flightControllerKey0));
        this.eUx.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void bbv() {
    }

    private void bbw() {
    }

    private void bbx() {
    }

    private void bby() {
    }

    private void bbz() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable bw(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable bz(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean gO(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void gP(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public ShootPhotoMode getShootPhotoMode() {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void hk(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void hl(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void hm(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable hn(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void ho(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void hp(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void hq(boolean z) {
        Disposable disposable0 = this.cNe.OO0000(this.duJ).flatMap(new -..Lambda.ManualPresenter.wEJXpKrkdcmgxmP2CNEKVBHYqSk(this)).flatMap(new -..Lambda.ManualPresenter.PTGKPSOYmX7rlTCT3GBiXwhn57U(this, z)).observeOn(AndroidSchedulers.eiu()).subscribe(-..Lambda.ManualPresenter.06xLDMkOK-uEF4ptP5yRjcJe33s.INSTANCE, -..Lambda.ManualPresenter._7hq-7ZFbV_nxOtR2The1J2Wxpk.INSTANCE);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void hr(boolean z) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.csP.bn(z).subscribe(-..Lambda.ManualPresenter.RH-g9eRMVbcryh5dS1t4-OsyME8.INSTANCE));
    }

    private void ht(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public boolean isRTKHealthy() {
    }

    private void jk(String s) throws Exception {
        if(TextUtils.isEmpty(s)) {
            return;
        }
        if((s.equals("Sport")) && !PreferencesUtil.getBoolean("pref_key_show_sport_mode_warning", false)) {
            this.eTT.aYS();
            PreferencesUtil.putBoolean("pref_key_show_sport_mode_warning", true);
        }
    }

    private static Boolean jl(String s) throws Exception {
        return Boolean.valueOf(((boolean)(TextUtils.isEmpty(s) ^ 1)));
    }

    private void jm(String s) throws Exception {
    }

    private static void jn(String s) throws Exception {
    }

    public static ThermalMeasurementMode lambda$-qyn0cHakmbo5ydMv_ushBjaea8(Object object0) {
    }

    public static void lambda$06xLDMkOK-uEF4ptP5yRjcJe33s(Boolean boolean0) {
    }

    public static void lambda$0R8mVvdX-LkzTBviUF9_fKsPDek(ManualPresenter manualPresenter0, Integer integer0) {
    }

    public static ObservableSource lambda$1ygtPhKXlkE0Xzdwer2zILOiJ-g(ManualPresenter manualPresenter0, Object object0) {
    }

    public static void lambda$2BlRHa-fqHBfZ6jiH6AD5MFe_yw(ManualPresenter manualPresenter0, String s) {
    }

    public static void lambda$2YTn3dsfDtufI_RefgfJkzrAEvA(Integer integer0) {
        ManualPresenter.IIlll(integer0);
    }

    public static boolean lambda$3Q0I8GaFMLJKK7ACGTFjw0kJxqY(ManualPresenter manualPresenter0, Event professionalRC$Event0) {
    }

    public static void lambda$3RN7EqIyWLns6zX5OGXBZMZx_I8(Boolean boolean0) {
    }

    public static ObservableSource lambda$4-aROZTLRIZUYKSzEqCfZVjIcZY(ManualPresenter manualPresenter0, int v, Event professionalRC$Event0, IOStatesOnBoard iOStatesOnBoard0) {
    }

    public static void lambda$5YTtvXUVAfHXzyd9Al4X12MLB80(ManualPresenter manualPresenter0, ThermalPalette settingsDefinitions$ThermalPalette0) {
        manualPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalPalette0);
    }

    public static Boolean lambda$6054GXoBAgZswWIzuUoL7DFRwQc(Object object0) {
    }

    public static void lambda$70vloUmLRSoFeIlUuJ0EKqKjXUg(Boolean boolean0) {
    }

    public static void lambda$7StqIh7ph6LI0YmLeXtVfNSFDCM(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static void lambda$8-zY5NztXEYxyjYmBkoArsMkWn4(Throwable throwable0) {
    }

    public static ObservableSource lambda$85cFAEFxDiRVRyLgvKSm9OzCZWA(ManualPresenter manualPresenter0, Integer integer0) {
    }

    public static void lambda$AiD5xjED36ALPX2UyrE2wBvF7tc(Throwable throwable0) {
    }

    public static ObservableSource lambda$BvvO2QPsxV80nW5JA00kH5VyXUY(ManualPresenter manualPresenter0, Boolean boolean0) {
        return manualPresenter0.aK(boolean0);
    }

    public static ObservableSource lambda$CoR5D20qmtoPuUv9GViDNVT7mYk(ManualPresenter manualPresenter0, boolean z, Boolean boolean0) {
    }

    public static void lambda$D7j_Mvk4p4DNBTrhL2f-Z-9FUyc(ManualPresenter manualPresenter0, FiveDButton hardwareState$FiveDButton0) {
    }

    public static void lambda$DDQDP1rl5XWNKvglZYuqRTRy-rk(ManualPresenter manualPresenter0, String s) {
    }

    public static Integer lambda$Di9syzCrFXs3ChMmKQqa1tENssM(Integer integer0) {
    }

    public static void lambda$EIr2MljG06DyEKmNLNxvg-XS2eo(Throwable throwable0) {
    }

    public static Integer lambda$EQCvRjc986UNNG2Ck4yTyCYZ5jw(Object object0) {
    }

    public static void lambda$ErPTvDyk3HNj7zPQHMaBYoz_MUc(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$FXR2KB2pgMkxF4QvLtpvJvdnKCc(ManualPresenter manualPresenter0, Integer integer0) {
    }

    public static void lambda$FelamWa_KKObYvRZcntvPrOB0iE(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static ObservableSource lambda$Gi4lRPoMUAYyx7cGkdQvzFa4SLE(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static void lambda$H-IIW4BJi2I0PsAJ_M7kIKBuRrg(Throwable throwable0) {
        ManualPresenter.Ooooooooooo(throwable0);
    }

    public static void lambda$HzuKxYEGjHnuNXQqrE1H2N6ArK0(ManualPresenter manualPresenter0) {
    }

    public static void lambda$IwtMeS8M4qLBj79WjaWZWj8b4MQ(Boolean boolean0) {
    }

    public static Boolean lambda$K6oWySkN73OsTaR_iQT_cPdyZdE(String s) {
    }

    public static ThermalPalette[] lambda$KpYivFdfEc54fanKyR_OAHRL9DE(Object object0) {
    }

    public static void lambda$La_SryLsjbuF4q68boicx_KTRDk(AircraftBindingStatus aircraftBindingStatus0) {
    }

    public static ObservableSource lambda$LgrFMCgyjP0WlnAoCjD_0Hyu-7Y(Integer integer0) {
    }

    public static void lambda$PE6t1sH7A0Rz-bNUpKPJ3qDWWk4(ManualPresenter manualPresenter0) {
    }

    public static ObservableSource lambda$PQsIzub_oIfALyFn60DkSWp6HtQ(ManualPresenter manualPresenter0, Orientation[] arr_cameraSetting$Orientation) {
    }

    public static ObservableSource lambda$PTGKPSOYmX7rlTCT3GBiXwhn57U(ManualPresenter manualPresenter0, boolean z, CameraAperture[] arr_cameraSetting$CameraAperture) {
    }

    public static Boolean lambda$QWbmsb5OHJwwOPAdLQozKfHdOLY(Throwable throwable0) {
    }

    public static void lambda$RH-g9eRMVbcryh5dS1t4-OsyME8(Boolean boolean0) {
        ManualPresenter.as(boolean0);
    }

    public static void lambda$RNz9JHTs_CSeXJ4kmVWUOw5pkzQ(ManualPresenter manualPresenter0, Information information0) {
    }

    public static boolean lambda$RQdhLOk4A99wbyL76GmLDDa8cwA(CameraExposureMode cameraSetting$CameraExposureMode0) {
    }

    public static void lambda$RvE3MTFbNFag_rcRJiVNi2takU8(ManualPresenter manualPresenter0, Object object0) {
        manualPresenter0.bL(object0);
    }

    public static void lambda$S70--xP07Hg8hAT0OHGoTjSTz08(Event professionalRC$Event0) {
    }

    public static ObservableSource lambda$SG6XKA51SO2U2NrQyVD1y_wd-H4(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static boolean lambda$TArsh8-ITG8gMa73WcsAxhXNO2o(AircraftBindingStatus aircraftBindingStatus0) {
    }

    public static void lambda$T_p7YtGrQGeY4gIlyI-BTcWA5lQ(ManualPresenter manualPresenter0, Event professionalRC$Event0, Boolean boolean0) {
    }

    public static void lambda$TbrtEalyJxGOzMCWE9zLAidHUPQ(Boolean boolean0) {
    }

    public static LEDsSettings lambda$TftKQRbymN1O8Jl7JpSymc_G46Q(Object object0) {
        return (LEDsSettings)object0;
    }

    public static void lambda$V0d6VCsbMvq9_E_QsyK0Yh0D-Fw(ManualPresenter manualPresenter0, Throwable throwable0) {
    }

    public static GoHomeAssessment lambda$XfO3AN-9Kx14_m26xIQE1cu0bNI(Object object0) {
    }

    public static ObservableSource lambda$YNI2T4VmbcvkywX0qqdYNfeEQPc(Integer integer0) {
    }

    public static void lambda$YeG7grw_5kRliysKsz7L1EXemlg(ManualPresenter manualPresenter0, DisplayMode settingsDefinitions$DisplayMode0) {
    }

    public static boolean lambda$Yp6N0rw59iQQsEY1jrltkOwPzUQ(Boolean boolean0) {
    }

    public static void lambda$_7hq-7ZFbV_nxOtR2The1J2Wxpk(Throwable throwable0) {
    }

    public static boolean lambda$_YtlSN3irIlBi1yhR2DdcotDC2U(Orientation[] arr_cameraSetting$Orientation) {
    }

    public static ThermalPalette lambda$_sKnzIP3_WpAw8gdL-yLjWzZPhs(Object object0) {
    }

    public static ObservableSource lambda$buS-HXX5R3aWfw8lPfWvMhZ2Tzw(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static void lambda$c1N2DRCt70rBfHBgHfNKIe5bFaI(String s) {
    }

    public static void lambda$cUa0AHo0uCwZxwSs5GPZ1DBO-Z0(ManualPresenter manualPresenter0, Integer integer0) {
        manualPresenter0.IIll(integer0);
    }

    public static DisplayMode lambda$cz70ABUw5jhhmKiGsnlY2ViVTeE(Object object0) {
        return (DisplayMode)object0;
    }

    public static void lambda$d8BccQ2KQ8vC0HhPHSBvO32p_ew(ManualPresenter manualPresenter0, Integer integer0) {
    }

    public static void lambda$eFeyv3K1bOtBQnmrpKsOZJelgNg(ManualPresenter manualPresenter0, ThermalPalette[] arr_settingsDefinitions$ThermalPalette) {
        manualPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$ThermalPalette);
    }

    public static ObservableSource lambda$eKfu1UX00tlE-DehB-WaNL3jCio(ManualPresenter manualPresenter0, String s, Long long0) {
    }

    public static void lambda$gjb9b12IfE2vuNfCc2mPSGglkX0(DJIKey dJIKey0, Throwable throwable0) {
    }

    public static String lambda$is33hE_z1GPCXEGfh-kCI1NC5vA(Object object0) {
        return (String)object0;
    }

    public static void lambda$k2V1rKKqz5PN6d87e5OB_y80B34(ManualPresenter manualPresenter0, Throwable throwable0) {
        manualPresenter0.Oooooooo(throwable0);
    }

    public static void lambda$kLDs7cBBiKbFPwV30Q6NKn4IrCo(ManualPresenter manualPresenter0, Disposable disposable0) {
    }

    public static ObservableSource lambda$lA9BHivkYD4R_NfeTawnFPoG43k(ManualPresenter manualPresenter0, CameraExposureMode cameraSetting$CameraExposureMode0) {
        return manualPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraSetting$CameraExposureMode0);
    }

    public static void lambda$lYdoFgciUl2VPQQXJDhM-jnnyHw(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static void lambda$mTdqs6olA1Qv1bQxE-EJDtPSxcs(ManualPresenter manualPresenter0, ThermalMeasurementMode thermalMeasurementMode0) {
    }

    public static void lambda$n616p6hcyJ-913gETEmLmBDMYy0(ManualPresenter manualPresenter0, Throwable throwable0) {
    }

    public static boolean lambda$nZedMeN6Y5OGnBKW4wQHeJBWMpU(Information information0) {
    }

    public static ObservableSource lambda$ohRIqF-ib91cTpvnDz4if_rhuvw(ManualPresenter manualPresenter0, Orientation cameraSetting$Orientation0) {
    }

    public static void lambda$pqJzt52Mc-DqhBtxyuJ66Tdz5Y8(DJIKey dJIKey0, Throwable throwable0) {
    }

    public static void lambda$qpJCeiiK_WCumnBrqLQ7i4zzTg8(DJIKey dJIKey0, Throwable throwable0) {
        ManualPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0, throwable0);
    }

    public static Boolean lambda$rqFkrYvQEjen77cBF4F7FGdzeTw(ManualPresenter manualPresenter0, Object object0) {
        return manualPresenter0.bG(object0);
    }

    public static void lambda$ruud9h4ASC_VlAH1yvDzYxd4sSg(ManualPresenter manualPresenter0, Throwable throwable0) {
        manualPresenter0.Oooooooooo(throwable0);
    }

    public static ObservableSource lambda$sFhyA_U6-BG1oXAVvaq4tAB6RqM(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static void lambda$sIB5sXQv3ABAdyEF25k8Jlfdkfg(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static Boolean lambda$sMGP1bTOPU2JJBp4D7vHqwDUBAg(Object object0) {
        return ManualPresenter.bF(object0);
    }

    public static Information lambda$t9IyQyrfpAXFsoR36iHED5jdLD8(Object object0) {
    }

    public static void lambda$tJkXCdbA6CVrPy9ZyMwcLtYA6bk(ManualPresenter manualPresenter0, GoHomeAssessment goHomeAssessment0) {
    }

    public static ObservableSource lambda$tvZhESN6JOfwMok7YKAq6arZ2Sg(ManualPresenter manualPresenter0, Boolean boolean0) {
        return manualPresenter0.ay(boolean0);
    }

    public static ObservableSource lambda$u9wrz45RqhhTYnLFiYSmdQptOWQ(ManualPresenter manualPresenter0, boolean z, CameraExposureCompensation cameraSetting$CameraExposureCompensation0) {
    }

    public static void lambda$uBBP3HGBkxxjE8wuo6aemEpmaM8(ManualPresenter manualPresenter0, Boolean boolean0) {
        manualPresenter0.av(boolean0);
    }

    public static ObservableSource lambda$uCXF2Cih0biusQ6PhLtOyDd4nWk(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static FiveDButton lambda$uPRNrIaZvot_djVcMNCjwVYjmdM(Object object0) {
    }

    public static void lambda$v-qMFF7G8pQ9iBvoXdi_w9lDbnk(ManualPresenter manualPresenter0, Integer integer0) {
    }

    public static ObservableSource lambda$vKbSLdtPhpApQiicS8n4OExLfPU(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static void lambda$vxIAvX6k7ekpWjRDZiiGjhkukZE(ManualPresenter manualPresenter0, Throwable throwable0) {
        manualPresenter0.Ooooooo(throwable0);
    }

    public static ObservableSource lambda$wEJXpKrkdcmgxmP2CNEKVBHYqSk(ManualPresenter manualPresenter0, CameraAperture cameraSetting$CameraAperture0) {
    }

    public static void lambda$x7XqpOVaFZKAs5dFBiox0YBp4TY(Boolean boolean0) {
        ManualPresenter.aw(boolean0);
    }

    public static boolean lambda$xGxTLPAWzLQosfeq13U7Pd8xHVc(Boolean boolean0) {
        return ManualPresenter.az(boolean0);
    }

    public static ObservableSource lambda$xMfk3OknjfN80g1coIPjmEMXQMs(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static void lambda$xtu0soKBvms1u5pmm5noA1mEJQc(Throwable throwable0) {
        ManualPresenter.Sss(throwable0);
    }

    public static void lambda$ywLCRLW87kJ9FHFlJm-hsNhyY0Q(ManualPresenter manualPresenter0, Object object0) {
    }

    public static void lambda$zHnuhVfycXEvZzquVubzyueY9KU(ManualPresenter manualPresenter0, Boolean boolean0) {
    }

    public static void lambda$zQlwX9SGaB9_GZtUiDTIW3EONOQ(Integer integer0) {
        ManualPresenter.O0000000000(integer0);
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void onCreate() {
        try {
            RxBus.aWN().register(this);
            this.eUD.register();
            VideoCameraManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        this.dsQ.subscribe();
        this.mCompositeDisposable = new CompositeDisposable();
        Observable observable0 = this.aKX().agQ().filter(new -..Lambda.ManualPresenter.3Q0I8GaFMLJKK7ACGTFjw0kJxqY(this)).observeOn(AndroidSchedulers.eiu());
        ErrorConsumer errorConsumer0 = new ErrorConsumer("getRcProCustomEventListener");
        Disposable disposable0 = observable0.subscribe(-..Lambda.ManualPresenter.S70--xP07Hg8hAT0OHGoTjSTz08.INSTANCE, errorConsumer0);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        this.bbA();
        this.bbC();
        this.bbz();
        this.bbL();
        this.aSt();
        this.eUB = this.mAircraftInteractor.acg();
        this.epR = this.mAircraftInteractor.acj();
        this.bbM();
        this.bbr();
        this.bbN();
        this.bbs();
        this.eUg = new ThumbnailLoader();
        this.eUh = new ManualFlyTipsNotifier();
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void onDestroy() {
        this.dsQ.aoG();
        VideoCameraManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        if(this.eUb != null && !this.eUb.isDisposed()) {
            this.eUb.dispose();
        }
        if(this.eUc != null && !this.eUc.isDisposed()) {
            this.eUc.dispose();
        }
        this.aCI();
        this.eUD.unregister();
        RxBusUtil.unregister(this);
    }

    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
    }

    public void onEventGdprRestartManual(Boolean boolean0) {
    }

    public void onEventManualUpgradeEvent(ManualUpgradeDbEvent manualUpgradeDbEvent0) {
    }

    public void onEventRestartManualFlyTipsNotifier(Boolean boolean0) {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventShowDbUpgradeDialog(DataUpgradeEvent dataUpgradeEvent0) {
        if(dataUpgradeEvent0 != null && !this.aRS() && (dataUpgradeEvent0.isSupport())) {
            this.eTT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataUpgradeEvent0.getTitle(), dataUpgradeEvent0.getContent(), dataUpgradeEvent0.anJ(), dataUpgradeEvent0.anK(), dataUpgradeEvent0.anL(), dataUpgradeEvent0.anM(), dataUpgradeEvent0.anN());
        }
    }

    public void onRcModeChangeEvent(RemoteControllerMode remoteControllerMode0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onXT2NotSupportDialog(XT2NotSupportEvent xT2NotSupportEvent0) {
        View manualContract$View0 = this.eTT;
        if(manualContract$View0 != null) {
            manualContract$View0.aRA();
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable qu(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable qv(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public Observable qw(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.ManualContract$Presenter
    public void setCameraIndex(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.LiveVideoDisplay
    public void showLiveVideo(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
        String s = null;
        DJILog.d("ManualPresenter", "showLiveVideo in manual presenter " + (liveVideoStream0 == null ? null : liveVideoStream0.getCameraIndex()) + " : " + (liveVideoStream1 == null ? null : liveVideoStream1.getCameraIndex()), new Object[0]);
        CameraIndex cameraIndex0 = liveVideoStream0 == null || !this.y(liveVideoStream0.getCameraIndex()) ? CameraIndex.CAMERA_1 : liveVideoStream0.getCameraIndex();
        DJILog.d("ManualPresenter", "setPresenter = " + cameraIndex0, new Object[0]);
        this.setCameraIndex(cameraIndex0);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("showLiveVideo: {");
        stringBuilder0.append((liveVideoStream0 == null ? null : liveVideoStream0.getCameraIndex().name()));
        stringBuilder0.append(", ");
        if(liveVideoStream1 != null) {
            s = liveVideoStream1.getCameraIndex().name();
        }
        stringBuilder0.append(s);
        stringBuilder0.append("}");
        DJILog.d("ManualPresenter", stringBuilder0.toString(), new Object[0]);
        this.eTT.showLiveVideo(liveVideoStream0, liveVideoStream1);
    }

    private void w(CameraIndex cameraIndex0) {
        if(LiveShareStreamManager.getInstance().avg()) {
            if(this.mAircraftInteractor.aok()) {
                LiveShareStreamManager.getInstance().nk(CameraIndex.FPV.value());
                return;
            }
            LiveShareStreamManager.getInstance().nk(cameraIndex0.value());
        }
    }

    private Observable x(CameraIndex cameraIndex0) {
        return this.dzs.Illlllllllll(cameraIndex0).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false));
    }

    public boolean y(CameraIndex cameraIndex0) {
        return cameraIndex0 != null && cameraIndex0 != CameraIndex.UNKNOWN;
    }

    class com.dji.industry.pilot.manualflight.ManualPresenter.4 {
        static final int[] ctD;

        static {
        }
    }

}

