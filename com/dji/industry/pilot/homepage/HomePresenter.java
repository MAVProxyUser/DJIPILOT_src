package com.dji.industry.pilot.homepage;

import android.content.Context;
import android.text.TextUtils;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.BaseConsumer;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.data.exception.TokenInvalidException;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.event.ActiveEvent;
import com.dji.industry.pilot.domain.event.DataUpgradeEvent;
import com.dji.industry.pilot.domain.event.DataUpgradeSuccessEvent;
import com.dji.industry.pilot.domain.event.DroneEvent.ComponentKey;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.domain.model.AircraftBindingStatus;
import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.model.AppActivationState;
import com.dji.industry.pilot.domain.model.AppUpgrade;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.UpgradeRequest;
import com.dji.industry.pilot.domain.model.UserAccountState;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.flightbase.avoidance.ActiveBrakeShakeAlert;
import com.dji.industry.pilot.missionflight.common.operator.WaypointMissionStateChangeListener;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.product.Model;
import dji.data.upgrade.basic.DataUpgradeModuleInterface.TypeDataUpgrade;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.RequestDevice;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.thirdparty.afinal.core.Arrays;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class HomePresenter implements Presenter {
    private static final String TAG;
    private CompositeDisposable cCd;
    CameraRepository cNe;
    UserRepository csM;
    FlightControllerInteractor csN;
    ActivationInteractor csO;
    FlightHubInteractor dQJ;
    DatabaseUpgradeManager dSN;
    AirLinkInteractor dYJ;
    DiagnosticRepository dbj;
    UpgradeSelfRepository dey;
    FirmwareUpgradeRepository dfZ;
    GimbalInteractor dsR;
    CameraInteractor dzs;
    View eFI;
    UpgradeInteractor eFJ;
    PayloadDataRepository eFK;
    AccessoryRepository eFL;
    MissionFlightInteractor eFM;
    private final PublishSubject eFN;
    private ActiveBrakeShakeAlert eFO;
    private DJIKey eFP;
    private String eFQ;
    private static final String eFR;
    private static final String eFS;
    private static Map eFT;
    private static Map eFU;
    private static final String eFV;
    private static final String eFW;
    private DJIDataUpgradeListener eFX;
    private MissionExecutionRecordModel eFY;
    private Disposable eFZ;
    private boolean eGa;
    private List eGb;
    private String eGc;
    private WaypointMissionStateChangeListener eGd;
    private Disposable eGe;
    KeyManagerDataRepository edR;
    AircraftInteractor mAircraftInteractor;
    Context mContext;
    DataLockerRepository mDataLockerRepository;
    RemoteControllerInteractor mRcInteractor;

    static {
    }

    private void A(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        }
    }

    private ObservableSource B(Boolean boolean0) throws Exception {
    }

    private static void Kk(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void Lllllllll(Context context0) {
    }

    private boolean Llllllllllll(String s, String s1) {
        return !TextUtils.isEmpty(s) && !TextUtils.isEmpty(s1) ? Objects.equals(s.substring(0, 8), s1.substring(0, 8)) : true;
    }

    private void QQOOO(Throwable throwable0) throws Exception {
        if((throwable0 instanceof TokenInvalidException)) {
            ToastBox.iT(0x7F11208A);  // string:v2_login_info_expired "Login information expired."
            this.signOut();
        }
    }

    private static void QQOOOO(Throwable throwable0) throws Exception {
    }

    private static void QQOOOOO(Throwable throwable0) throws Exception {
    }

    private static void QQOOOOOO(Throwable throwable0) throws Exception {
    }

    private static void QQOOOOOOO(Throwable throwable0) throws Exception {
    }

    private static void QQOOOOOOOO(Throwable throwable0) throws Exception {
    }

    private void Sssss(long v) {
        if(this.eGe != null && !this.eGe.isDisposed()) {
            this.eGe.dispose();
        }
        TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
        this.eGe = Observable.just(Boolean.valueOf(true)).delay(v, timeUnit0).subscribe(-..Lambda.HomePresenter.-RkvHJ9BYy1sqNMtmOaiLBQ8CMk.INSTANCE);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, String s) throws Exception {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneEvent droneEvent0) {
        if(droneEvent0.anQ() == ComponentKey.Camera && (droneEvent0.isConnected())) {
            switch(droneEvent0.getType()) {
                case 3: 
                case 4: {
                    return true;
                }
                default: {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneEvent droneEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneEvent droneEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex[] arr_cameraIndex) throws Exception {
    }

    static MissionExecutionRecordModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivationState appActivationState0) throws Exception {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0) {
        return homePresenter0.cCd;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivationState appActivationState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraType settingsDefinitions$CameraType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) throws Exception {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingStatus aircraftBindingStatus0) throws Exception {
    }

    static MissionExecutionRecordModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, UserAccountState userAccountState0) throws Exception {
        DJILog.logWriteD("HomePresenter", "rcVer: " + s + " aircraftVer: " + s1 + " account: " + userAccountState0, "HomePresenter");
        return userAccountState0 == UserAccountState.NOT_LOGGED_IN || userAccountState0 == UserAccountState.UNKNOWN ? Arrays.asList(new String[]{""}) : Arrays.asList(new String[]{s, s1});
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingStatus aircraftBindingStatus0) throws Exception {
        DJILog.logWriteD("HomePresenter", "bind state = " + aircraftBindingStatus0.name(), "BindState");
        if(aircraftBindingStatus0.isNeedActive()) {
            this.eFI.aRH();
            return;
        }
        this.eFI.aRI();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CameraType settingsDefinitions$CameraType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, List list0, List list1, int v) {
        homePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, list1, v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, CameraIndex cameraIndex0, String s) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v) {
        boolean z2;
        String s5;
        String s4;
        boolean z1;
        String s3;
        boolean z = true;
        if(((this.dSN.bHM()) || list1.size() != 1 || !list1.contains(TypeDataUpgrade.APP_POLYGON_LOCAL)) && !MultiRcManager.getInstance().Gz()) {
            return;
        }
        int v1 = this.tooYoung(list1);
        if(!list0.isEmpty()) {
            v1 = this.tooYoung(list0);
        }
        String s = AndUtil.iY(v1);
        String s1 = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111FAA, new Object[]{s});  // string:upgrade_data_tip_title "%s Update"
        GlobalParamsManager.getInstance().xk(v1);
        GlobalParamsManager.getInstance().xl(v);
        LogUtil.d("HomePresenter", "APP_CIRCLE_OLD packSize:" + v);
        String s2 = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111FAE, new Object[]{s, (v == 0 ? "" : AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111FAF, new Object[]{v}))});  // string:upgrade_data_to_upgrade "New Fly Safe data found %1$s, %2$sPlease update 
                                                                                                                                                                             // as soon as possible."
        if(list1.contains(TypeDataUpgrade.APP_CIRCLE_OLD)) {
            if(!list0.isEmpty() && (list0.contains(TypeDataUpgrade.APP_CIRCLE_OLD))) {
                s3 = s2 + "";
                z1 = true;
            }
            else {
                s3 = s2;
                z1 = false;
            }
            RxBus.aWN().post(new DataUpgradeEvent(s1, s3, v1, v, z1, true));
        }
        else {
            s3 = s2;
        }
        if((list1.contains(TypeDataUpgrade.APP_POLYGON_LOCAL)) || (list1.contains(TypeDataUpgrade.REMOTE))) {
            if(this.dSN.bHM()) {
                s4 = "";
                s5 = s1;
                z2 = false;
            }
            else if(list1.size() == 1 && (list1.contains(TypeDataUpgrade.APP_POLYGON_LOCAL))) {
                s4 = "";
                z2 = true;
                z = false;
                s5 = "";
            }
            else {
                s5 = s1;
                s4 = s3;
                z2 = false;
            }
            if(!z2 && Model.PHANTOM_4_RTK == GlobalParamsManager.getInstance().bNK()) {
                this.eFI.Oooo(s5, s4 + "");
                RxBus.aWN().post(new DataUpgradeEvent(s5, s4 + "", v1, v, false, false, z2, false));
                return;
            }
            DataUpgradeEvent dataUpgradeEvent0 = new DataUpgradeEvent(s5, s4, v1, v, false, false, z2);
            dataUpgradeEvent0.cl(z);
            RxBus.aWN().post(dataUpgradeEvent0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, AppUpgrade appUpgrade0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeRequest upgradeRequest0, boolean z) {

        class com.dji.industry.pilot.homepage.HomePresenter.2 extends BaseConsumer {
            final HomePresenter eGf;
            final boolean eGg;

            com.dji.industry.pilot.homepage.HomePresenter.2(HomePresenter homePresenter0, boolean z) {
            }

            @Override  // com.dji.industry.pilot.common.BaseConsumer
            public void accept(Object object0) throws Exception {
            }

            @Override  // com.dji.industry.pilot.common.BaseConsumer
            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public DJIUpDeviceType aRR() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aRS() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aRT() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void aRU() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aRV() {
        if(DataOsdGetPushCommon.getInstance().isMotorUp()) {
            LogUtil.e("HomePresenter", "compatibility upgrade return by isMotorUp");
            return false;
        }
        if((this.mAircraftInteractor.acg()) && (SharedPreferencesUtil.getBoolean("pref_key_first_use_m2x_aircraft", true, false))) {
            if(this.aRW()) {
                this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.csN.aeY().subscribe(new -..Lambda.HomePresenter.mWxjHNW7ihWZqjMjWerOLPQ3fSk(this), -..Lambda.HomePresenter.I9mIiEqi3TYsDfhfWvLrRPDuaN4.INSTANCE));
                return false;
            }
            if((this.mAircraftInteractor.aoq()) || (this.mAircraftInteractor.acr())) {
                this.eFI.aRB();
            }
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aRW() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void aRX() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void aRY() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void aRZ() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void aSa() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aSb() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aSc() {
        if(this.mAircraftInteractor.acj() == AircraftModel.MAVIC_2_ENTERPRISE_ADVANCED) {
            return true;
        }
        String s = this.eFQ;
        return s == null ? false : "01.00.0560".compareTo(s) <= 0 && (this.mAircraftInteractor.acr());
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aSd() {
        return this.mAircraftInteractor.aop() ^ 1;
    }

    private void aSh() {
    }

    private void aSi() {
    }

    private void aSj() {
    }

    private void aSk() {
    }

    public void aSl() {
    }

    private void aSm() {

        class com.dji.industry.pilot.homepage.HomePresenter.1 implements DJIDataUpgradeListener {
            final HomePresenter eGf;

            com.dji.industry.pilot.homepage.HomePresenter.1(HomePresenter homePresenter0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason dJIDataUpgradeListener$DataFailReason0) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSv() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSw() {
                LogUtil.w("HomePresenter", "mDataUpgradeManager onDownloadOver");
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSx() {
            }

            private void aSy() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void gS(boolean z) {
            }

            private void gT(boolean z) {
                HomePresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eGf, z);
            }

            public static void lambda$Xpl-83lZ1DTVe5WBfol2k3OCIY4(com.dji.industry.pilot.homepage.HomePresenter.1 homePresenter$10) {
            }

            public static void lambda$mwGmwNOZIj5qdSH58MpJXLSryuo(com.dji.industry.pilot.homepage.HomePresenter.1 homePresenter$10, List list0, List list1, int v) {
            }

            public static void lambda$ubhs9AYjKpkFct2IMwFtmcjtVIs(com.dji.industry.pilot.homepage.HomePresenter.1 homePresenter$10, boolean z) {
                homePresenter$10.gT(z);
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onStart() {
                LogUtil.w("HomePresenter", "mDataUpgradeManager onStart");
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onSuccess() {
                LogUtil.w("HomePresenter", "mDataUpgradeManager onSuccess");
                RxBus.aWN().post(new DataUpgradeSuccessEvent());
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qd(int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qe(int v) {
            }
        }

    }

    private void aSn() {
    }

    private void aSo() {
    }

    private void aSp() {
    }

    private void aSq() {
    }

    private void aSr() {
    }

    private void aSs() {
    }

    private void aSt() {
    }

    private void aSu() {
        if(this.mAircraftInteractor.acr()) {
            this.eFI.gI(false);
        }
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public int acB() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public Observable acR() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aeM() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aea() {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean aex() {
    }

    private Boolean bb(Object object0) throws Exception {
    }

    private static String bc(Object object0) throws Exception {
    }

    private static String bd(Object object0) throws Exception {
    }

    private void be(Object object0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
    }

    private static String bf(Object object0) throws Exception {
    }

    public void checkBindingStatus(ActiveEvent activeEvent0) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public boolean gO(boolean z) {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void gP(boolean z) {
    }

    private void gQ(boolean z) {
    }

    private void gR(boolean z) {
    }

    private void iE(String s) throws Exception {
        if(!TextUtils.isEmpty(s)) {
            this.eFI.iB("pref_key_batter_version_upgrade_warning" + s);
        }
    }

    private String iF(String s) throws Exception {
        return String.valueOf(s) + this.csM.ahv().ZX();
    }

    private void iG(String s) throws Exception {
    }

    private static boolean iH(String s) throws Exception {
        return TextUtils.isEmpty(s) ^ 1;
    }

    private static boolean iI(String s) throws Exception {
    }

    private void iJ(String s) throws Exception {
    }

    private void iK(String s) throws Exception {
    }

    public static void lambda$-RkvHJ9BYy1sqNMtmOaiLBQ8CMk(Boolean boolean0) {
    }

    public static void lambda$07ZUJDsT5D2TXaOa_E3bdOGfeJw(HomePresenter homePresenter0, Object object0) {
    }

    public static void lambda$2Aprz_s6lrk8Uz4STbqd9n3QQrI(HomePresenter homePresenter0, RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
        homePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJICompatibilityUpgradeManager$RequestDevice0);
    }

    public static void lambda$2NKD9SOZfrpDTLFEs3DsnoIf40w(HomePresenter homePresenter0, String s) {
    }

    public static String lambda$75nvlMi4v5lvnUHmVizwDOT_QEE(HomePresenter homePresenter0, String s) {
    }

    public static void lambda$Bc_SLiXmRFUjbQm9zIBuHLoQhLI(HomePresenter homePresenter0, Boolean boolean0) {
        homePresenter0.q(boolean0);
    }

    public static boolean lambda$Bxen-imPwYbBx2Doq2ZJ0cd5NYg(String s) {
    }

    public static boolean lambda$GOWgCTvaw-iulCFGqmudQXwrY04(AppActivationState appActivationState0) {
    }

    public static void lambda$HHMk-5jM331fSLjxVlgF6EhZeH0(Throwable throwable0) {
    }

    public static void lambda$HVlB85R2IdVjMNIG5te2ms4t2u4(HomePresenter homePresenter0, List list0) {
    }

    public static void lambda$I9mIiEqi3TYsDfhfWvLrRPDuaN4(Throwable throwable0) {
    }

    public static void lambda$JwZNRTIkx6XXXHU_NYerlPrgTIo(CameraIndex[] arr_cameraIndex) {
    }

    public static void lambda$Lc4mNO_LG0DiSRDhE56kEoIxcbg(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static boolean lambda$McNC2Wxx3vSmIPUr9x6ZCfP5afA(AircraftBindingStatus aircraftBindingStatus0) {
    }

    public static void lambda$NeRBTtg5cxb6lSOn3i0BIR7Gs4I(HomePresenter homePresenter0, Boolean boolean0) {
        homePresenter0.o(boolean0);
    }

    public static void lambda$O69WdO51O6KSBuyqRr4fhPjM0LY(Throwable throwable0) {
    }

    public static void lambda$OKhquhq5iCwXAqUQBLvw64T6i54(HomePresenter homePresenter0, String s) {
    }

    public static void lambda$QL9Pn3cxh1is6RH2kQ9EJtq6aco(HomePresenter homePresenter0, Throwable throwable0) {
        homePresenter0.QQOOO(throwable0);
    }

    public static void lambda$QvCBSPA0LRumoc869tlInugNR6g(Throwable throwable0) {
    }

    public static void lambda$UP6ZebyobX0Vpn0x0sC4LqgSGaY(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static String lambda$VCtY31l-3ScEBQecioAFjTS35O4(Object object0) {
    }

    public static String lambda$X73h32LZC4NJodg3ZJpdw4Tur-I(Object object0) {
    }

    public static void lambda$XqNIDgv8uz5SGaSjO8jxl_sv6kE(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static void lambda$YfdiTtrmIZEaiw97ZQ4uX2Nl2Xk(HomePresenter homePresenter0, boolean z, AppUpgrade appUpgrade0) {
    }

    public static void lambda$ZqE_5tihEJ0x_AAAQPyku_FGIng(HomePresenter homePresenter0, String s) {
    }

    public static ObservableSource lambda$_Bkvugv1Mt6hjMtX93VmPumhGow(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static void lambda$b-zGAEHOmm_0BEqc15LW5TI26mo(Throwable throwable0) {
    }

    public static List lambda$bemZda0AhM6QwvQ-yn9hNj8i404(String s, String s1, UserAccountState userAccountState0) {
        return HomePresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, userAccountState0);
    }

    public static void lambda$f8nCuUUOM8F6VaRLCOxBiuCDvvk(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static void lambda$i9Ugp_1xWWWfXUEBg6cvxYkJGu4(HomePresenter homePresenter0, CameraIndex cameraIndex0, String s) {
        homePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, s);
    }

    public static void lambda$k3r6JQjiKUnzDGTYsGRwZ-dPK7U(HomePresenter homePresenter0, CameraType settingsDefinitions$CameraType0, CameraIndex cameraIndex0, String s) {
        homePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraType0, cameraIndex0, s);
    }

    public static boolean lambda$llgsLeYx1EYPeSCDKkwDNPsRfas(String s) {
    }

    public static void lambda$mWxjHNW7ihWZqjMjWerOLPQ3fSk(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static void lambda$mx50DdZPLX50aeMHy1rpAVw36QM(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static void lambda$nmOdQ90SxNBymaPXynNHI9mSZi8(Throwable throwable0) {
    }

    public static String lambda$qheITdLrXASK-dI2iGKhrZ1AgV8(Object object0) {
    }

    public static void lambda$rAB8Zm9tOIHaG78AkULuH86Aodc(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static void lambda$rd8_y1PjgJsj34eBI2WKxAyEuYo(HomePresenter homePresenter0, Boolean boolean0) {
    }

    public static Boolean lambda$u7NGZHdb7zN72NwnwcBGeSvuqp4(HomePresenter homePresenter0, Object object0) {
        return homePresenter0.bb(object0);
    }

    public static void lambda$w8g8d6_0_tkkcyoushT7LJBD_NU(HomePresenter homePresenter0, AircraftBindingStatus aircraftBindingStatus0) {
    }

    public static void lambda$ws_pBemBhnHXpUM0iIc2wPmrJRk(Boolean boolean0) {
    }

    public static void lambda$zmY9XdMZnOkjNHCv1ApOGjLzXR0(HomePresenter homePresenter0, String s) {
        homePresenter0.iG(s);
    }

    private void o(Boolean boolean0) throws Exception {
        this.eFI.gJ(boolean0.booleanValue());
    }

    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
    }

    public void onSignOutEvent(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    private void p(CameraIndex cameraIndex0) {
        LogUtil.d("check isAircraftVersionCompatibleToCamera", new Object[0]);
        if(this.eFQ == null) {
            return;
        }
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzs.Il(cameraIndex0).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HomePresenter.i9Ugp_1xWWWfXUEBg6cvxYkJGu4(this, cameraIndex0)));
    }

    private void p(Boolean boolean0) throws Exception {
    }

    private void q(Boolean boolean0) throws Exception {
    }

    private void r(Boolean boolean0) throws Exception {
    }

    private static void s(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.homepage.HomeContract$Presenter
    public void signOut() {
    }

    private void t(Boolean boolean0) throws Exception {
    }

    private void tooSimple(List list0) throws Exception {
    }

    private int tooYoung(List list0) {
    }

    private void u(Boolean boolean0) throws Exception {
    }

    private ObservableSource v(Boolean boolean0) throws Exception {
        return boolean0.booleanValue() ? this.csN.aed().map(new -..Lambda.HomePresenter.75nvlMi4v5lvnUHmVizwDOT_QEE(this)) : Observable.just("");
    }

    private static void w(Boolean boolean0) throws Exception {
    }

    private void x(Boolean boolean0) throws Exception {
    }

    private void y(Boolean boolean0) throws Exception {
    }

    private void z(Boolean boolean0) throws Exception {
    }

    class com.dji.industry.pilot.homepage.HomePresenter.4 {
        static final int[] eGh;

        static {
        }
    }


    class com.dji.industry.pilot.homepage.HomePresenter.3 extends WaypointMissionStateChangeListener {
        final HomePresenter eGf;

        com.dji.industry.pilot.homepage.HomePresenter.3(HomePresenter homePresenter0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionStateChangeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0) {
        }
    }

}

