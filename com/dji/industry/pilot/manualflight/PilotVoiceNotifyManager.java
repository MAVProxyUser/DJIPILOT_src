package com.dji.industry.pilot.manualflight;

import android.content.Context;
import android.media.MediaPlayer;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dji.common.flightcontroller.BatteryThresholdBehavior;
import dji.common.flightcontroller.CompassState;
import dji.common.flightcontroller.FlightAction;
import dji.common.flightcontroller.LandingGearState;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

public class PilotVoiceNotifyManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PilotVoiceNotifyType extends Enum {
        public static final enum PilotVoiceNotifyType ATTI;
        public static final enum PilotVoiceNotifyType AutoGoHomeByPower;
        public static final enum PilotVoiceNotifyType AutoGoHomeByPowerFiveS;
        public static final enum PilotVoiceNotifyType AutoLandBySeriouLowVoltage;
        public static final enum PilotVoiceNotifyType AutoLandBySmart;
        public static final enum PilotVoiceNotifyType CAMERA_USER_GUIDE_ADJUSTMENT;
        public static final enum PilotVoiceNotifyType CAMERA_USER_GUIDE_DOUBLE_CLICK;
        public static final enum PilotVoiceNotifyType CAMERA_USER_GUIDE_SINGLE_CLICK;
        public static final enum PilotVoiceNotifyType CAMERA_USER_GUIDE_ZOOM_SWITCH;
        public static final enum PilotVoiceNotifyType EmmcFull;
        public static final enum PilotVoiceNotifyType FaceDetectionFailed;
        public static final enum PilotVoiceNotifyType FaceDetectionSucceed;
        public static final enum PilotVoiceNotifyType FlyfrbAutoLanding;
        public static final enum PilotVoiceNotifyType FlyfrbTouchAuth;
        public static final enum PilotVoiceNotifyType FlyfrbTouchLimit;
        public static final enum PilotVoiceNotifyType FlyfrbTouchLimitHeight;
        public static final enum PilotVoiceNotifyType FlyfrbTouchLimitToSwitch;
        public static final enum PilotVoiceNotifyType FlyfrbTouchSpecialArea;
        public static final enum PilotVoiceNotifyType GoHome;
        public static final enum PilotVoiceNotifyType GoHomePointRecorded;
        public static final enum PilotVoiceNotifyType GoHomePointUpdated;
        public static final enum PilotVoiceNotifyType HYPERANALYTIC_OPERATION_REMIND;
        public static final enum PilotVoiceNotifyType Landing;
        public static final enum PilotVoiceNotifyType LandingGearDroping;
        public static final enum PilotVoiceNotifyType LandingGearRising;
        public static final enum PilotVoiceNotifyType MULTI_RCS_FLIGHT_CONTROL_LOCKED;
        public static final enum PilotVoiceNotifyType MULTI_RCS_FLIGHT_CONTROL_LOST;
        public static final enum PilotVoiceNotifyType MULTI_RCS_FLIGHT_CONTROL_OBTAINED;
        public static final enum PilotVoiceNotifyType MULTI_RCS_FLIGHT_CONTROL_UNLOCKED;
        public static final enum PilotVoiceNotifyType MULTI_RCS_GIMBAL_1_CONTROL_LOST;
        public static final enum PilotVoiceNotifyType MULTI_RCS_GIMBAL_2_CONTROL_LOST;
        public static final enum PilotVoiceNotifyType MULTI_RCS_GIMBAL_3_CONTROL_LOST;
        public static final enum PilotVoiceNotifyType MULTI_RCS_GIMBAL_CONTROL_OBTAINED;
        public static final enum PilotVoiceNotifyType MULTI_RC_CAN_NOT_SURPASS_FCA;
        public static final enum PilotVoiceNotifyType MULTI_RC_OTHER_RC_SURPASS_FCA_FAILED;
        public static final enum PilotVoiceNotifyType PANORAMA_CAPTURE_START;
        public static final enum PilotVoiceNotifyType PANORAMA_CAPTURE_STOP;
        public static final enum PilotVoiceNotifyType PANORAMA_CAPTURE_SUCCESS;
        public static final enum PilotVoiceNotifyType PIN_LOOKAT_POINT;
        public static final enum PilotVoiceNotifyType PIN_POINT_SUCCESS;
        public static final enum PilotVoiceNotifyType PalmControlEnabled;
        public static final enum PilotVoiceNotifyType PalmControlHome;
        public static final enum PilotVoiceNotifyType RTK_CREATE_ON_FLY_GPS_CONNECTED;
        public static final enum PilotVoiceNotifyType RTK_CREATE_ON_FLY_RTK_CONNECTED;
        public static final enum PilotVoiceNotifyType RTK_LOW_BATTERY;
        public static final enum PilotVoiceNotifyType RTK_SIGNAL_WEAK_ACCURACY_DECLINE;
        public static final enum PilotVoiceNotifyType ReachMaxFlyDistance;
        public static final enum PilotVoiceNotifyType ReachMaxFlyHeight;
        public static final enum PilotVoiceNotifyType SUNBURN_ALERT;
        public static final enum PilotVoiceNotifyType SUNBURN_ALERT_REMOVED;
        public static final enum PilotVoiceNotifyType SdcardError;
        public static final enum PilotVoiceNotifyType SdcardFull;
        public static final enum PilotVoiceNotifyType SeriousLowBattery;
        public static final enum PilotVoiceNotifyType TIME_LAPSE_VIDEO_RENDER_FAIL;
        public static final enum PilotVoiceNotifyType TIME_LAPSE_VIDEO_RENDER_SUCCEED;
        public static final enum PilotVoiceNotifyType TakeOff;
        public static final enum PilotVoiceNotifyType Tomato_Beap_100;
        public static final enum PilotVoiceNotifyType Tomato_Beap_1000;
        public static final enum PilotVoiceNotifyType Tomato_Beap_250;
        public static final enum PilotVoiceNotifyType Tomato_Beap_500;
        public static final enum PilotVoiceNotifyType Tomato_Vision_Tips_Not_Work_All;
        public static final enum PilotVoiceNotifyType Tomato_Vision_Tips_Switch_Off_All;
        public static final enum PilotVoiceNotifyType WEAK_RTK_SIGNAL;
        public static final enum PilotVoiceNotifyType WP_ACTION_DONE;
        public static final enum PilotVoiceNotifyType WP_ACTION_DONE_AND_MOVE_TO_NEXT;
        public static final enum PilotVoiceNotifyType WP_ADD_WAYPOINT;
        public static final enum PilotVoiceNotifyType WP_ADD_WAYPOINT_TING;
        public static final enum PilotVoiceNotifyType WP_ARRIVE_POINT_WITHOUT_ACTION;
        public static final enum PilotVoiceNotifyType WP_ARRIVE_POINT_WITH_ACTION;
        public static final enum PilotVoiceNotifyType WP_ARRIVE_START_POINT_AND_BEGIN_EXECUTION;
        public static final enum PilotVoiceNotifyType WP_EXE_FINISHED_WITH_GOHOME;
        public static final enum PilotVoiceNotifyType WP_EXE_FINISHED_WITH_HOVER;
        public static final enum PilotVoiceNotifyType WP_EXE_FINISHED_WITH_LANDING;
        public static final enum PilotVoiceNotifyType WP_EXE_FINISHED_WITH_RETURN_START_POINT;
        public static final enum PilotVoiceNotifyType WP_EXE_STOPPED;
        public static final enum PilotVoiceNotifyType WP_FINISH_EDITING_MISSION;
        public static final enum PilotVoiceNotifyType WP_FLY_TO_START_POINT;
        public static final enum PilotVoiceNotifyType WP_GO_AROUND_READY_TO_EDIT;
        public static final enum PilotVoiceNotifyType WP_MONITOR_FINISH;
        public static final enum PilotVoiceNotifyType WP_MONITOR_PAUSE;
        public static final enum PilotVoiceNotifyType WP_MOVE_TO_NEXT;
        public static final enum PilotVoiceNotifyType WriteAviatorFail;
        private static final PilotVoiceNotifyType[] eVq;
        private int resId;
        private int soundId;

