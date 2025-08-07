package com.dji.industry.pilot.missionflight.mapping;

import android.content.Intent;
import android.util.Log;
import androidx.lifecycle.LifecycleOwner;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.data.model.missionflight.MappingMissionModel;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.missionflight.common.MissionInternalException;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.common.operator.ExecutionProgress;
import com.dji.industry.pilot.missionflight.common.operator.MissionDownloadEvent;
import com.dji.industry.pilot.missionflight.common.operator.PilotMissionResumeType;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.missionflight.common.operator.UploadProgress;
import com.dji.industry.pilot.missionflight.mapping.checklist.ExecuteState;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListModel;
import com.dji.industry.pilot.missionflight.mapping.checklist.PrepareState;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingCameraType;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingParameter;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.industry.pilot.missionflight.mapping.util.MappingUtils;
import com.dji.industry.pilot.utils.MissionReportInnerUtil;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LocationCoordinate3D;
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
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

public class MappingPresenter implements KeyView, Presenter, MissionChangeObserver {
    private static final String TAG;
    private final CompositeDisposable cCd;
    private KeyPresenter drg;
    private MissionWorkMode dro;
    private DJIKey dzb;
    CameraInteractor dzs;
    MissionFlightInteractor eFM;
    private int euD;
    private final View fDc;
    private static final int fDe;
    private final List fDf;
    MappingSettingManager fDg;
    private MappingMissionOperator fDh;
    private MissionExecutionRecordModel fDi;
    private boolean fDj;
    private MissionType fDk;
    private MappingMissionModel fDl;
    private List fDm;
    private long fDn;
    private String fDo;
    private boolean fDp;
    private boolean fDq;
    private MappingProgressListener fDr;
    private Intent mIntent;

    static {
    }

