package com.dji.industry.pilot.missionflight.strip;

import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.data.model.missionflight.StripMissionModel;
import com.dji.industry.pilot.data.model.missionflight.StripWaylineModel;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.common.operator.ExecutionProgress;
import com.dji.industry.pilot.missionflight.common.operator.MissionDownloadEvent;
import com.dji.industry.pilot.missionflight.common.operator.PilotMissionResumeType;
import com.dji.industry.pilot.missionflight.common.operator.UploadProgress;
import com.dji.industry.pilot.missionflight.mapping.checklist.ExecuteState;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListModel;
import com.dji.industry.pilot.missionflight.mapping.checklist.PrepareState;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.StripAreaSelectChangeListener;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripCameraType;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripParameter;
import com.dji.industry.pilot.missionflight.strip.util.StripUtils;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.keysdk.DJIKey;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

public class StripPresenter implements KeyView, Presenter, MissionChangeObserver, StripAreaSelectChangeListener {
    private static final String TAG;
    private final CompositeDisposable cCd;
    private KeyPresenter drg;
    private MissionWorkMode dro;
    private DJIKey dzb;
    CameraInteractor dzs;
    MissionFlightInteractor eFM;
    private int euD;
    private static final int fDe;
    private final List fDf;
    private MissionExecutionRecordModel fDi;
    private boolean fDj;
    private MissionType fDk;
    private List fDm;
    private long fDn;
    private String fDo;
    private boolean fDp;
    private boolean fDq;
    private final View fJC;
    StripSettingManager fJE;
    private StripMissionOperator fJF;
    private StripMissionModel fJG;
    private StripProgressListener fJH;
    private Intent mIntent;

    static {
    }