        static {
        }

        private PilotVoiceNotifyType(String s, int v, int v1) {
        }

        public int getSoundId() {
            return this.soundId;
        }

        public void setSoundId(int v) {
            this.soundId = v;
        }

        public int value() {
        }

        public static PilotVoiceNotifyType valueOf(String s) {
        }

        public static PilotVoiceNotifyType[] values() {
        }
    }

    private CompositeDisposable cCd;
    CameraRepository cNe;
    private MediaPlayer cbV;
    FlightControllerRepository dGo;
    KeyManagerDataRepository dzC;
    private static final int eVe;
    private volatile int eVf;
    private long eVg;
    private static PilotVoiceNotifyManager eVh;
    private FlycState eVi;
    private LandingGearState eVj;
    private FlightAction eVk;
    private BatteryThresholdBehavior eVl;
    private Context mContext;

    static {
    }

    public PilotVoiceNotifyManager(Context context0) {
    }

    private void Illllllllllllllllllllllll(Long long0) throws Exception {
    }

    private void O0(Integer integer0) throws Exception {
    }

    private void O00(Integer integer0) throws Exception {
    }

    private void OO000000000(Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassState compassState0, Integer integer0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycState flycState0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotSoundPlayer pilotSoundPlayer0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotSoundPlayer pilotSoundPlayer0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassState compassState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Byte byte0) throws Exception {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPlayer mediaPlayer0, int v, int v1) {
        LogUtil.saveLog("PlayVoice", "media player play error, what:" + v + " ,extra:" + v1);
        return false;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType pilotVoiceNotifyManager$PilotVoiceNotifyType0) {
    }

    private void aS(Boolean boolean0) throws Exception {
    }

    private void aT(Boolean boolean0) throws Exception {
    }

    private void aU(Boolean boolean0) throws Exception {
    }

    private void aV(Boolean boolean0) throws Exception {
    }

    private ObservableSource aW(Boolean boolean0) throws Exception {
    }

    private ObservableSource aX(Boolean boolean0) throws Exception {
    }

    private void atQ() {
    }

    private static Boolean bV(Object object0) throws Exception {
    }

    private void bW(Object object0) throws Exception {
        if(object0 != null && ((object0 instanceof CompassState))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CompassState)object0));
        }
    }

    private void baD() {
        if(!CommonUtil.isPM430Platform()) {
            return;
        }
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("IsMotorStopLandingMode");
        PilotSoundPlayer pilotSoundPlayer0 = new PilotSoundPlayer();
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey0).map(-..Lambda.PilotVoiceNotifyManager.eAhXvYMSGC1iQR8BdPXfBt6JEso.INSTANCE).observeOn(Schedulers.ekL()).onErrorReturnItem(Boolean.FALSE).doOnDispose(new -..Lambda.PilotVoiceNotifyManager.2A59KihB6aiAyS_C33GG_a8Oey8(pilotSoundPlayer0)).subscribe(new -..Lambda.PilotVoiceNotifyManager.XPk98BNwzcPJbp3OOyUcH-U1l-M(this, pilotSoundPlayer0)));
        FlightControllerKey flightControllerKey1 = FlightControllerKey.create("isLandingConfirmationNeeded");
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.dzC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightControllerKey1).map(-..Lambda.PilotVoiceNotifyManager.-B4voCbYT6xc5oxqHMu43M1RNoc.INSTANCE).observeOn(Schedulers.ekL()).onErrorReturnItem(Boolean.FALSE).subscribe(new -..Lambda.PilotVoiceNotifyManager.hPX88Cx95CYEgGoCxAkCUA5LYjE(this, flightControllerKey0)));
    }

    private void baZ() {
    }

    private void bbX() {
    }

    private void bbY() {
    }

    private void bbZ() {
    }

    private void bca() {
    }

    private void bcb() {
    }

    private void bcc() {
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.dGo.aeG().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.PilotVoiceNotifyManager.-KHx-TGWtF4dW9adHmljaKZXT9k(this)));
    }

    private void bcd() {
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.cNe.acH().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.PilotVoiceNotifyManager.xTyV-PyJve7ACeKFCtmbxF2SqP8(this)));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(this.cNe.acI().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.PilotVoiceNotifyManager.Q1s9MqJzKJANQ7q7uDTGOV_y7Rg(this)));
    }

    private void bce() {
    }

    private void bcf() {
    }

    private static Boolean bz(Object object0) throws Exception {
    }

    public static PilotVoiceNotifyManager getInstance() {
        PilotVoiceNotifyManager pilotVoiceNotifyManager0;
        Class class0 = PilotVoiceNotifyManager.class;
        synchronized(class0) {
            if(PilotVoiceNotifyManager.eVh == null) {
                PilotVoiceNotifyManager.eVh = new PilotVoiceNotifyManager(Pandora.getContext());
            }
            pilotVoiceNotifyManager0 = PilotVoiceNotifyManager.eVh;
        }
        return pilotVoiceNotifyManager0;
    }

    private void hu(boolean z) {
        if(z) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType.GoHomePointUpdated);
        }
    }

    public void init() {
    }

    public static Boolean lambda$-B4voCbYT6xc5oxqHMu43M1RNoc(Object object0) {
    }

    public static void lambda$-KHx-TGWtF4dW9adHmljaKZXT9k(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Byte byte0) {
    }

    public static void lambda$2A59KihB6aiAyS_C33GG_a8Oey8(PilotSoundPlayer pilotSoundPlayer0) {
    }

    public static void lambda$9VnprxqZfHooLuv-stakGB0y8js(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Integer integer0) {
    }

    public static boolean lambda$BOLPUTWv3Qc5Ia8-mx7UeG8yVsM(MediaPlayer mediaPlayer0, int v, int v1) {
    }

    public static ObservableSource lambda$NG6eXtbtkd7KV6d1D_QCSW4cfWs(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Boolean boolean0) {
    }

    public static void lambda$Oobo1ZraYCRX6BBgI-Uahz-Rb-8(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Integer integer0) {
    }

    public static void lambda$Q1s9MqJzKJANQ7q7uDTGOV_y7Rg(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Boolean boolean0) {
        pilotVoiceNotifyManager0.aU(boolean0);
    }

    public static void lambda$XPk98BNwzcPJbp3OOyUcH-U1l-M(PilotVoiceNotifyManager pilotVoiceNotifyManager0, PilotSoundPlayer pilotSoundPlayer0, Boolean boolean0) {
    }

    public static void lambda$dWTKBkuVjRsE2HxWtHRDSD8ETww(PilotVoiceNotifyManager pilotVoiceNotifyManager0, int v) {
    }

    public static Boolean lambda$eAhXvYMSGC1iQR8BdPXfBt6JEso(Object object0) {
    }

    public static void lambda$el7wM3cHicfpuFcNS-Vd9MF-Z_A(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Integer integer0) {
    }

    public static void lambda$hPX88Cx95CYEgGoCxAkCUA5LYjE(PilotVoiceNotifyManager pilotVoiceNotifyManager0, DJIKey dJIKey0, Boolean boolean0) {
    }

    public static ObservableSource lambda$l1xlDxvafDFz1bkg89ic-d9_wgw(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Boolean boolean0) {
        return pilotVoiceNotifyManager0.aX(boolean0);
    }

    public static void lambda$r7lpYflj13PPkvzs9joqcHYhki0(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Long long0) {
        pilotVoiceNotifyManager0.Illllllllllllllllllllllll(long0);
    }

    public static Boolean lambda$rmKrtUyd3hz2PhVUlchvFmKPHTw(CompassState compassState0, Integer integer0, Boolean boolean0) {
    }

    public static void lambda$sCwEErBqEKkZxiBbh1HZFozXuRw(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Boolean boolean0) {
    }

    public static void lambda$vTb_Ff1f6KjAcZbvgAMuvRxUGR0(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Boolean boolean0) {
    }

    public static void lambda$wqsk7UcEw0rM4oEE1dGy2WQ6fuM(PilotVoiceNotifyManager pilotVoiceNotifyManager0, boolean z) {
    }

    public static void lambda$xTyV-PyJve7ACeKFCtmbxF2SqP8(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Boolean boolean0) {
    }

    public static void lambda$yZR5WLBYJqaywl890GC8oKyA3OE(PilotVoiceNotifyManager pilotVoiceNotifyManager0, Object object0) {
    }

    private void qB(int v) {
    }

    private void qC(int v) {
    }

    private void qD(int v) {
    }

    public void stop() {
    }

    class com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager.1 {
        static final int[] eVm;
        static final int[] eVn;
        static final int[] eVo;
        static final int[] eVp;

        static {
        }
    }

}