    @Inject
    public MappingPresenter(View mappingContract$View0) {
        this.cCd = new CompositeDisposable();
        this.fDf = Arrays.asList(new String[]{"Phantom 4 Camera", "Phantom 4 Professional Camera", "Phantom 4 Advanced Camera", "Phantom 4 Pro V2.0 Camera", "Phantom 4 RTK Camera"});
        this.fDm = new ArrayList();
        this.fDo = "";
        this.fDr = new MappingProgressListener() {
            final MappingPresenter fDs;

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Ooooooooo(long v) {
                LogUtil.saveLog(MappingPresenter.TAG, "onReconnect, missionId:" + v);
                WaypointMissionState waypointMissionState0 = MappingPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDs).getCurrentState();
                MissionExecutionRecordModel missionExecutionRecordModel0 = PilotWaypointMissionOperator.getInstance().blc();
                int v1 = missionExecutionRecordModel0 == null ? 0 : missionExecutionRecordModel0.getCurrentIndex();
                if(waypointMissionState0 == WaypointMissionState.EXECUTING) {
                    MappingPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDs, MissionWorkMode.RUNNING);
                    int v2 = this.fDs.fDg.sM(v1);
                    this.fDs.fDc.sq(v2);
                    if(this.fDs.boG()) {
                        this.fDs.fDc.bnF();
                        return;
                    }
                }
                else if(waypointMissionState0 == WaypointMissionState.EXECUTION_PAUSED) {
                    MappingPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDs, MissionWorkMode.PAUSED);
                    int v3 = this.fDs.fDg.sM(v1);
                    this.fDs.fDc.sq(v3);
                    ExecuteState executeState0 = new ExecuteState();
                    executeState0.setState(2);
                    this.fDs.fDc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executeState0);
                    if(this.fDs.boG()) {
                        this.fDs.fDc.bnF();
                    }
                }
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Wwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent missionDownloadEvent0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator$MappingProgressListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress uploadProgress0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutionProgress executionProgress0) {
                LogUtil.d(MappingPresenter.TAG, "onExecutionUpdate: " + executionProgress0.getProgress());
                if(this.fDs.dro != MissionWorkMode.RUNNING && this.fDs.dro != MissionWorkMode.PAUSED) {
                    return;
                }
                if(MappingPresenter.Wwwwwwwwwwwwwwwwwwwwwww(this.fDs) != null && executionProgress0.bkx() >= 1) {
                    this.fDs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
                }
                ExecuteState executeState0 = new ExecuteState();
                executeState0.setState(1);
                executeState0.sv(executionProgress0.bkw());
                executeState0.su(executionProgress0.bkv());
                executeState0.sw(executionProgress0.bky());
                this.fDs.fDc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executeState0);
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress uploadProgress0) {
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
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void blF() {
            }

            private void boV() throws Exception {
                this.fDs.fDc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PrepareState(0));
            }

            private void boW() throws Exception {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator$MappingProgressListener
            public void boo() {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator$MappingProgressListener
            public void bop() {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void ix(boolean z) {
                LogUtil.saveLog("com.dji.industry.pilot.missionflight.mapping.MappingPresenter", "onExecutionFinish: canShowCtrlPanel " + MappingMissionOperator.getInstance().boi() + ", finished " + z);
                MappingPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDs, MissionWorkMode.PREVIEW);
                ExecuteState executeState0 = new ExecuteState();
                executeState0.setState(4);
                this.fDs.fDc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executeState0);
                this.fDs.fDc.sr(1500);
                this.fDs.fDc.bnG();
                boolean z1 = !z || (MappingMissionOperator.getInstance().boi());
                this.fDs.fDc.iQ(z1);
                MappingPresenter.Wwwwwwwwwwwwwwwwwwwww(this.fDs);
                MissionReportInnerUtil.Wwwwwwwwwwwwwwwwwww(this.fDs.fDg.bqi());
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator$MappingProgressListener
            public void jL(String s) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator$MappingProgressListener
            public void jM(String s) {
            }

            public static void lambda$Bwg351I_QD0-OsxNFTHkX15golI(com.dji.industry.pilot.missionflight.mapping.MappingPresenter.3 mappingPresenter$30) {
                mappingPresenter$30.boW();
            }

            public static void lambda$JLEVMD8804k3LZfxLFQwINwxsTs(com.dji.industry.pilot.missionflight.mapping.MappingPresenter.3 mappingPresenter$30) {
            }

            public static void lambda$R2VU6RaaChKSg2K7vAJ3mJC0amE(com.dji.industry.pilot.missionflight.mapping.MappingPresenter.3 mappingPresenter$30, Throwable throwable0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void onDisconnect() {
                LogUtil.saveLog(MappingPresenter.TAG, "onDisconnect,STATE_DISCONNECTED");
                MappingPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDs, MissionWorkMode.PREVIEW);
                ExecuteState executeState0 = new ExecuteState();
                executeState0.setState(6);
                this.fDs.fDc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executeState0);
                this.fDs.fDc.sr(1500);
                MappingPresenter.Wwwwwwwwwwwwwwwwwwwww(this.fDs);
                this.fDs.fDc.bnG();
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator$MappingProgressListener
            public void onExecutionStart() {
            }

            @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
            public void onUploadStart() {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.MappingMissionOperator$MappingProgressListener
            public void st(int v) {
            }
        };
        this.fDc = mappingContract$View0;
    }

    private SingleSource Illlllllllllllll(Long long0) throws Exception {
    }

    public void Illllllllllllllll(Long long0) {
    }

    private void Kkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
        String s = this.dzs.Wwwwwwwwwwwwwwwwwwwww(CameraIndex.CAMERA_1);
        if(!this.fDo.equals(s) && (this.fDf.contains(s))) {
            if(!this.fDg.jT(s)) {
                -..Lambda.MappingPresenter.ZWO4D9epkCFeOyCG2eJnPtIVEp0 -$$Lambda$MappingPresenter$ZWO4D9epkCFeOyCG2eJnPtIVEp00 = new -..Lambda.MappingPresenter.ZWO4D9epkCFeOyCG2eJnPtIVEp0(this, s, completableEmitter0);
                -..Lambda.MappingPresenter.eyRpip7nO60C-rCTg9UToHYiiOM -$$Lambda$MappingPresenter$eyRpip7nO60C-rCTg9UToHYiiOM0 = new -..Lambda.MappingPresenter.eyRpip7nO60C-rCTg9UToHYiiOM(this, s, completableEmitter0);
                this.fDc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$MappingPresenter$ZWO4D9epkCFeOyCG2eJnPtIVEp00, -$$Lambda$MappingPresenter$eyRpip7nO60C-rCTg9UToHYiiOM0);
                return;
            }
            completableEmitter0.onComplete();
            return;
        }
        completableEmitter0.onComplete();
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    private CompletableSource Ssssssss(Integer integer0) throws Exception {
        this.euD = (int)integer0;
        return Completable.ehq();
    }

    private CompletableSource Sssssssss(Integer integer0) throws Exception {
        this.euD = (int)integer0;
        return this.fDh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.boB());
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    public void W(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    static MissionExecutionRecordModel Wwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws Exception {
        MissionInfoModel missionInfoModel0 = mappingMissionModel0.aaz();
        if(missionInfoModel0 != null && missionInfoModel0.Ny() != null) {
            MissionExecutionRecordModel missionExecutionRecordModel0 = PilotWaypointMissionOperator.getInstance().blc();
            return !this.fDh.bkY() || missionExecutionRecordModel0 == null ? this.eFM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0.Ny().longValue(), missionInfoModel0.aaf()) : this.eFM.IIlllllllll(((long)missionExecutionRecordModel0.WO()));
        }
        return Single.an(MissionInternalException.NOT_FOUND_EXECUTION_RECORD);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    private WaypointException Wwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    private static MappingMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws Exception {
        return this.eFM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingMissionModel0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Single.Wwwwwwwwwwwwwwww(new -..Lambda.MappingPresenter.OUuVAMBSigmYyUj-LU0sgutJA5g(mappingMissionModel0)));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    static MappingMissionOperator Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
        return mappingPresenter0.fDh;
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) throws Exception {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, s), this.fDk);
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
        String s1 = s + 1;
        if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0)) {
            int v = 1;
            while(list0.contains(s1)) {
                ++v;
                s1 = s + v;
            }
        }
        return s1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    static MappingParameter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws Exception {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingPresenter.aF8I3B0EbWbwPmVupsshSGynFHs(this, mappingMissionModel0));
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

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    static MissionWorkMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletableEmitter completableEmitter0) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void void0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode missionWorkMode0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0, int v) {
        mappingPresenter0.euD = v;
        return v;
    }

    static MappingMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0, MappingMissionModel mappingMissionModel0) {
        mappingPresenter0.fDl = mappingMissionModel0;
        return mappingMissionModel0;
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0, MappingCameraModel mappingCameraModel0) throws Exception {
        return Single.fE(MappingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, missionType0, mappingCameraModel0));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingPresenter mappingPresenter0, MissionWorkMode missionWorkMode0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    public void X(List list0) {
    }

    private void Y(List list0) throws Exception {
    }

    private static List Z(List list0) throws Exception {
        for(int v = list0.size() - 1; v >= 0; --v) {
            MappingCameraModel mappingCameraModel0 = (MappingCameraModel)list0.get(v);
            if(MappingCameraType.find(mappingCameraModel0.getName()) != MappingCameraType.OTHER) {
                list0.remove(mappingCameraModel0);
            }
        }
        return list0;
    }

    private SingleSource Zzz(Throwable throwable0) throws Exception {
        this.dro = MissionWorkMode.EDIT;
        return this.boy();
    }

    private static SingleSource Zzzz(Throwable throwable0) throws Exception {
    }

    private void Zzzzz(Throwable throwable0) throws Exception {
    }

    private void aa(List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void ah(List list0) {
    }

    private void ajs() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkQ() {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MappingPresenter.j9o3kzCj6vu6xTb-lh4_HFvWctc(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDh.bkQ());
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

    private MappingParameter boB() {
    }

    private Completable boC() {
    }

    private MappingCheckListModel boD() {
    }

    public LocationCoordinate3D boE() {
    }

    private boolean boF() {
    }

    private boolean boG() {
    }

    private void boH() {
    }

    private void boI() {

        class com.dji.industry.pilot.missionflight.mapping.MappingPresenter.4 implements SingleObserver {
            final MappingPresenter fDs;

            com.dji.industry.pilot.missionflight.mapping.MappingPresenter.4() {
                MappingPresenter.this = mappingPresenter0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
                MappingPresenter.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionExecutionRecordModel0);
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

    public void boJ() {
    }

    private void boK() throws Exception {
    }

    private void boL() throws Exception {
    }

    private void boM() {
    }

    private void boN() throws Exception {
    }

    private void boO() throws Exception {
        PrepareState prepareState0 = new PrepareState(0);
        this.fDc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(prepareState0);
    }

    private void boP() throws Exception {
    }

    private Boolean boQ() throws Exception {
    }

    private void boR() throws Exception {
    }

    private void boS() throws Exception {
    }

    private void boT() throws Exception {
    }

    private Boolean boU() throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$Presenter
    public Completable boc() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$Presenter
    public Completable bod() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$Presenter
    public boolean boe() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$Presenter
    public Completable bof() {
    }

    private void bov() {
        Single.fE(Long.valueOf(this.fDn)).Kkkkkkkkk(new -..Lambda.MappingPresenter.87JQm2LGjmoF6aLgll0qd8Dkf8I(this)).Kkkkk(new -..Lambda.MappingPresenter.J57_xk7aimrzLHV4rVUAySEbqm8(this)).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwww(new -..Lambda.MappingPresenter.-GaoODpQl5Ppr7ykrdmYM_APNMQ(this)).Kkkkkkkkk(new -..Lambda.MappingPresenter.pgU0P0koanLmfcX4PKCCw3foRmU(this)).flatMapCompletable(new -..Lambda.MappingPresenter.DD1Z1WTsJBBX-fK8TwKSMl1BIhM(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableObserver() {
            final MappingPresenter fDs;

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
                LogUtil.saveLog("com.dji.industry.pilot.missionflight.mapping.MappingPresenter", "onError: " + Log.getStackTraceString(throwable0));
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                MappingPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDs).Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }
        });
    }

    private void bow() {

        class com.dji.industry.pilot.missionflight.mapping.MappingPresenter.2 implements SingleObserver {
            final MappingPresenter fDs;
            final MissionExecutionRecordModel fDt;

            com.dji.industry.pilot.missionflight.mapping.MappingPresenter.2(MappingPresenter mappingPresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) {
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

    private MissionWorkMode box() {
    }

    private Single boy() {
    }

    private Completable boz() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private SingleSource ca(Boolean boolean0) throws Exception {
        this.fDj = boolean0.booleanValue();
        if(boolean0.booleanValue()) {
            return Single.fE(Integer.valueOf(this.fDi.WP()));
        }
        return this.fDk == MissionType.Mapping2D ? Single.fE(Integer.valueOf(1)) : this.fDc.bnD();
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable ca(Object object0) {
    }

    private SingleSource cb(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable cb(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Void)object0));
    }

    private CompletableSource cc(Boolean boolean0) throws Exception {
    }

    private CompletableSource cd(Boolean boolean0) throws Exception {
    }

    private SingleSource ce(Boolean boolean0) throws Exception {
        return boolean0.booleanValue() ? this.fDc.bnH() : Single.fE(Boolean.valueOf(true));
    }

    public Single eA(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public WaypointMissionState getCurrentState() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.MappingContract$Presenter
    public Completable iU(boolean z) {
    }

    private WaypointException jN(String s) {
    }

    public static void lambda$-GaoODpQl5Ppr7ykrdmYM_APNMQ(MappingPresenter mappingPresenter0, MappingMissionModel mappingMissionModel0) {
    }

    public static CompletableSource lambda$-jnDAJ9pXOKsI0IFTRphcEloZAw(MappingPresenter mappingPresenter0, MappingMissionModel mappingMissionModel0) {
    }

    public static void lambda$1Wl-w4M-mFKET5488e_roiqx0uE(MappingPresenter mappingPresenter0) {
    }

    public static CompletableSource lambda$5xi9bI4PL007VaJW6WTIE_tRhxI(MappingPresenter mappingPresenter0, Integer integer0) {
    }

    public static CompletableSource lambda$61Pl-e0nkOwwSrbOXcKJZRdH7Bk(MappingPresenter mappingPresenter0, Boolean boolean0) {
    }

    public static void lambda$6utbzwIwMj6TfQXu1dzEhLX6Qc8(MappingPresenter mappingPresenter0) {
    }

    public static SingleSource lambda$87JQm2LGjmoF6aLgll0qd8Dkf8I(MappingPresenter mappingPresenter0, Long long0) {
    }

    public static SingleSource lambda$A7aiu6uqIe7RuoYdNH-lKQcF2z0(MappingMissionModel mappingMissionModel0) {
    }

    public static CompletableSource lambda$DD1Z1WTsJBBX-fK8TwKSMl1BIhM(MappingPresenter mappingPresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
        return mappingPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(missionExecutionRecordModel0);
    }

    public static void lambda$EMxN05paCjBPWD-kBM5BqxSyy-s(MappingPresenter mappingPresenter0, Throwable throwable0) {
        mappingPresenter0.Zzzzz(throwable0);
    }

    public static SingleSource lambda$J57_xk7aimrzLHV4rVUAySEbqm8(MappingPresenter mappingPresenter0, Throwable throwable0) {
    }

    public static MappingMissionModel lambda$OUuVAMBSigmYyUj-LU0sgutJA5g(MappingMissionModel mappingMissionModel0) {
    }

    public static SingleSource lambda$Qm6AqMZnAZuyUkoFdHD85DT3kS4(Throwable throwable0) {
    }

    public static SingleSource lambda$Y1GeTgF12v8c4GaWOYoLIf5itxI(String s, MissionType missionType0, MappingCameraModel mappingCameraModel0) {
        return MappingPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, missionType0, mappingCameraModel0);
    }

    public static SingleSource lambda$YmLpe35UQMYjpNwfZX_MrcgBsmY(MappingPresenter mappingPresenter0, Boolean boolean0) {
        return mappingPresenter0.ca(boolean0);
    }

    public static void lambda$Z0O125g4qmmiWdCMbKzSxcNKv_c(MappingPresenter mappingPresenter0) {
    }

    public static SingleSource lambda$_e7fq4gzkQTtfA6SotXu3tAmQiA(MappingPresenter mappingPresenter0, Boolean boolean0) {
    }

    public static void lambda$aF8I3B0EbWbwPmVupsshSGynFHs(MappingPresenter mappingPresenter0, MappingMissionModel mappingMissionModel0) {
    }

    public static Boolean lambda$cLwC5qA6493DpVngIpUFwCzxMbw(MappingPresenter mappingPresenter0) {
        return mappingPresenter0.boU();
    }

    public static void lambda$cjVLZ3KvMS5XZCK69jKVKJZJf-M(MappingPresenter mappingPresenter0) {
    }

    public static void lambda$dfQukU8FQXq02tCd_rgrg4Z55ts(MappingPresenter mappingPresenter0, CompletableEmitter completableEmitter0) {
    }

    public static CompletableSource lambda$eIoM3jXTk61-agOkO3Aco3X1P6c(MappingPresenter mappingPresenter0, Boolean boolean0) {
    }

    public static SingleSource lambda$ejS7Nrc7-FjOhmSGXzfwrwSyd1w(MappingPresenter mappingPresenter0, Boolean boolean0) {
    }

    public static SingleSource lambda$fxfDuG-kZ8QBnWBvITXErLNIB1c(MappingPresenter mappingPresenter0, MappingMissionModel mappingMissionModel0) {
    }

    public static void lambda$j9o3kzCj6vu6xTb-lh4_HFvWctc(MappingPresenter mappingPresenter0) {
        mappingPresenter0.boO();
    }

    public static List lambda$jqcEF-MDb_2NtEqgQYtPZLBJqO8(List list0) {
    }

    public static Boolean lambda$l8Wbc2IihtR9oXFWnmDPfK93sbY(MappingPresenter mappingPresenter0) {
    }

    public static void lambda$q2GH7dWkYRrSQTLOlQvOkzNW7Y8(MappingPresenter mappingPresenter0) {
    }

    public static void lambda$qoAqbqGRB57Xb9KxovlIOt8Fqm4(MappingPresenter mappingPresenter0) {
    }

    public static void lambda$r3nTRd7JH6gH5P67PmETRxF9J3c(MappingPresenter mappingPresenter0, List list0) {
    }

    public static CompletableSource lambda$rFBcNQgSF4aC_XH9E-7rdwwh_S4(MappingPresenter mappingPresenter0, Integer integer0) {
    }

    public static void lambda$s_diLwwHLcqRG155I8-C3InylJw(MappingPresenter mappingPresenter0) {
        mappingPresenter0.boS();
    }

    public static SingleSource lambda$u9-neBzhji5pJUtAFZh_V8nO4ro(MappingPresenter mappingPresenter0, String s, List list0) {
        return mappingPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, list0);
    }

    public static void lambda$vSeObVvE0_D11hI3eNzMBvyB3dY(MappingPresenter mappingPresenter0, List list0) {
    }

    public static void lambda$yFw0YHT7DErMx02IVt4o55uHrgo(MappingPresenter mappingPresenter0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onClear() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onMappingMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