    @Inject
    public StripPresenter(View stripContract$View0) {
        this.cCd = new CompositeDisposable();
        this.fDf = Arrays.asList(new String[]{"Phantom 4 Camera", "Phantom 4 Professional Camera", "Phantom 4 Advanced Camera", "Phantom 4 Pro V2.0 Camera", "Phantom 4 RTK Camera"});
        this.fDm = new ArrayList();
        this.fDo = "";
        this.fJH = new StripProgressListener() {
            final StripPresenter fJI;

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Ooooooooo(long v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Wwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent missionDownloadEvent0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.StripMissionOperator$StripProgressListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress uploadProgress0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutionProgress executionProgress0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress uploadProgress0) {
                LogUtil.d(StripPresenter.access$100(), "onUploadUpdate: " + uploadProgress0.getProgress());
                PrepareState prepareState0 = new PrepareState(1);
                prepareState0.sH(uploadProgress0.getProgress());
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(prepareState0);
            }

            private void Zz(Throwable throwable0) throws Exception {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void blB() {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void blC() {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void blD() {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void blE() {
                LogUtil.d("com.dji.industry.pilot.missionflight.strip.StripPresenter", "onExecutionResume: ");
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI, MissionWorkMode.RUNNING);
                ExecuteState executeState0 = new ExecuteState();
                executeState0.setState(5);
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executeState0);
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI, null);
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void blF() {
            }

            private void boV() throws Exception {
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PrepareState(0));
            }

            private void boW() throws Exception {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.StripMissionOperator$StripProgressListener
            public void boo() {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.StripMissionOperator$StripProgressListener
            public void bop() {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void ix(boolean z) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.StripMissionOperator$StripProgressListener
            public void jL(String s) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.StripMissionOperator$StripProgressListener
            public void jM(String s) {
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI).jI(Pandora.getContext().getString(0x7F1111C6, new Object[]{s}));  // string:mapping_load_next_wayling_error "Auto upload failed: %s. Check and try again"
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI).bnJ();
            }

            public static void lambda$1ZJBdqZJRGc0xNgwaQWPlOlWlsU(com.dji.industry.pilot.missionflight.strip.StripPresenter.3 stripPresenter$30) {
                stripPresenter$30.boW();
            }

            public static void lambda$NnYsHad3XU1lbAlicQEEPYpuuf0(com.dji.industry.pilot.missionflight.strip.StripPresenter.3 stripPresenter$30, Throwable throwable0) {
            }

            public static void lambda$ykynVtlmnzYGGf62xaB4NW8NdSk(com.dji.industry.pilot.missionflight.strip.StripPresenter.3 stripPresenter$30) {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void onDisconnect() {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.StripMissionOperator$StripProgressListener
            public void onExecutionStart() {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void onUploadStart() {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.StripMissionOperator$StripProgressListener
            public void st(int v) {
            }
        };
        this.fJC = stripContract$View0;
    }

    private static SingleSource Ccccccccc(Throwable throwable0) throws Exception {
    }

    private void Cccccccccc(Throwable throwable0) throws Exception {
    }

    public void Illlllllllllll(Long long0) {
    }

    private SingleSource Illlllllllllllll(Long long0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
        String s = this.dzs.Wwwwwwwwwwwwwwwwwwwww(CameraIndex.CAMERA_1);
        if(!this.fDo.equals(s) && (this.fDf.contains(s))) {
            if(!this.fJE.jZ(s)) {
                -..Lambda.StripPresenter.cqnXbMv4iY1brruGb_1HsXotpKY -$$Lambda$StripPresenter$cqnXbMv4iY1brruGb_1HsXotpKY0 = new -..Lambda.StripPresenter.cqnXbMv4iY1brruGb_1HsXotpKY(this, s, completableEmitter0);
                -..Lambda.StripPresenter.bRFqaR6Qmfn465kiedSOYljM2kg -$$Lambda$StripPresenter$bRFqaR6Qmfn465kiedSOYljM2kg0 = new -..Lambda.StripPresenter.bRFqaR6Qmfn465kiedSOYljM2kg(this, s, completableEmitter0);
                this.fJC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$StripPresenter$cqnXbMv4iY1brruGb_1HsXotpKY0, -$$Lambda$StripPresenter$bRFqaR6Qmfn465kiedSOYljM2kg0);
                return;
            }
            completableEmitter0.onComplete();
            return;
        }
        completableEmitter0.onComplete();
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    private CompletableSource Ssssss(Integer integer0) throws Exception {
    }

    private CompletableSource Sssssss(Integer integer0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
        this.Illlllllllllll(mappingCameraModel0.Ny());
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public void Wwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
    }

    static MissionExecutionRecordModel Wwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
        return stripPresenter0.fDi;
    }

    static MissionWorkMode Wwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
        return stripPresenter0.dro;
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
        return stripPresenter0.fDn;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
        return stripPresenter0.fDj;
    }

    private WaypointException Wwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    private static StripMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
        return missionExecutionRecordModel0 != null && (this.fJE.M(missionExecutionRecordModel0.getCurrentIndex(), missionExecutionRecordModel0.WX())) && (Location2D.Wwwwwwwwwwwwwwwwww(missionExecutionRecordModel0.WR(), missionExecutionRecordModel0.WS()));
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    static StripParameter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws Exception {
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletableEmitter completableEmitter0) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void void0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0, MappingCameraModel mappingCameraModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletableEmitter completableEmitter0) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void void0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode missionWorkMode0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0, int v) {
    }

    static StripMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0, StripMissionModel stripMissionModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter stripPresenter0, MissionWorkMode missionWorkMode0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    private SingleSource Zzz(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aC(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aD(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aI(List list0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String access$100() {
        return StripPresenter.TAG;
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    private void ajs() {
    }

    public void ar(List list0) {
    }

    public void as(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$StripAreaSelectChangeListener
    public void at(List list0) {
    }

    private void au(List list0) throws Exception {
    }

    private static List av(List list0) throws Exception {
    }

    private void aw(List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ay(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkQ() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkR() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkS() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkT() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkU() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public boolean bkY() {
    }

    private Completable boA() {
    }

    private Completable boC() {
    }

    private MappingCheckListModel boD() {
    }

    public LocationCoordinate3D boE() {
        WaypointMission waypointMission0 = this.fJF.blH();
        if(waypointMission0 != null) {
            LogUtil.saveLog(StripPresenter.TAG, "operator.getMission() count:" + waypointMission0.getWaypointCount());
            Waypoint waypoint0 = (Waypoint)waypointMission0.getWaypointList().get(0);
            return new LocationCoordinate3D(waypoint0.coordinate.getLatitude(), waypoint0.coordinate.getLongitude(), waypoint0.altitude);
        }
        LogUtil.saveLog(StripPresenter.TAG, "operator.getMission() is null,get from SettingManager.getCachePPEWaypoints");
        DJILatLng dJILatLng0 = (DJILatLng)this.fJE.bqo().get(0);
        return dJILatLng0 == null ? null : new LocationCoordinate3D(dJILatLng0.getLatitude(), dJILatLng0.getLongitude(), ((float)dJILatLng0.altitude));
    }

    private boolean boF() {
    }

    private boolean boG() {
    }

    private void boH() {
    }

    private void boI() {

        class com.dji.industry.pilot.missionflight.strip.StripPresenter.4 implements SingleObserver {
            final StripPresenter fJI;

            com.dji.industry.pilot.missionflight.strip.StripPresenter.4(StripPresenter stripPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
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

    private void boN() throws Exception {
    }

    private void boO() throws Exception {
    }

    private void boT() throws Exception {
    }

    private Boolean boU() throws Exception {
        return this.fDi == null ? Boolean.valueOf(false) : Boolean.valueOf(true);
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$Presenter
    public Completable boc() {
        return Single.Wwwwwwwwwwwwwwww(new -..Lambda.StripPresenter.MWLn-pf_5gNMArY3Y_wKfAk5CNc(this)).Kkkkkkkkk(new -..Lambda.StripPresenter.TeKLauDOj9CqmOtAANo-ctzA6DQ(this)).flatMapCompletable(new -..Lambda.StripPresenter.GCmtAUuYtEa_75hcGIL108dU9zc(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$Presenter
    public boolean boe() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$Presenter
    public Completable bof() {
    }

    private void bov() {

        class com.dji.industry.pilot.missionflight.strip.StripPresenter.1 implements CompletableObserver {
            final StripPresenter fJI;

            com.dji.industry.pilot.missionflight.strip.StripPresenter.1(StripPresenter stripPresenter0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    private void bow() {

        class com.dji.industry.pilot.missionflight.strip.StripPresenter.2 implements SingleObserver {
            final MissionExecutionRecordModel fDt;
            final StripPresenter fJI;

            com.dji.industry.pilot.missionflight.strip.StripPresenter.2(StripPresenter stripPresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) {
                StripWaylineModel stripWaylineModel0 = stripMissionModel0.abn();
                if(stripWaylineModel0 != null && stripWaylineModel0.aaR() == null) {
                    stripWaylineModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraType.P4));
                }
                MissionWorkMode missionWorkMode0 = this.fJI.box();
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI, missionWorkMode0);
                this.fJI.fJE.jX(this.fDt.Xb());
                this.fJI.fJE.Wwwwwwwwwwwwwwwwwwwww(stripMissionModel0);
                int v = this.fDt.getCurrentIndex();
                this.fJI.fJE.tl(v);
                int v1 = this.fJI.fJE.sM(v);
                this.fJI.fJC.sq(v1);
                if(this.fJI.box() == MissionWorkMode.PAUSED) {
                    ExecuteState executeState0 = new ExecuteState();
                    executeState0.setState(2);
                    this.fJI.fJC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executeState0);
                    StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI, this.fDt);
                }
                StripMissionModel stripMissionModel1 = stripMissionModel0.abo();
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI, stripMissionModel1);
                StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI, this.fDt.WP());
                this.fJI.fJF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fJI), v);
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwww(((StripMissionModel)object0));
            }
        }

    }

    private MissionWorkMode box() {
    }

    private Completable boz() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void brA() throws Exception {
    }

    private void brB() throws Exception {
    }

    private Boolean brC() throws Exception {
    }

    private void brD() throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$Presenter
    public Completable brn() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$Presenter
    public Completable bro() {
    }

    private Single brv() {
    }

    private StripParameter brw() {
    }

    public void brx() {
        Disposable disposable0 = this.eFM.Zf().Kkkkkkk(-..Lambda.StripPresenter.UYNcm-w-8rp0A-Y-GTndLUigskQ.INSTANCE).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.StripPresenter.nB_EYLl_h_HOL1dBaOxuD3JPefU(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void bry() throws Exception {
    }

    private void brz() throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable ca(Object object0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable cb(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Void)object0));
    }

    private CompletableSource cd(Boolean boolean0) throws Exception {
    }

    private SingleSource ce(Boolean boolean0) throws Exception {
    }

    private CompletableSource cf(Boolean boolean0) throws Exception {
    }

    private SingleSource cg(Boolean boolean0) throws Exception {
    }

    private SingleSource ch(Boolean boolean0) throws Exception {
    }

    public Single eB(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public WaypointMissionState getCurrentState() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.StripContract$Presenter
    public Completable iU(boolean z) {
    }

    private WaypointException jN(String s) {
    }

    public static void lambda$-12ANLrfR1_eY3lenUngIE-HZSc(StripPresenter stripPresenter0) {
    }

    public static CompletableSource lambda$-MoH32jx6AihH5wT_R9lUb9k-AU(StripPresenter stripPresenter0, Boolean boolean0) {
    }

    public static CompletableSource lambda$0bEaaqQcqmeO-skVqCzJfMdHA6Q(StripPresenter stripPresenter0, StripMissionModel stripMissionModel0) {
    }

    public static SingleSource lambda$26Y-Z4AXUUsoqB__a1BR3KsIP_U(StripPresenter stripPresenter0, StripMissionModel stripMissionModel0) {
    }

    public static void lambda$3EbCir6bm0TD1IsSvfpcGXp9akI(StripPresenter stripPresenter0) {
    }

    public static StripMissionModel lambda$49-cBUaJGx4QqD_In3P_v843I1o(StripMissionModel stripMissionModel0) {
    }

    public static void lambda$4MZpTpgSyJovxrfaq3ZQ5O-W3bQ(StripPresenter stripPresenter0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$5Z1ZLT8KFVh_FFEisjnXMPIWFck(StripPresenter stripPresenter0) {
    }

    public static SingleSource lambda$6DZFzXJvozWJg-i3DVuPuRs78fo(StripMissionModel stripMissionModel0) {
    }

    public static SingleSource lambda$7Hcf4riD8wlE3AOFp1PYtpK3Ga0(StripPresenter stripPresenter0, Boolean boolean0) {
    }

    public static SingleSource lambda$7QUkyBOB2rk_XVk4b-tRPTJHFEc(String s, MissionType missionType0, MappingCameraModel mappingCameraModel0) {
    }

    public static SingleSource lambda$AUAMTuj8QVFPYsRD1bU4iLgZq3w(StripPresenter stripPresenter0, Throwable throwable0) {
    }

    public static void lambda$AgvQl5LgpO5sFiA1kG0_BZvr8qI(StripPresenter stripPresenter0, StripMissionModel stripMissionModel0) {
    }

    public static SingleSource lambda$BEHR_cMFkFQdwwS6qaj8Foc7YqQ(StripPresenter stripPresenter0, Boolean boolean0) {
    }

    public static SingleSource lambda$BEPX9-B1pUchvypAhMVZod3-9bo(StripPresenter stripPresenter0, StripMissionModel stripMissionModel0) {
    }

    public static CompletableSource lambda$GCmtAUuYtEa_75hcGIL108dU9zc(StripPresenter stripPresenter0, Boolean boolean0) {
    }

    public static Boolean lambda$MWLn-pf_5gNMArY3Y_wKfAk5CNc(StripPresenter stripPresenter0) {
    }

    public static Boolean lambda$NTb86gi0CrBpwx-xet_MRrNBLHg(StripPresenter stripPresenter0) {
        return stripPresenter0.brC();
    }

    public static void lambda$O_jXHFaAfDRDtXprnrBgFtHk85s(StripPresenter stripPresenter0) {
    }

    public static SingleSource lambda$TeKLauDOj9CqmOtAANo-ctzA6DQ(StripPresenter stripPresenter0, Boolean boolean0) {
    }

    public static void lambda$TpCJ23ZzM9tco0cRwShExxF5-h4(StripPresenter stripPresenter0) {
    }

    public static List lambda$UYNcm-w-8rp0A-Y-GTndLUigskQ(List list0) {
    }

    public static void lambda$Ut_AvaM9t6lLTG3CnjSAp6bjPFQ(StripPresenter stripPresenter0) {
    }

    public static void lambda$UxKkxC9-JoOWrribB7qEK5rS6r0(StripPresenter stripPresenter0) {
    }

    public static SingleSource lambda$YcFvk63E10EgSt_ao5jZNDOhpsw(StripPresenter stripPresenter0, String s, List list0) {
    }

    public static void lambda$bRFqaR6Qmfn465kiedSOYljM2kg(StripPresenter stripPresenter0, String s, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$cqnXbMv4iY1brruGb_1HsXotpKY(StripPresenter stripPresenter0, String s, CompletableEmitter completableEmitter0) {
        stripPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, completableEmitter0);
    }

    public static void lambda$gXqr29Msd30bvulstmH7t2EUYdk(StripPresenter stripPresenter0) {
    }

    public static CompletableSource lambda$lynX1X-OK3f2vhg8SvKTJlHEzaM(StripPresenter stripPresenter0, Integer integer0) {
    }

    public static void lambda$nB_EYLl_h_HOL1dBaOxuD3JPefU(StripPresenter stripPresenter0, List list0) {
        stripPresenter0.au(list0);
    }

    public static void lambda$pLuqEltzww52lh5-AgP88JB44lE(StripPresenter stripPresenter0, StripMissionModel stripMissionModel0) {
    }

    public static CompletableSource lambda$pQWcHqcJSWD8LP4D1JHfwuMJuq8(StripPresenter stripPresenter0, Integer integer0) {
    }

    public static void lambda$qpkwG_EMa3piKOxUOZQO0AqPVyU(StripPresenter stripPresenter0, SingleEmitter singleEmitter0) {
    }

    public static CompletableSource lambda$rhsh4tKKJ1Aisjjk9Xam095p8I0(StripPresenter stripPresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    public static void lambda$s9QoHpKQYDrY7LgqQA3o-2TwsTU(StripPresenter stripPresenter0, Throwable throwable0) {
    }

    public static void lambda$vmfGaHLcpRguchlLCNqi8eyvzY8(StripPresenter stripPresenter0, List list0) {
    }

    public static SingleSource lambda$xHPOHUAE-PsNnVej5rjHTMpvdZQ(Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onClear() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onStripMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

