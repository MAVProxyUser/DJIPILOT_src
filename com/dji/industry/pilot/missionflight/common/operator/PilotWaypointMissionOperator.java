package com.dji.industry.pilot.missionflight.common.operator;

import com.dji.industry.pandora.function.Consumer;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.exception.ErrorCode.WaypointError;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.repository.impl.MissionFlightDataRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager.PilotVoiceNotifyType;
import com.dji.industry.pilot.missionflight.waypoint.setting.DistanceIntervalShotWatcher;
import com.dji.industry.pilot.missionflight.waypoint.setting.PhotoShootWatcher.OnPhotoShotListener;
import com.dji.industry.pilot.missionflight.waypoint.setting.PhotoShootWatcher;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.CustomExpandNameSettings.EnCodingType;
import dji.common.camera.CustomExpandNameSettings.RelativePosition;
import dji.common.camera.CustomExpandNameSettings;
import dji.common.error.DJIError;
import dji.common.flightcontroller.FlightMode;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.flightcontroller.WaypointBreakInfo;
import dji.common.gimbal.Attitude;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.mission.waypointv2.WaypointV2;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.GetCallback;
import dji.keysdk.callback.SetCallback;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class PilotWaypointMissionOperator implements KeyView, PilotWaypointMissionControl {
    class MissionPhotoShotListener implements OnPhotoShotListener {
        final PilotWaypointMissionOperator fxr;

        private MissionPhotoShotListener(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
        }

        MissionPhotoShotListener(PilotWaypointMissionOperator pilotWaypointMissionOperator0, com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.1 pilotWaypointMissionOperator$10) {
        }

        @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.PhotoShootWatcher$OnPhotoShotListener
        public void rI(int v) {
        }
    }

    class PilotWaypointMissionOperatorListener implements PilotMissionControlListener {
        final PilotWaypointMissionOperator fxr;

        private PilotWaypointMissionOperatorListener() {
        }

        PilotWaypointMissionOperatorListener(PilotWaypointMissionOperator pilotWaypointMissionOperator0, com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.1 pilotWaypointMissionOperator$10) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType pilotVoiceNotifyManager$PilotVoiceNotifyType0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent missionDownloadEvent0, WaypointMissionProgressListener waypointMissionProgressListener0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionUploadEvent missionUploadEvent0, WaypointMissionProgressListener waypointMissionProgressListener0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress uploadProgress0, WaypointMissionProgressListener waypointMissionProgressListener0) {
            waypointMissionProgressListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uploadProgress0);
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent missionDownloadEvent0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionEvent missionExecutionEvent0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionUploadEvent missionUploadEvent0) {
        }

        public static void lambda$27YYq_hlx8FD9mkhnNXOYR5o5jw(MissionUploadEvent missionUploadEvent0, WaypointMissionProgressListener waypointMissionProgressListener0) {
        }

        public static void lambda$Jvl7eUtUuBcy8Y-uwIHYDoKiMMo(UploadProgress uploadProgress0, WaypointMissionProgressListener waypointMissionProgressListener0) {
            PilotWaypointMissionOperatorListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uploadProgress0, waypointMissionProgressListener0);
        }

        public static void lambda$Mxh7fSWFQ2DSul608H6LDaDuEXU(MissionDownloadEvent missionDownloadEvent0, WaypointMissionProgressListener waypointMissionProgressListener0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlListener
        public void onExecutionFinish(DJIError dJIError0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlListener
        public void onExecutionStart() {
            LogUtil.saveLog("PilotWaypointMissionOperator", "onExecutionStart: ");
            PilotWaypointMissionOperator.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator.this);
        }
    }

    private static final String TAG;
    private float dID;
    private double dIF;
    private double dIG;
    private DJIKey dIg;
    private DJIKey dIk;
    private final KeyPresenter drg;
    private DJIKey dyZ;
    private DJIKey eBO;
    private DJIKey eSO;
    private FlightMode eTH;
    private DJIKey eZk;
    private boolean feC;
    private LocationCoordinate3D fhh;
    private DJIKey fnJ;
    private static PilotWaypointMissionOperator fwI;
    private DJIKey fwJ;
    private DJIKey fwK;
    private DJIKey fwL;
    private DJIKey fwM;
    private DJIKey fwN;
    private DJIKey fwO;
    private DJIKey fwP;
    private LocationCoordinate3D fwQ;
    private boolean fwR;
    private String fwS;
    private boolean fwT;
    private int fwU;
    private int fwV;
    private Attitude fwW;
    private boolean fwX;
    private final List fwY;
    private final PhotoShootWatcher fwZ;
    private int fxa;
    private List fxb;
    private IWaypointMission fxc;
    private long fxd;
    private long fxe;
    private long fxf;
    private volatile WaypointMissionState fxg;
    private Builder fxh;
    private FlightMode fxi;
    private boolean fxj;
    private MissionFlightDataRepository fxk;
    private MissionUploadParameter fxl;
    private MissionExecutionRecordModel fxm;
    private boolean fxn;
    private PilotMissionControlImpl fxo;
    private MissionExecutionEvent fxp;
    private DistanceIntervalShotWatcher fxq;

    private void Illlllllllllllllllll(Long long0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
        PilotMissionControlImpl pilotMissionControlImpl0 = this.fxo;
        if(pilotMissionControlImpl0 == null) {
            completableEmitter0.onError(new WaypointException(WaypointError.MISSION_CONTROL_NOT_INIT));
            return;
        }
        if(pilotMissionControlImpl0.getCurrentState() != WaypointMissionState.EXECUTION_PAUSED) {
            LogUtil.saveLog("PilotWaypointMissionOperator", "pause mission fail, wrong state " + this.fxo.getCurrentState() + " ," + this.fxo);
            completableEmitter0.onError(new WaypointException(WaypointError.WAYPOINT_MISSION_RESUME_FAILED));
            return;
        }
        completableEmitter0.onComplete();
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Oooooooooo(long v) {
        this.fxk.O00(v).ehu().subscribe();
    }

    private void Q(CameraIndex cameraIndex0) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        dji.common.camera.CustomExpandNameSettings.Builder customExpandNameSettings$Builder0 = new dji.common.camera.CustomExpandNameSettings.Builder();
        customExpandNameSettings$Builder0.setRelativePosition(RelativePosition.POSITION_END);
        customExpandNameSettings$Builder0.setEnCodingType(EnCodingType.UTF8);
        customExpandNameSettings$Builder0.setCustomContent("");
        KeyManager keyManager0 = KeyManager.getInstance();
        CustomExpandNameSettings customExpandNameSettings0 = customExpandNameSettings$Builder0.build();
        com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.8 pilotWaypointMissionOperator$80 = new SetCallback(cameraIndex0) {
            final CameraIndex cPa;
            final PilotWaypointMissionOperator fxr;

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                LogUtil.saveLog("PilotWaypointMissionOperator", "clear folder success " + this.cPa);
            }
        };
        keyManager0.setValue(CameraKey.create("CustomExpandDirectoryNameSettings", cameraIndex0.value()), customExpandNameSettings0, pilotWaypointMissionOperator$80);
    }

    static void Wwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static PhotoShootWatcher Wwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static IWaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    static MissionUploadParameter Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
        return pilotWaypointMissionOperator0.fxl;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0) {
        List list0 = this.fxb;
        if(list0 != null) {
            for(Object object0: list0) {
                ((OnMissionStateChangedListener)object0).onMissionStateChanged(waypointMissionState0);
            }
        }
    }

    static MissionExecutionRecordModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
        return pilotWaypointMissionOperator0.fxm;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionUploadParameter missionUploadParameter0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, long v) {
        pilotWaypointMissionOperator0.fxf = v;
        return v;
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0) throws Exception {

        class com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.2 implements Function {
            final PilotWaypointMissionOperator fxr;
            int retryTime;

            com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.2(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
            }

            public ObservableSource Wwwwwwwwwww(Throwable throwable0) throws Exception {
                int v = this.retryTime;
                this.retryTime = v + 1;
                if(v < 3) {
                    LogUtil.saveLog("PilotWaypointMissionOperator", "missionControlInitCheck retry:" + this.retryTime);
                    return Observable.timer(1L, TimeUnit.SECONDS);
                }
                return Observable.error(throwable0);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {

        class com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.7 implements SingleObserver {
            final PilotWaypointMissionOperator fxr;

            com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.7() {
                PilotWaypointMissionOperator.this = pilotWaypointMissionOperator0;
                super();
            }

            public void Illllllllllllllllll(Long long0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType pilotVoiceNotifyManager$PilotVoiceNotifyType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionUploadParameter missionUploadParameter0) {
        LogUtil.saveLog("PilotWaypointMissionOperator", "updateExecutionRecord: " + missionUploadParameter0);
        this.fxc = missionUploadParameter0.fwl;
        this.fxm = new MissionExecutionRecordModel();
        this.fxm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionUploadParameter0.cIu);
        this.fxm.setName(missionUploadParameter0.name);
        this.fxm.Illlllllllll(missionUploadParameter0.fwm);
        this.fxm.Illllllllllll(missionUploadParameter0.cLS);
        this.fxm.jt(((int)this.fxc.getMissionId()));
        this.fxm.jx(this.fxc.bkB());
        this.fxm.jw(this.fxc.bkB());
        if(missionUploadParameter0.cIu == MissionType.Mapping3D || missionUploadParameter0.cIu == MissionType.Mapping2D) {
            this.fxm.setCurrentIndex(missionUploadParameter0.currentIndex);
            this.fxm.ju(missionUploadParameter0.cIy);
        }
        if(missionUploadParameter0.cIu == MissionType.Strip) {
            this.fxm.setCurrentIndex(missionUploadParameter0.currentIndex);
            this.fxm.er(missionUploadParameter0.cIJ);
        }
        this.fxm.Illllllllll(missionUploadParameter0.cIz);
        this.fxm.jv(missionUploadParameter0.cIA);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, boolean z) {
        pilotWaypointMissionOperator0.fxj = z;
        return z;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, long v) {
        pilotWaypointMissionOperator0.fxe = v;
        return v;
    }

    static PilotMissionControlImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    private Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutionProgress executionProgress0, WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, boolean z) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionUploadParameter missionUploadParameter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMissionStateChangedListener onMissionStateChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, long v) {
    }

    static MissionExecutionRecordModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    static IWaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, IWaypointMission iWaypointMission0) {
    }

    static MissionExecutionEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, MissionExecutionEvent missionExecutionEvent0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, MissionExecutionRecordModel missionExecutionRecordModel0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutionProgress executionProgress0, WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, Consumer consumer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, PilotVoiceNotifyType pilotVoiceNotifyManager$PilotVoiceNotifyType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, WaypointBreakInfo waypointBreakInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointBreakInfo waypointBreakInfo0) {

        class com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.6 implements SingleObserver {
            final PilotWaypointMissionOperator fxr;
            final WaypointBreakInfo fxs;

            com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.6(PilotWaypointMissionOperator pilotWaypointMissionOperator0, WaypointBreakInfo waypointBreakInfo0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
                LogUtil.saveLog("PilotWaypointMissionOperator", "updateExecutionRecord get success: " + missionExecutionRecordModel0);
                if(this.fxs.isInfoValide()) {
                    LogUtil.saveLog("PilotWaypointMissionOperator", "update break point:" + this.fxs);
                    missionExecutionRecordModel0.Wwwwwwwwwwwwwwwwwwwwwwwww(this.fxs.getLatitude());
                    missionExecutionRecordModel0.Wwwwwwwwwwwwwwwwwwwwwwww(this.fxs.getLongitude());
                    missionExecutionRecordModel0.Sssssssss(this.fxs.getAlt());
                    missionExecutionRecordModel0.aF(true);
                    missionExecutionRecordModel0.aH(true);
                    missionExecutionRecordModel0.jw(missionExecutionRecordModel0.WX() - (this.fxs.getBreakPointIndex() + 1));
                    PilotWaypointMissionOperator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxr, missionExecutionRecordModel0);
                    return;
                }
                if(!this.fxr.bkY()) {
                    PilotWaypointMissionOperator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxr, missionExecutionRecordModel0.Ny().longValue());
                }
                this.fxr.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(missionExecutionRecordModel0.WQ(), missionExecutionRecordModel0.Ny().longValue());
                PilotWaypointMissionOperator.Wwwwwwwwwwwwwwwwwwwww(this.fxr);
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, WaypointMissionProgressListener waypointMissionProgressListener0) {
        LogUtil.saveLog("PilotWaypointMissionOperator", "notifyListeners handleExecutionFinish: finished");
        waypointMissionProgressListener0.ix(z);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointMissionOperator pilotWaypointMissionOperator0, boolean z) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionUploadParameter missionUploadParameter0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMissionStateChangedListener onMissionStateChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionProgressListener waypointMissionProgressListener0) {
        if(waypointMissionProgressListener0 != null) {
            this.fwY.add(waypointMissionProgressListener0);
        }
    }

    private static void Xxxxx(Throwable throwable0) throws Exception {
    }

    private void ayo() {

        class com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.1 implements GetCallback {
            final PilotWaypointMissionOperator fxr;

            com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.1(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public IWaypointMission bkK() {
    }

    public Completable bkL() {
    }

    public boolean bkM() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkQ() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkR() {
        LogUtil.saveLog("PilotWaypointMissionOperator", "cancelUploadingMission");
        this.fxj = false;
        this.fxl = null;
        this.fxc = null;
        this.fxh = null;
        PilotMissionControlImpl pilotMissionControlImpl0 = this.fxo;
        if(pilotMissionControlImpl0 != null) {
            return pilotMissionControlImpl0.bkR();
        }
        LogUtil.saveLog("PilotWaypointMissionOperator", "cancel upload mission, mission control not init");
        return Completable.aj(new WaypointException(WaypointError.MISSION_CONTROL_NOT_INIT));
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkS() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkT() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkU() {
        LogUtil.saveLog("PilotWaypointMissionOperator", "stopMission");
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PilotWaypointMissionOperator.4wBhal4W6hcBlhvWmoYfv-18nQQ(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxo.bkU());
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public boolean bkY() {
        WaypointMissionState waypointMissionState0 = this.getCurrentState();
        return waypointMissionState0 == WaypointMissionState.EXECUTING || waypointMissionState0 == WaypointMissionState.EXECUTION_PAUSED || waypointMissionState0 == WaypointMissionState.UPLOADING;
    }

    public MissionType bkZ() {
        return this.fxl == null ? null : this.fxl.cIu;
    }

    public MissionUploadParameter bla() {
    }

    public IWaypointMission blb() {
    }

    public MissionExecutionRecordModel blc() {
    }

    public Single bld() {
    }

    private Completable ble() {
    }

    private void blf() {
    }

    private void blg() {
    }

    private void blh() {
    }

    private void bli() {
        LogUtil.saveLog("PilotWaypointMissionOperator", "handleExecutionPause: mWaypointMission=" + this.fxc);
        this.fxe = System.currentTimeMillis();
        if(this.fxc != null) {
            this.blw();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.OrN1XIEvgi_xCgA6SPaSxjTdlJ0.INSTANCE);
            if(this.fxo.bkO()) {
                com.dji.industry.pilot.domain.model.Diagnostics.Builder diagnostics$Builder0 = new com.dji.industry.pilot.domain.model.Diagnostics.Builder(DiagnosticsType.FLIGHT_CONTROLLER);
                RxBus.aWN().post(diagnostics$Builder0.gv("Mission interrupted. Fly aircraft manually").Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action.Insert).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.NOTIFY).apo());
            }
            this.blx();
        }
    }

    private void blj() {
    }

    private void blk() {
    }

    public boolean bll() {
        return (PilotWaypointMissionOperator.getInstance().bkY()) && (!MultiRcManager.getInstance().Gz() || PilotWaypointMissionOperator.getInstance().blc() == null);
    }

    private void blm() {
    }

    private void bln() {
    }

    private void blo() {
    }

    private void blp() {
    }

    private void blq() {
    }

    private void blr() {
    }

    private void bls() {
        synchronized(this) {
            LogUtil.saveLog("PilotWaypointMissionOperator", "handleExecutionReconnected");
            this.fxk.afM().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleObserver() {
                final PilotWaypointMissionOperator fxr;

                private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionProgressListener waypointMissionProgressListener0) {
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
                }

                public static void lambda$uXpso-Rz4FTi2U1LgsytT1QX7gA(com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.3 pilotWaypointMissionOperator$30, WaypointMissionProgressListener waypointMissionProgressListener0) {
                }

                @Override  // io.reactivex.SingleObserver
                public void onError(Throwable throwable0) {
                }

                @Override  // io.reactivex.SingleObserver
                public void onSubscribe(Disposable disposable0) {
                }

                @Override  // io.reactivex.SingleObserver
                public void onSuccess(Object object0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MissionExecutionRecordModel)object0));
                }
            });
        }
    }

    public MissionExecutionEvent blt() {
    }

    public float blu() {
    }

    public float blv() {
        MissionExecutionEvent missionExecutionEvent0 = this.fxp;
        if(missionExecutionEvent0 != null) {
            int v = missionExecutionEvent0.getTargetWaypointIndex();
            IWaypointMission iWaypointMission0 = this.fxc;
            if((iWaypointMission0 instanceof WaypointMissionV2Impl)) {
                List list0 = ((WaypointMissionV2Impl)iWaypointMission0).blI().getWaypointList();
                return list0 == null || v >= list0.size() ? 50.0f : ((float)((WaypointV2)list0.get(v)).getAltitude());
            }
            if((iWaypointMission0 instanceof WaypointMissionV1Impl)) {
                List list1 = ((WaypointMissionV1Impl)iWaypointMission0).blH().getWaypointList();
                return list1 == null || v >= list1.size() ? 50.0f : ((Waypoint)list1.get(v)).altitude;
            }
        }
        return 50.0f;
    }

    private void blw() {
        if(this.fxm != null) {
            LocationCoordinate3D locationCoordinate3D0 = this.getAircraftLocation();
            if(locationCoordinate3D0 == null) {
                LogUtil.saveLog("PilotWaypointMissionOperator", "save execution record but mAircraftLocation is null");
                this.drg.onStart();
            }
            else {
                this.fxm.Wwwwwwwwwwwwwwwwwwwwwwwww(locationCoordinate3D0.getLatitude());
                this.fxm.Wwwwwwwwwwwwwwwwwwwwwwww(locationCoordinate3D0.getLongitude());
                this.fxm.Sssssssss(locationCoordinate3D0.getAltitude());
                this.fxm.aH(false);
            }
            this.fxm.aF(this.fxo.bkM());
            this.fxm.setHeading(this.dID);
            Attitude attitude0 = this.fwW;
            if(attitude0 != null) {
                this.fxm.setGimbalPitch(attitude0.getPitch());
            }
            LogUtil.saveLog("PilotWaypointMissionOperator", "update execution record " + this.fxm);
            this.fxk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxm).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleObserver() {
                final PilotWaypointMissionOperator fxr;

                {
                    PilotWaypointMissionOperator.this = pilotWaypointMissionOperator0;
                    super();
                }

                public void Illllllllllllllllll(Long long0) {
                }

                @Override  // io.reactivex.SingleObserver
                public void onError(Throwable throwable0) {
                    LogUtil.saveLog("PilotWaypointMissionOperator", "save record failed: " + throwable0.getMessage());
                }

                @Override  // io.reactivex.SingleObserver
                public void onSubscribe(Disposable disposable0) {
                }

                @Override  // io.reactivex.SingleObserver
                public void onSuccess(Object object0) {
                    this.Illllllllllllllllll(((Long)object0));
                }
            });
        }
    }

    private void blx() {

        class com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.5 implements GetCallback {
            final PilotWaypointMissionOperator fxr;

            com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.5(PilotWaypointMissionOperator pilotWaypointMissionOperator0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void bly() {
    }

    private void blz() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable ca(Object object0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable cb(Object object0) {
    }

    private LocationCoordinate3D getAircraftLocation() {
        return this.fwR ? this.fwQ : this.fhh;
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public WaypointMissionState getCurrentState() {
    }

    public static PilotWaypointMissionOperator getInstance() {
        if(PilotWaypointMissionOperator.fwI == null) {
            Class class0 = PilotWaypointMissionOperator.class;
            synchronized(class0) {
                if(PilotWaypointMissionOperator.fwI == null) {
                    PilotWaypointMissionOperator.fwI = new PilotWaypointMissionOperator();
                }
                return PilotWaypointMissionOperator.fwI;
            }
        }
        return PilotWaypointMissionOperator.fwI;
    }

    public List getPointList() {
    }

    private void iw(boolean z) {
        synchronized(this) {
            LogUtil.saveLog("PilotWaypointMissionOperator", "isV2Mission:" + z + ",mission-control:" + this.fxo);
            if(this.fxo != null && ((z) && ((this.fxo instanceof PilotMissionControlImplV1)) || !z && ((this.fxo instanceof PilotMissionControlImplV2)) || !this.fxo.bkP())) {
                this.fxo.destroy();
                this.fxo = null;
            }
            if(this.fxo == null) {
                this.fxo = z ? new PilotMissionControlImplV2(new PilotWaypointMissionOperatorListener(this, null)) : new PilotMissionControlImplV1(new PilotWaypointMissionOperatorListener(this, null));
            }
        }
    }

    private int jy(String s) {
    }

    public static void lambda$1VsxXS3pxCVK8UxqeHpr5U9KGo8(Throwable throwable0) {
        PilotWaypointMissionOperator.Xxxxx(throwable0);
    }

    public static void lambda$4wBhal4W6hcBlhvWmoYfv-18nQQ(PilotWaypointMissionOperator pilotWaypointMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$CCTLCSAK3BzBpcMzuGgppuBX65k(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$DQlM5CyHvGZ5QAFyJINlBDpBuSw(PilotWaypointMissionOperator pilotWaypointMissionOperator0, MissionUploadParameter missionUploadParameter0) {
    }

    public static void lambda$H67yQx6u0IvwSXdyVtJPI19HWEs(PilotWaypointMissionOperator pilotWaypointMissionOperator0, CompletableEmitter completableEmitter0) {
        pilotWaypointMissionOperator0.Kkkkkkkkkkkkkkkkkkkkkkk(completableEmitter0);
    }

    public static void lambda$JRD-DKB4CcxT44D1Z3uXPnHVVtg(PilotWaypointMissionOperator pilotWaypointMissionOperator0, CompletableEmitter completableEmitter0) {
        pilotWaypointMissionOperator0.Kkkkkkkkkkkkkkkkkkkkkk(completableEmitter0);
    }

    public static void lambda$JcDunGzN4NDdQkh1nykQLAC6Psw(PilotWaypointMissionOperator pilotWaypointMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$NTsyqtj2O0OtSP4b2Jzlbj3TzIo(boolean z, WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    public static void lambda$R4JshSPbEZedWxwazwzHsONc3YE(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) {
        PilotWaypointMissionOperator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iWaypointMission0, completableEmitter0);
    }

    public static void lambda$SfFm0ofA-YvJitAfg57Zt_QScLU(PilotWaypointMissionOperator pilotWaypointMissionOperator0, IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$_Z4nRVD9E1nOs1X99qTJa6ndeiA(ExecutionProgress executionProgress0, WaypointMissionProgressListener waypointMissionProgressListener0) {
        PilotWaypointMissionOperator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executionProgress0, waypointMissionProgressListener0);
    }

    public static void lambda$aGEcpe94J7p4uaqrd1A6tPh8p6I(IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$e4APWFmOm8Y0PqeJWzdz20oIY9w(PilotWaypointMissionOperator pilotWaypointMissionOperator0, Consumer consumer0) {
    }

    public static void lambda$edZvR0Dj9J-zFLWDytTDXRH1sYo(PilotWaypointMissionOperator pilotWaypointMissionOperator0, IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$gg6T6kAUsXl3xjnGf_8UuLITbc4(WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    public static void lambda$hIz_Ua_FaYTT4pDUZRkrh6Fsqlw(PilotWaypointMissionOperator pilotWaypointMissionOperator0, Long long0) {
    }

    public static void lambda$hl2kp3ZWgSwt7y7gfjQdDYnCHWQ(PilotWaypointMissionOperator pilotWaypointMissionOperator0, WaypointMissionProgressListener waypointMissionProgressListener0) {
        pilotWaypointMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionProgressListener0);
    }

    public static Boolean lambda$iF8bKrCJgQrIWZU9AQCvA7Tf4oQ(long v, MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    public static void lambda$lnh5xGs2SEi-ni-kv7KieaPx2Wc(ExecutionProgress executionProgress0, WaypointMissionProgressListener waypointMissionProgressListener0) {
    }

    public static void lambda$qdcDA9EjTOJ-JmVzh2Nz2vMLlng(PilotWaypointMissionOperator pilotWaypointMissionOperator0, WaypointMissionState waypointMissionState0) {
        pilotWaypointMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionState0);
    }

    public static void lambda$uz-oCuP_6o4bbt693_VivOxnwFk(PilotWaypointMissionOperator pilotWaypointMissionOperator0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$vybuN-P8uYGeoUk_JgbzaoiIuw0(PilotWaypointMissionOperator pilotWaypointMissionOperator0, IWaypointMission iWaypointMission0, CompletableEmitter completableEmitter0) {
    }

    public static ObservableSource lambda$yUX4ZXUJEeL3r1fXKVdqhTgS1NM(PilotWaypointMissionOperator pilotWaypointMissionOperator0, Observable observable0) {
    }

    public static void lambda$zek9pqrAGntE9_SgIJXhDQL2WmI(PilotWaypointMissionOperator pilotWaypointMissionOperator0, WaypointMissionProgressListener waypointMissionProgressListener0) {
        pilotWaypointMissionOperator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionProgressListener0);
    }

    public void rH(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dyZ)) {
            this.fhh = (LocationCoordinate3D)object0;
            return;
        }
        if(dJIKey0.equals(this.fwJ)) {
            this.fwQ = (LocationCoordinate3D)object0;
            return;
        }
        if(dJIKey0.equals(this.dIk)) {
            LogUtil.saveLog("PilotWaypointMissionOperator", "rtk enable " + object0);
            this.fwR = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.fwO)) {
            int v = (int)(((Integer)object0));
            if(v <= 0) {
                v = 99;
            }
            this.fwU = v;
            return;
        }
        if(this.fwK.equals(dJIKey0)) {
            this.fwT = ((Boolean)object0).booleanValue();
            return;
        }
        if(this.fwM.equals(dJIKey0)) {
            this.dIG = (double)(((Double)object0));
            return;
        }
        if(this.fwL.equals(dJIKey0)) {
            this.dIF = (double)(((Double)object0));
            return;
        }
        if(this.fwN.equals(dJIKey0)) {
            this.fwS = String.valueOf(object0);
            return;
        }
        if(this.fnJ.equals(dJIKey0)) {
            int v1 = (int)(((Integer)object0));
            if(v1 > 0) {
                this.fwV = v1;
                return;
            }
        }
        else {
            if(this.dIg.equals(dJIKey0)) {
                this.dID = ((Double)object0).floatValue();
                return;
            }
            if(this.eZk.equals(dJIKey0)) {
                this.feC = ((Boolean)object0).booleanValue();
                return;
            }
            if(this.eBO.equals(dJIKey0)) {
                this.fwW = (Attitude)object0;
                return;
            }
            if(this.fwP.equals(dJIKey0)) {
                this.fwX = ((int)(((Integer)object0))) == 20;
                LogUtil.saveLog("PilotWaypointMissionOperator", "push waypointV2:" + this.fwX + ",mission-control:" + this.fxo);
                if(this.fxo == null) {
                    this.iw(this.fwX);
                }
                this.blx();
            }
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator.9 {
        static final int[] fxt;

        static {
        }
    }

}

