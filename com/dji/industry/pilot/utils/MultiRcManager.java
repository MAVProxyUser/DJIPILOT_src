package com.dji.industry.pilot.utils;

import android.app.Activity;
import android.content.DialogInterface;
import android.location.Location;
import com.dji.active.ui.DJIActiveActivity;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.view.MultiRcSurpassNoticeDialog;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.RCAuthority;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.domain.model.MultiRcIndex;
import com.dji.industry.pilot.domain.model.MultiRcLostNotice;
import com.dji.industry.pilot.domain.model.MultiRcSyncData;
import com.dji.industry.pilot.domain.model.MultiRcSyncDataType;
import com.dji.industry.pilot.domain.model.ReceivedMultiRcSyncData;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.flightbase.map.location.LocationClient;
import com.dji.industry.pilot.manualflight.ManualActivity;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.missionflight.library.MissionLibraryActivity;
import com.dji.industry.pilot.missionflight.mapping.MappingActivity;
import com.dji.industry.pilot.missionflight.strip.StripActivity;
import com.dji.industry.pilot.missionflight.waypoint.WaypointActivity;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.hwangjr.rxbus.RxBus;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.fscore.jni.JNIFSEventManager;
import dji.internal.logics.CommonUtil;
import dji.log.DJILog;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.Subject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class MultiRcManager {
    static class LazyHolder {
        private static final MultiRcManager gEU;

        static {
            LazyHolder.gEU = new MultiRcManager(null);
        }

        static MultiRcManager bOL() {
            return LazyHolder.gEU;
        }
    }

    interface MultiRcCanSurpassFcaListener {
        void onValue(boolean arg1);
    }

    private static final String TAG;
    private CompositeDisposable cCd;
    CameraRepository cNe;
    FlightControllerInteractor csP;
    private int dJM;
    DatabaseUpgradeManager dSN;
    AircraftRepository dev;
    FirmwareUpgradeRepository dfZ;
    private KeyPresenter drg;
    MediaRepository eTY;
    private boolean eUB;
    private SimpleDialog gEI;
    private MultiRcSurpassNoticeDialog gEJ;
    private List gEK;
    private Map gEL;
    private boolean gEM;
    private static final int gEN;
    private Subject gEO;
    private Subject gEP;
    private Subject gEQ;
    private Disposable gER;
    private MultiRcCanSurpassFcaListener gES;
    RemoteControllerInteractor mRcInteractor;

    private MultiRcManager() {
    }

    MultiRcManager(com.dji.industry.pilot.utils.MultiRcManager.1 multiRcManager$10) {
    }

    public boolean Gz() {
    }

    private void IIlllllllll(DialogInterface dialogInterface0) {
    }

    private void Il(DialogInterface dialogInterface0) {
        this.gEI = null;
    }

    private void Illllllllllllllllllllllll(byte[] arr_b) {
    }

    private void Illlllllllllllllllllllllll(byte[] arr_b) {
        if(arr_b == null) {
            arr_b = new byte[0];
        }
        this.gEP.onNext(arr_b);
    }

    private void Illllllllllllllllllllllllll(byte[] arr_b) {
    }

    private void Illlllllllllllllllllllllllll(byte[] arr_b) {
    }

    private void Illllllllllllllllllllllllllll(byte[] arr_b) {
        if(arr_b.length != 1) {
            return;
        }
        ReferenceStationSource referenceStationSource0 = ReferenceStationSource.find(arr_b[0]);
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("multi_rc_rtk_type", referenceStationSource0);
    }

    private void Kk(byte[] arr_b) {
        if(arr_b.length != 1) {
            return;
        }
        Integer integer0 = (int)arr_b[0];
        SharedPreferencesUtil.putInt("pref_key_current_rtk_low_battery", integer0.intValue(), false);
        GlobalParamsManager.getInstance().xm(integer0.intValue());
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("multi_rc_rtk_base_station_low_battery_value", integer0);
    }

    private void Kkk(byte[] arr_b) {
    }

    public boolean Mm(CameraIndex cameraIndex0) {
    }

    private void O0000000(Long long0) throws Exception {
    }

    private ObservableSource O00000000(Long long0) throws Exception {
    }

    private void Oooooooo(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void U(Throwable throwable0) throws Exception {
        DJILog.saveLog(("getCanSurpassFCAState has throwable=" + throwable0.getMessage()), "MultiRcManager");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcSyncDataType.MULTI_RC_CAN_SURPASS_FCA_ACK, new byte[]{0});
    }

    public boolean Wwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    public MultiRcIndex Wwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    private String Wwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    private void Wwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReceivedMultiRcSyncData receivedMultiRcSyncData0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcSyncDataType multiRcSyncDataType0, byte[] arr_b) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReceivedMultiRcSyncData receivedMultiRcSyncData0) throws Exception {
        if(receivedMultiRcSyncData0.aqH() == RemoteControllerMode.ChannelA || receivedMultiRcSyncData0.aqH() == RemoteControllerMode.ChannelB) {
            LogUtil.saveLog("MultiRcManager", "receive data=" + receivedMultiRcSyncData0.toString());
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL().Wwwwwwwwwwwwww(new -..Lambda.MultiRcManager.Hz1nIaaIS6J2JBHEurQ3zPJp3oY(this, receivedMultiRcSyncData0)));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        if(z) {
            this.bOo();
        }
        this.Wwwwwwwwwwwwwwwwwwwww(false, 10);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcLostNotice multiRcLostNotice0) throws Exception {
        ArrayList arrayList0 = multiRcLostNotice0.getDevices();
        if(arrayList0 != null && arrayList0.size() > 0) {
            if(arrayList0.contains(RCAuthority.FlightControlAuth)) {
                if(!this.Gz()) {
                    this.Wwwwwwwwwww(multiRcLostNotice0.aqs());
                }
                this.bOj();
            }
            if((arrayList0.contains(RCAuthority.Gimbal1ControlAuth)) || (arrayList0.contains(RCAuthority.Gimbal2ControlAuth)) || (arrayList0.contains(RCAuthority.Gimbal3ControlAuth))) {
                this.bOr();
            }
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcSyncData multiRcSyncData0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcSyncData multiRcSyncData0, RemoteControllerMode[] arr_remoteControllerMode) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReceivedMultiRcSyncData receivedMultiRcSyncData0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcCanSurpassFcaListener multiRcManager$MultiRcCanSurpassFcaListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0, DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, AtomicInteger atomicInteger0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        if(z) {
            this.bOo();
        }
        this.Wwwwwwwwwwwwwwwwwwwww(false, atomicInteger0.get());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcSyncDataType multiRcSyncDataType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcSyncDataType multiRcSyncDataType0, byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcSyncDataType multiRcSyncDataType0, RemoteControllerMode[] arr_remoteControllerMode, byte[] arr_b) {
    }

    public Observable ag(CameraIndex cameraIndex0) {
    }

    public void agt() {
    }

    private void ahX() {
    }

    public boolean aqj() {
    }

    private void asD() {
    }

    private void atQ() {
    }

    private void bOA() {
    }

    private void bOB() {
        Location location0 = LocationClient.getInstance().Illlllllllllllllllllll();
        Location2D location2D0 = new Location2D(location0.getLatitude(), location0.getLongitude());
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.csP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(location2D0).subscribeOn(Schedulers.ekL()).subscribe(-..Lambda.MultiRcManager.mijbEFrBAjnLdQBl7V53jRN6PWw.INSTANCE));
    }

    private void bOC() {
    }

    public Observable bOD() {
    }

    public Observable bOE() {
    }

    public Observable bOF() {
        return this.gEQ.hide();
    }

    private boolean bOG() {
    }

    public Observable bOH() {
    }

    private boolean bOI() {
        boolean z = false;
        boolean z1 = MultiRcAuthority.getInstance().getMultiRcAppsCount() < 2;
        int v = this.bOs() ^ 1;
        Activity activity0 = Navigator.getCurrentActivity();
        boolean z2 = ((activity0 instanceof WaypointActivity)) || ((activity0 instanceof MappingActivity)) || ((activity0 instanceof MissionLibraryActivity)) || ((activity0 instanceof StripActivity));
        if((z1) || v != 0 || (z2) || ((activity0 instanceof ManualActivity))) {
            z = true;
        }
        DJILog.saveLog(("checkCanSurpassFcaDirectly: 只有一个遥控器=" + z1 + "， 控制权轮空=" + ((boolean)v) + ", activity=" + (activity0 == null ? null : activity0.getLocalClassName()) + "， 自动飞行界面=" + z2 + "， 手动飞行界面=" + (activity0 instanceof ManualActivity) + ", so canSurpass = " + z), "MultiRcManager");
        return z;
    }

    private Observable bOJ() {
        boolean z = this.dfZ.isUpgrading();
        boolean z1 = this.dSN.isStarted();
        boolean z2 = this.bOG();
        Activity activity0 = Navigator.getCurrentActivity();
        boolean z3 = false;
        boolean z4 = ((activity0 instanceof WaypointActivity)) || ((activity0 instanceof MappingActivity)) || ((activity0 instanceof MissionLibraryActivity)) || ((activity0 instanceof StripActivity));
        boolean z5 = PilotWaypointMissionOperator.getInstance().bkY();
        if(!z && !z1 && !z2 && !(activity0 instanceof DJIActiveActivity) && !z4 && !z5) {
            z3 = true;
        }
        DJILog.saveLog(("getCanSurpassFCAState: 升级=" + z + "， 精准数据库升级=" + z1 + "， 指南针IMU、校准=" + z2 + "， 激活=" + (activity0 instanceof DJIActiveActivity) + ", activity=" + (activity0 == null ? null : activity0.getLocalClassName()) + "， 自动飞行界面=" + z4 + "， 正在执行任务=" + z5 + ", canSurpass = " + z3), "MultiRcManager");
        return Observable.just(Boolean.valueOf(z3));
    }

    private void bOK() {
    }

    private void bOj() {
    }

    private void bOk() {
    }

    private void bOl() {
    }

    public String bOm() {
        return this.Wwwwwwwwww(this.bOy());
    }

    private void bOn() {
    }

    private void bOo() {
    }

    private void bOp() {
    }

    private void bOq() {
    }

    private void bOr() {
        String s = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1113F8, new Object[]{this.bOm()});  // string:multi_rc_other_rc_disconnect_get_gcas "Remote controller %s transmission 
                                                                                                 // interrupted. Gained control of all gimbals"
        RxBus.aWN().post(new Builder(DiagnosticsType.GIMBAL).gv(s).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.NOTIFY).apo());
    }

    public boolean bOs() {
    }

    private boolean bOt() {
    }

    public boolean bOu() {
    }

    public boolean bOv() {
    }

    public boolean bOw() {
        return (CommonUtil.isMultiRcSupported()) && this.mRcInteractor.agy() == RemoteControllerMode.ChannelA;
    }

    public boolean bOx() {
    }

    public RemoteControllerMode bOy() {
    }

    private void bOz() {
    }

    private void beV() {
        JNIFSEventManager.getInstance().setUploadGPSAndUserIDEnabled(this.Gz());
    }

    private void db(Boolean boolean0) throws Exception {
    }

    private static void dc(Boolean boolean0) throws Exception {
    }

    private ObservableSource dd(Boolean boolean0) throws Exception {
        DJILog.saveLog(("observeRcConnection, rc connect = " + boolean0), "MultiRcManager");
        this.beV();
        return boolean0.booleanValue() ? Observable.timer(3L, TimeUnit.SECONDS).flatMap(new -..Lambda.MultiRcManager.B-u8aPJ_NWN2sEonX84g1V--11U(this)) : Observable.just(new ReceivedMultiRcSyncData(null, RemoteControllerMode.UNKNOWN));
    }

    private static void de(Boolean boolean0) throws Exception {
    }

    private static void df(Boolean boolean0) throws Exception {
        DJILog.e("MultiRcManager", "surpassFCA result: " + boolean0, new Object[0]);
    }

    public static MultiRcManager getInstance() {
    }

    public boolean isMultiRcSupported() {
    }

    public static void lambda$1yKLuCsORUkVjnMbXaf99C3E5BU(MultiRcManager multiRcManager0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$2kS7yghnRIMBC_uttsl_AzSymy0(AtomicInteger atomicInteger0, Long long0) {
    }

    public static void lambda$7xj8MLqPl3vKG3ZZlGr2DfDQocQ(MultiRcManager multiRcManager0, ObservableEmitter observableEmitter0, boolean z) {
    }

    public static ObservableSource lambda$B-u8aPJ_NWN2sEonX84g1V--11U(MultiRcManager multiRcManager0, Long long0) {
    }

    public static void lambda$Bm5mABJrYoJpAUWCyj0sVEhKx1g(MultiRcManager multiRcManager0) {
    }

    public static void lambda$CbWP7EzR7jJhKcVEOtmfxv6h_is(MultiRcManager multiRcManager0, boolean z, AtomicInteger atomicInteger0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$D-5ASmj4JYcUJ4wpfDd5y-oNz0U(MultiRcManager multiRcManager0, ReceivedMultiRcSyncData receivedMultiRcSyncData0) {
    }

    public static void lambda$Dy83V9ljLeiKJwJwgf9UUmB0k7A(MultiRcManager multiRcManager0, DialogInterface dialogInterface0) {
    }

    public static void lambda$EDQyQSYs_rL9Qs_p3zdl21PIQ98(MultiRcManager multiRcManager0, Boolean boolean0) {
    }

    public static void lambda$HNZuZs377dwJGenTTHmtl9rvi_g(MultiRcManager multiRcManager0, MultiRcLostNotice multiRcLostNotice0) {
    }

    public static void lambda$Hz1nIaaIS6J2JBHEurQ3zPJp3oY(MultiRcManager multiRcManager0, ReceivedMultiRcSyncData receivedMultiRcSyncData0) {
    }

    public static void lambda$Ib_d2uBwbZWBkQj5HZKhK62S3_U(MultiRcManager multiRcManager0) {
    }

    public static void lambda$JEi7VkFNpygdCzSuaghZavFnyAA(MultiRcManager multiRcManager0, Long long0) {
    }

    public static ObservableSource lambda$K-g0sZl_QqNDeBXtvS5vFpwyLhk(MultiRcManager multiRcManager0, Boolean boolean0) {
    }

    public static void lambda$N9A5HXkPcqqhk4MBcaKMISfh8Yg(MultiRcManager multiRcManager0, boolean z, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$OA-vcvqQBod91uTmDolu_huf2EY(MultiRcManager multiRcManager0, DialogInterface dialogInterface0) {
    }

    public static void lambda$S74m-u0NZ2oNKMHmEivBkinO2qw(MultiRcManager multiRcManager0) {
    }

    public static void lambda$UNPRLhwtVIkWB9NeSKOAuWXvZGc(MultiRcManager multiRcManager0, int v) {
        multiRcManager0.xo(v);
    }

    public static void lambda$WbCkESH4UEWsWo1FIumnd169w4M(Disposable disposable0, DialogInterface dialogInterface0) {
    }

    public static void lambda$_rgNNgjN1DrQsE7qJvxbVhN42J4(MultiRcManager multiRcManager0, AtomicInteger atomicInteger0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$cm58aTTVRtIwFyqkR_DqW8DiDG4(MultiRcManager multiRcManager0, MultiRcSyncData multiRcSyncData0, RemoteControllerMode[] arr_remoteControllerMode) {
        multiRcManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcSyncData0, arr_remoteControllerMode);
    }

    public static void lambda$e3bGxTeGMYa72PVB1LVU90bZrDU(MultiRcManager multiRcManager0, Boolean boolean0) {
    }

    public static void lambda$jnWJqm0FS295PhgV8fAhE-11Qgc(Boolean boolean0) {
        MultiRcManager.de(boolean0);
    }

    public static void lambda$kBdJlquuiTN-az_C2woomB1Gdwg(MultiRcSyncData multiRcSyncData0, Boolean boolean0) {
    }

    public static void lambda$kUM_6_-bvzlbNzY14sEeAqeToxM(MultiRcManager multiRcManager0, int v) {
        multiRcManager0.xp(v);
    }

    public static void lambda$lmm_Msc_Lj-0qCpeXagr7bW4INI(MultiRcManager multiRcManager0, MultiRcAuthority multiRcAuthority0) {
    }

    public static void lambda$mijbEFrBAjnLdQBl7V53jRN6PWw(Boolean boolean0) {
    }

    public static void lambda$oA9QMk0vJWgZoSCJUgS_CP2fV-4(Boolean boolean0) {
    }

    public static void lambda$yWPk4KrPNKiArzclOq5w9BAXwWM(MultiRcManager multiRcManager0, Throwable throwable0) {
    }

    public void lp(boolean z) {
    }

    private void onAircraftConnected() {
    }

    private void onAircraftDisconnected() {
        if(!this.bOx()) {
            return;
        }
        if(MultiRcAuthority.getInstance().aqf() > 1 && (ProductTypeUtils.Illlllllllllllll(GlobalParamsManager.getInstance().bNK()))) {
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.MultiRcManager.Ib_d2uBwbZWBkQj5HZKhK62S3_U(this)));
        }
        if(this.gER != null && !this.gER.isDisposed()) {
            this.gER.dispose();
        }
    }

    public void onStart() {
    }

    public boolean tooYoung(CameraIndex cameraIndex0) {
    }

    private void xo(int v) {
    }

    private void xp(int v) {
    }

    class com.dji.industry.pilot.utils.MultiRcManager.1 {
        static final int[] cQe;
        static final int[] gET;

        static {
        }
    }

}

