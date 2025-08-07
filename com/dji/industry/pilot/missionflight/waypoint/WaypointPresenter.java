package com.dji.industry.pilot.missionflight.waypoint;

import android.content.Intent;
import android.graphics.RectF;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.data.cache.converter.PreciseShotInfo;
import com.dji.industry.pilot.data.exception.ErrorCode.MissionV2Error;
import com.dji.industry.pilot.data.exception.ErrorCode.WaypointError;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.model.DroneCameraModel;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.WaylineModel;
import com.dji.industry.pilot.data.model.WaypointActionModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.data.repository.CameraDataRepository;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.common.RTKLocationSetting;
import com.dji.industry.pilot.missionflight.common.operator.ExecutionProgress;
import com.dji.industry.pilot.missionflight.common.operator.IWaypointMission;
import com.dji.industry.pilot.missionflight.common.operator.MissionDownloadEvent;
import com.dji.industry.pilot.missionflight.common.operator.MissionUploadParameter;
import com.dji.industry.pilot.missionflight.common.operator.PilotMissionResumeType;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.missionflight.common.operator.SimpleMissionMonitor;
import com.dji.industry.pilot.missionflight.common.operator.UploadProgress;
import com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener;
import com.dji.industry.pilot.missionflight.mapping.checklist.ExecuteState;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListModel;
import com.dji.industry.pilot.missionflight.mapping.checklist.PrepareState;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundStep;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseImageModel;
import com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMediaDownloader;
import com.dji.industry.pilot.missionflight.waypoint.setting.SettingUtils;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingCallback;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import com.dji.industry.pilot.missionflight.waypoint.utils.WaypointUtils;
import com.dji.industry.pilot.missionflight.waypoint.utils.WaypointV2Utils;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog.ItemModel;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCheckDialog.Model;
import com.dji.industry.pilot.utils.MissionReportInnerUtil;
import com.dji.industry.pilot.utils.MultiRcManager;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.MobileNetworkKey;
import dji.keysdk.callback.SetCallback;
import dji.sdk.mission.MissionControl.Listener;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.timeline.TimelineElement;
import dji.sdk.mission.timeline.TimelineEvent;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class WaypointPresenter implements KeyView, Presenter, WaypointSettingCallback {
    private static final String TAG;
    private CompositeDisposable cCd;
    FlightControllerRepository dGo;
    RemoteControllerInteractor drP;
    private KeyPresenter drg;
    private MissionWorkMode dro;
    private DJIKey dzb;
    CameraInteractor dzs;
    MissionFlightInteractor eFM;
    private PilotWaypointMissionOperator fCQ;
    WaypointSettingsManager fCn;
    private static final int fDe;
    private MissionExecutionRecordModel fDi;
    private boolean fDj;
    private final List fDm;
    private long fDn;
    private RTKLocationSetting fEt;
    private WaypointMissionModel fQJ;
    private boolean fQK;
    private boolean fQL;
    private boolean fQM;
    private boolean fQN;
    private SimpleMissionMonitor fQO;
    private boolean fQP;
    private WaypointMissionProgressListener fQQ;
    private boolean fQR;
    private Listener fQS;
    View fQr;
    private Handler mHandler;
    private Intent mIntent;

    static {
    }

    public WaypointPresenter(View waypointContract$View0) {
    }

    private void Ccccc(Throwable throwable0) throws Exception {
    }

    private void Cccccc(Throwable throwable0) throws Exception {
        View waypointContract$View0 = this.fQr;
        if(waypointContract$View0 != null) {
            waypointContract$View0.bsC();
        }
    }

    private void Ccccccc(Throwable throwable0) throws Exception {
    }

    private void Cccccccccc(Throwable throwable0) throws Exception {
    }

    private ObservableSource Illllllllllll(Long long0) throws Exception {
    }

    private SingleSource Illlllllllllllll(Long long0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Sssss(Integer integer0) throws Exception {
    }

    private int T(CameraIndex cameraIndex0) {
        CameraKey cameraKey0 = CameraKey.create("SDCardRemainingSpaceInMB", cameraIndex0.value());
        if(KeyManager.getInstance() != null) {
            Integer integer0 = (Integer)KeyManager.getInstance().getValue(cameraKey0);
            return integer0 == null ? 0 : ((int)integer0);
        }
        return 0;
    }

    private Completable U(CameraIndex cameraIndex0) {
    }

    private Completable V(CameraIndex cameraIndex0) {
        CameraType settingsDefinitions$CameraType0 = CameraDataRepository.Illlllllllllllll(cameraIndex0);
        return settingsDefinitions$CameraType0 == null || settingsDefinitions$CameraType0 == CameraType.OTHER ? Completable.ehq() : Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointPresenter.HdClAyebzCxNNsNYQUXEaiqX4Vc(this, settingsDefinitions$CameraType0, cameraIndex0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointPresenter.V5zQg1QrzJg9W-5-MvcJ5B12sTw(this));
    }

    private Single Wwwwwwwww(boolean z, boolean z1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    static MissionExecutionRecordModel Wwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    static MissionWorkMode Wwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) throws Exception {
        this.fCn.buq().aaA().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionFinishedAction0);
    }

    private static WaypointMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) throws Exception {
    }

    static PilotWaypointMissionOperator Wwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
        return waypointPresenter0.fDn;
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) throws Exception {
        return Single.fE(SettingUtils.kr(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, s)));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0) {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.2 implements SingleObserver {
            final WaypointPresenter fQT;
            final WaypointMissionState fQV;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.2(WaypointPresenter waypointPresenter0, WaypointMissionState waypointMissionState0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwww(((WaypointMissionModel)object0));
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
        return waypointPresenter0.fDj;
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) throws Exception {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0) throws Exception {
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

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
        return waypointPresenter0.boC();
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0) throws Exception {
        return this.fCQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iWaypointMission0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0) throws Exception {
        return this.fCQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iWaypointMission0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.8 implements SetCallback {
            final WaypointPresenter fQT;
            final CompletableEmitter fQU;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.8(CompletableEmitter completableEmitter0) {
                WaypointPresenter.this = waypointPresenter0;
                this.fQU = completableEmitter0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                LogUtil.saveLog(WaypointPresenter.access$100(), "start Point Record set stream source success");
                this.fQU.onComplete();
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoModel droneInfoModel0) {
        for(Object object0: droneInfoModel0.getCameras()) {
            DroneCameraModel droneCameraModel0 = (DroneCameraModel)object0;
            if(droneCameraModel0.getCameraIndex() == 0) {
                if(CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_1) == CameraType.find(droneCameraModel0.getCameraType())) {
                    continue;
                }
                return false;
            }
            switch(droneCameraModel0.getCameraIndex()) {
                case 1: {
                    goto label_9;
                }
                case 2: {
                    goto label_11;
                }
            }
            continue;
        label_9:
            if(CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_1) == CameraType.find(droneCameraModel0.getCameraType())) {
                continue;
            }
            return false;
        label_11:
            if(CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_1) == CameraType.find(droneCameraModel0.getCameraType())) {
                continue;
            }
            return false;
        }
        return true;
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void void0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private MissionUploadParameter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IWaypointMission iWaypointMission0) {
    }

    private Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoModel droneInfoModel0) {
        Model missionDroneCheckDialog$Model0 = new Model();
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_1));
        arrayList0.add(CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_2));
        arrayList0.add(CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_3));
        missionDroneCheckDialog$Model0.bi(arrayList0);
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: droneInfoModel0.getCameras()) {
            DroneCameraModel droneCameraModel0 = (DroneCameraModel)object0;
            if(droneCameraModel0.getCameraIndex() == 0) {
                CameraType settingsDefinitions$CameraType0 = CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_1);
                arrayList1.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType.find(droneCameraModel0.getCameraType()), settingsDefinitions$CameraType0, CameraIndex.CAMERA_1, 0));
            }
            if(droneCameraModel0.getCameraIndex() == 1) {
                CameraType settingsDefinitions$CameraType1 = CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_2);
                arrayList1.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType.find(droneCameraModel0.getCameraType()), settingsDefinitions$CameraType1, CameraIndex.CAMERA_2, 1));
            }
            if(droneCameraModel0.getCameraIndex() != 2) {
                continue;
            }
            CameraType settingsDefinitions$CameraType2 = CameraDataRepository.Illlllllllllllll(CameraIndex.CAMERA_3);
            arrayList1.add(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType.find(droneCameraModel0.getCameraType()), settingsDefinitions$CameraType2, CameraIndex.CAMERA_3, 2));
        }
        missionDroneCheckDialog$Model0.bj(arrayList1);
        return missionDroneCheckDialog$Model0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.7 implements SetCallback {
            final WaypointPresenter fQT;
            final CompletableEmitter fQU;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.7(WaypointPresenter waypointPresenter0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Void void0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) throws Exception {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
        waypointPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionExecutionRecordModel0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0, List list0) {
        if(this.fQr == null) {
            return;
        }
        if(list0.isEmpty()) {
            this.fQr.bsB();
        }
        else if(!this.fQL) {
            LogUtil.saveLog(WaypointPresenter.TAG, "show point list.");
            this.fCn.aS(list0);
            this.fQL = true;
            this.fQr.sq(0);
        }
        if(waypointMissionState0 == WaypointMissionState.EXECUTION_PAUSED) {
            ExecuteState executeState0 = new ExecuteState();
            executeState0.setState(2);
            this.fQr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(executeState0);
            return;
        }
        if(waypointMissionState0 == WaypointMissionState.DISCONNECTED || waypointMissionState0 == WaypointMissionState.UNKNOWN || waypointMissionState0 == WaypointMissionState.READY_TO_UPLOAD) {
            this.fQL = false;
            this.fCn.aS(new ArrayList());
        }
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode missionWorkMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.6 implements SetCallback {
            final WaypointPresenter fQT;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.6(WaypointPresenter waypointPresenter0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                LogUtil.saveLog(WaypointPresenter.access$100(), "create folder fail:" + dJIError0);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                LogUtil.saveLog("WaypointPresenter", "create folder success");
            }
        }

    }

    static MissionExecutionRecordModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
        waypointPresenter0.fDi = missionExecutionRecordModel0;
        return missionExecutionRecordModel0;
    }

    static WaypointMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, WaypointMissionModel waypointMissionModel0) {
    }

    private IWaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, WaypointMissionModel waypointMissionModel0) throws Exception {
    }

    private ItemModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, CameraType settingsDefinitions$CameraType1, CameraIndex cameraIndex0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0, CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) throws Exception {
        int v = 1;
        if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeGD610DualLight && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeGD610TripleLight) {
            CameraKey cameraKey0 = CameraKey.create("Mode", cameraIndex0.value());
            CameraMode settingsDefinitions$CameraMode0 = (CameraMode)KeyManager.getInstance().getValue(cameraKey0);
            if(settingsDefinitions$CameraMode0 != CameraMode.SHOOT_PHOTO) {
                v = 0;
            }
            LogUtil.saveLog(WaypointPresenter.TAG, "establishNormalCameraState camera mode " + settingsDefinitions$CameraMode0);
            if(v == 0) {
                KeyManager keyManager0 = KeyManager.getInstance();
                com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.10 waypointPresenter$100 = new SetCallback(completableEmitter0) {
                    final WaypointPresenter fQT;
                    final CompletableEmitter fQU;

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                    }
                };
                keyManager0.setValue(cameraKey0, CameraMode.SHOOT_PHOTO, waypointPresenter$100);
                return;
            }
            completableEmitter0.onComplete();
            return;
        }
        CameraKey cameraKey1 = CameraKey.create("FlatCameraMode", cameraIndex0.value());
        FlatCameraMode settingsDefinitions$FlatCameraMode0 = (FlatCameraMode)KeyManager.getInstance().getValue(cameraKey1);
        if(settingsDefinitions$FlatCameraMode0 != FlatCameraMode.PHOTO_SINGLE) {
            v = 0;
        }
        LogUtil.saveLog(WaypointPresenter.TAG, "establishNormalCameraState flat mode " + settingsDefinitions$FlatCameraMode0);
        if(v == 0) {
            KeyManager keyManager1 = KeyManager.getInstance();
            com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.9 waypointPresenter$90 = new SetCallback(completableEmitter0) {
                final WaypointPresenter fQT;
                final CompletableEmitter fQU;

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                    LogUtil.saveLog("WaypointPresenter", "establishNormalCameraState set flat mode success");
                    this.fQU.onComplete();
                }
            };
            keyManager1.setValue(cameraKey1, FlatCameraMode.PHOTO_SINGLE, waypointPresenter$90);
            return;
        }
        completableEmitter0.onComplete();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimelineElement timelineElement0, TimelineEvent timelineEvent0, DJIError dJIError0) {
        LogUtil.saveLog("WaypointPresenter", "Timeline event/error:" + timelineEvent0 + "/" + dJIError0);
        if(dJIError0 != null && dJIError0.getErrorCode() != 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(timelineEvent0, dJIError0);
            return;
        }
        if(dJIError0 == null && timelineEvent0 == TimelineEvent.PROGRESSED) {
            this.btj();
            return;
        }
        if(timelineEvent0 == TimelineEvent.FINISHED) {
            this.btk();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimelineEvent timelineEvent0, DJIError dJIError0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, boolean z) {
        waypointPresenter0.fQM = z;
        return z;
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) {
    }

    @Override  // androidx.lifecycle.DefaultLifecycleObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0) {
    }

    private SingleSource Zzz(Throwable throwable0) throws Exception {
        if(this.fQK) {
            this.dro = MissionWorkMode.EDIT_ON_FLY;
            return this.bti();
        }
        this.dro = MissionWorkMode.EDIT;
        return this.bti();
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public void aP(List list0) {
        HashMap hashMap0 = new HashMap(list0.size());
        for(Object object0: list0) {
            hashMap0.put(((PreciseImageModel)object0).getMediaFileName(), ((PreciseImageModel)object0));
        }
        List list1 = this.fCn.buq().Yg();
        Iterator iterator1 = list1.iterator();
    label_8:
        while(iterator1.hasNext()) {
            Object object1 = iterator1.next();
            List list2 = ((WaypointModel)object1).XP();
            if(list2 == null) {
                continue;
            }
            Iterator iterator2 = list2.iterator();
            while(true) {
            label_13:
                if(!iterator2.hasNext()) {
                    continue label_8;
                }
                Object object2 = iterator2.next();
                PreciseShotInfo preciseShotInfo0 = (PreciseShotInfo)object2;
                PreciseImageModel preciseImageModel0 = (PreciseImageModel)hashMap0.get(preciseShotInfo0.getMediaFileName());
                if(preciseImageModel0 == null) {
                    goto label_13;
                }
                RectF rectF0 = preciseImageModel0.getCropPosition();
                if(rectF0 != null) {
                    preciseShotInfo0.setCropWidth(rectF0.width());
                    preciseShotInfo0.setCropHeight(rectF0.height());
                    preciseShotInfo0.setCropPosX(rectF0.centerX());
                    preciseShotInfo0.setCropPosY(rectF0.centerY());
                }
                preciseShotInfo0.setCropAngle(preciseImageModel0.getRotateAngle());
                if(preciseShotInfo0.getCacheFilePath() != null || preciseImageModel0.getImageUrl() == null) {
                    goto label_13;
                }
                File file0 = new File(PreciseMediaDownloader.getInstance().kq(preciseShotInfo0.getMediaFileName()).getPreviewImageCachePath());
                preciseShotInfo0.setImageWidth(((int)preciseImageModel0.getBoundRect().width()));
                preciseShotInfo0.setImageHeight(((int)preciseImageModel0.getBoundRect().height()));
                preciseShotInfo0.setCacheFilePath(file0.getParent());
                preciseShotInfo0.setCacheFileName(file0.getName());
                preciseShotInfo0.setFileSize(file0.length());
            }
        }
        Iterator iterator3 = list1.iterator();
    label_34:
        while(iterator3.hasNext()) {
            Object object3 = iterator3.next();
            WaypointModel waypointModel0 = (WaypointModel)object3;
            List list3 = waypointModel0.XP();
            if(list3 == null) {
                continue;
            }
            List list4 = waypointModel0.getActions();
            Iterator iterator4 = list4.iterator();
            while(iterator4.hasNext()) {
                Object object4 = iterator4.next();
                if(((WaypointActionModel)object4).aau() == null) {
                    continue;
                }
                iterator4.remove();
            }
            Iterator iterator5 = list3.iterator();
            while(true) {
            label_47:
                if(!iterator5.hasNext()) {
                    continue label_34;
                }
                Object object5 = iterator5.next();
                PreciseShotInfo preciseShotInfo1 = (PreciseShotInfo)object5;
                if((preciseShotInfo1.getCropWidth() > 0.0f)) {
                    list4.add(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(preciseShotInfo1));
                    goto label_47;
                }
                list4.addAll(WaypointV2Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(preciseShotInfo1));
            }
        }
    }

    private void aQ(List list0) throws Exception {
    }

    // String Decryptor: 3 succeeded, 0 failed
    static String access$100() {
    }

    private void ahV() throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode.EDIT);
        this.fCn.Wwwwww(null);
    }

    private void asD() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkQ() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkR() {
        return this.fCQ.bkR();
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkS() {
        return this.fCQ.bkS().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointPresenter.lE32bZEAO7-H5YJ9sbWjA4wSIf8(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointPresenter.2jHZ85pZVN5vzL3-zQQ6AYuZiD4(this));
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

    private Completable boC() {
    }

    private MappingCheckListModel boD() {
    }

    private void boH() {
    }

    private void boI() {
        WaypointMissionModel waypointMissionModel0 = this.fQJ;
        if(waypointMissionModel0 == null) {
            return;
        }
        MissionInfoModel missionInfoModel0 = waypointMissionModel0.aaz();
        if(missionInfoModel0 != null && missionInfoModel0.Ny() != null) {
            LogUtil.saveLog("WaypointPresenter", "update break point");
            this.eFM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0.Ny().longValue(), missionInfoModel0.aaf()).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleObserver() {
                final WaypointPresenter fQT;

                {
                    WaypointPresenter.this = waypointPresenter0;
                    super();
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
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MissionExecutionRecordModel)object0));
                }
            });
        }
    }

    private void boN() throws Exception {
        this.mHandler.post(new -..Lambda.WaypointPresenter.hT1xbUsgGCwwWbqXSmKvaFHmk34(this));
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public Completable boc() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public Completable bod() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public boolean boe() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public Completable bof() {
    }

    private void bov() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.1 implements CompletableObserver {
            final WaypointPresenter fQT;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.1(WaypointPresenter waypointPresenter0) {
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

    private void bry() throws Exception {
        MissionReportInnerUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fCn.buq(), null);
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public List bsL() {
        List list0 = this.fCn.buq().Yg();
        List list1 = new ArrayList();
        Iterator iterator0 = list0.iterator();
    label_3:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            List list2 = ((WaypointModel)object0).XP();
            if(list2 == null) {
                continue;
            }
            Iterator iterator1 = list2.iterator();
            while(true) {
            label_8:
                if(!iterator1.hasNext()) {
                    continue label_3;
                }
                Object object1 = iterator1.next();
                PreciseShotInfo preciseShotInfo0 = (PreciseShotInfo)object1;
                PreciseImageModel preciseImageModel0 = new PreciseImageModel();
                list1.add(preciseImageModel0);
                preciseImageModel0.setCameraIndex(preciseShotInfo0.getCameraIndex());
                preciseImageModel0.setMediaFileName(preciseShotInfo0.getMediaFileName());
                if(preciseShotInfo0.getCacheFilePath() != null) {
                    preciseImageModel0.setImageUrl(new File(preciseShotInfo0.getCacheFilePath(), preciseShotInfo0.getCacheFileName()).getAbsolutePath());
                }
                preciseImageModel0.setBoundRect(new RectF(0.0f, 0.0f, ((float)preciseShotInfo0.getImageWidth()), ((float)preciseShotInfo0.getImageHeight())));
                preciseImageModel0.setRotateAngle(preciseShotInfo0.getCropAngle());
                if(!(preciseShotInfo0.getCropWidth() > 0.0f)) {
                    goto label_8;
                }
                float f = preciseShotInfo0.getCropWidth();
                float f1 = preciseShotInfo0.getCropHeight();
                RectF rectF0 = new RectF(0.0f, 0.0f, f, f1);
                rectF0.offset(preciseShotInfo0.getCropPosX() - f / 2.0f, preciseShotInfo0.getCropPosY() - f1 / 2.0f);
                preciseImageModel0.setCropPosition(rectF0);
            }
        }
        return list1;
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public void bsM() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public void bsN() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public void bsO() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public void bsP() {
        if(MissionControl.getInstance().isTimelineRunning()) {
            MissionControl.getInstance().stopTimeline();
        }
        this.setGoAroundStep(GoAroundStep.WORKING);
        AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.WaypointPresenter.he3WwuWevGIMbQTBc3LrX76pq4s(this));
        if(!this.fCQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQQ)) {
            this.fCQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fQQ);
            LogUtil.saveLog("WaypointPresenter", "stopGoAroundTakeOff , add WaypointMissionProgressListener to PilotWaypointMissionOperator");
        }
        this.fQR = false;
    }

    private void btb() {
    }

    private void btc() {
    }

    private CameraIndex btd() {
    }

    private CameraIndex bte() {
        WaypointActionModel waypointActionModel0;
        Iterator iterator0 = this.fQJ.Yg().iterator();
        int v = -1;
    label_2:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Iterator iterator1 = ((WaypointModel)object0).getActions().iterator();
            while(true) {
            label_5:
                if(!iterator1.hasNext()) {
                    continue label_2;
                }
                Object object1 = iterator1.next();
                waypointActionModel0 = (WaypointActionModel)object1;
                if(waypointActionModel0.XE() != PilotWaypointActionType.START_TAKE_PHOTO && waypointActionModel0.XE() != PilotWaypointActionType.START_TIME_INTERVAL_SHOT && waypointActionModel0.XE() != PilotWaypointActionType.START_DISTANCE_INTERVAL_SHOT) {
                    goto label_5;
                }
                break;
            }
            v = waypointActionModel0.getCameraIndex();
        }
        if(v == CameraIndex.CAMERA_1.gimbalIndex()) {
            return CameraIndex.CAMERA_1;
        }
        if(v == CameraIndex.CAMERA_2.gimbalIndex()) {
            return CameraIndex.CAMERA_2;
        }
        return v == CameraIndex.CAMERA_3.gimbalIndex() ? CameraIndex.CAMERA_3 : CameraIndex.UNKNOWN;
    }

    private Completable btf() {
        WaylineModel waylineModel0 = this.fQJ.aaA();
        if(waylineModel0.aam()) {
            if(!this.bth()) {
                return this.fQr.bsr();
            }
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waylineModel0.aan()) ? Completable.ehq() : this.fQr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waylineModel0.aan()));
        }
        return Completable.ehq();
    }

    private Completable btg() {
        if(this.btd() != CameraIndex.UNKNOWN) {
            MobileNetworkKey mobileNetworkKey0 = MobileNetworkKey.createLinkKey("IsMobileNetworkUsing");
            Boolean boolean0 = (Boolean)KeyManager.getInstance().getValue(mobileNetworkKey0);
            if(MultiRcManager.getInstance().bOv()) {
                return Completable.aj(new Throwable(AndUtil.iY(0x7F111379)));  // string:mission_upload_fail_sdr_prevent_controller_dual "当前控为B控，不可上传精准拍照航线任务。建议切换为A控重试。"
            }
            return boolean0 == null || !boolean0.booleanValue() ? Completable.ehq() : Completable.aj(new Throwable(AndUtil.iY(0x7F11137A)));  // string:mission_upload_fail_sdr_prevent_lte "Current image transmission mode is LTE 
                                                                                                                                              // transmission backup. Unable to upload AI Spot-Check mission"
        }
        return Completable.ehq();
    }

    private boolean bth() {
        return MissionControl.getInstance().getWaypointMissionV2Operator() != null;
    }

    private SingleSource bti() {
    }

    private void btj() {
    }

    private void btk() {
    }

    private void btl() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingCallback
    public void btm() {
    }

    private void btn() throws Exception {
    }

    private void bto() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode.PREVIEW);
        ToastBox.iT(0x7F110507);  // string:error_bind_fail "Operate fail"
    }

    private void btp() {
    }

    private void btq() {
    }

    private void btr() {
    }

    private WaypointMissionModel bts() throws Exception {
    }

    private void btt() {
        this.fQr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PrepareState(0));
    }

    private void btu() throws Exception {
        this.fQr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PrepareState(0));
    }

    private void btv() throws Exception {
    }

    private Boolean btw() throws Exception {
        return Boolean.valueOf(WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fDi, this.fQJ.Yg().size()));
    }

    private void btx() throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode.PREVIEW);
    }

    private void bty() throws Exception {
    }

    private Boolean btz() throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable ca(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Void)object0));
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable cb(Object object0) {
    }

    private CompletableSource ci(Boolean boolean0) throws Exception {
    }

    private SingleSource cj(Boolean boolean0) throws Exception {
    }

    private CompletableSource ck(Boolean boolean0) throws Exception {
        LogUtil.d(WaypointPresenter.TAG, "saveMission: need = " + boolean0);
        return boolean0.booleanValue() ? Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointPresenter.osF4EQFjro_CK3K7iPTAUwtDzM8(this)).Kkkkkkkkk(new -..Lambda.WaypointPresenter.7L1tnCW_ETI6Qm2kglcYII1Eolg(this)).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).flatMapCompletable(new -..Lambda.WaypointPresenter.TZNqq87PCZXH_j9nGOTUGckIorc(this)) : Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointPresenter.WDvu4qT8tjOrXQ1bt9rghhqCzPc(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu());
    }

    private CompletableSource cl(Boolean boolean0) throws Exception {
    }

    private SingleSource cm(Boolean boolean0) throws Exception {
    }

    private static void cn(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public WaypointMissionState getCurrentState() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public Completable iU(boolean z) {
    }

    private WaypointException jN(String s) {
    }

    private void jv(boolean z) {
    }

    public static void lambda$1WiAsAMTASwnu1tIlhl-WQ1l0js(WaypointPresenter waypointPresenter0, Integer integer0) {
    }

    public static CompletableSource lambda$1XlpjtornnJqd2DmxIkf31raVjk(WaypointPresenter waypointPresenter0, Boolean boolean0) {
    }

    public static IWaypointMission lambda$1duVKMQCiCwIg0qDHiJEx1Qf9sk(WaypointPresenter waypointPresenter0, boolean z, boolean z1, WaypointMissionModel waypointMissionModel0) {
    }

    public static void lambda$1xRbfHzgYX1y801EpKyXniNQvgc(Boolean boolean0) {
        WaypointPresenter.cn(boolean0);
    }

    public static void lambda$2jHZ85pZVN5vzL3-zQQ6AYuZiD4(WaypointPresenter waypointPresenter0) {
    }

    public static CompletableSource lambda$2nHipfOj0bqJxp1dS7Sh5hCsO7Y(WaypointPresenter waypointPresenter0, Boolean boolean0) {
    }

    public static void lambda$3yOEcu0M5U_ro-rMNef0NuO3_qc(WaypointPresenter waypointPresenter0, WaypointMissionModel waypointMissionModel0) {
    }

    public static void lambda$4v0gKIIVTK5W2gA15iBw4O7FS7w(WaypointPresenter waypointPresenter0) {
    }

    public static SingleSource lambda$7L1tnCW_ETI6Qm2kglcYII1Eolg(WaypointPresenter waypointPresenter0, WaypointMissionModel waypointMissionModel0) {
    }

    public static void lambda$7SmP46w4YOikNoeTKJv1CT9E3Xs(WaypointPresenter waypointPresenter0) {
    }

    public static CompletableSource lambda$8x0syDj_YQdbdgic68VnOQamzNg(WaypointPresenter waypointPresenter0, IWaypointMission iWaypointMission0) {
    }

    public static CompletableSource lambda$9HWI1XDLcLAeED4Rdtfq0pjHbiE(WaypointPresenter waypointPresenter0, IWaypointMission iWaypointMission0) {
        return waypointPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(iWaypointMission0);
    }

    public static void lambda$9IhNj0Q44SBvN9zyQHgmtNhN3_g(WaypointPresenter waypointPresenter0, WaypointMissionState waypointMissionState0, List list0) {
    }

    public static void lambda$B1LnQM02VaZSqqgc2OWcQcz469U(WaypointPresenter waypointPresenter0, Throwable throwable0) {
    }

    public static SingleSource lambda$C9_A4zX6WnHi9UrkRIRXn0zutLc(WaypointPresenter waypointPresenter0, WaypointMissionModel waypointMissionModel0) {
    }

    public static CompletableSource lambda$E1KV_wn7jsYiAJyVLeTw-utJRYQ(WaypointPresenter waypointPresenter0, Boolean boolean0) {
        return waypointPresenter0.ck(boolean0);
    }

    public static WaypointMissionModel lambda$E7R6Tx-c4oCmsAjxl71VIYoUiD4(WaypointMissionModel waypointMissionModel0) {
        return WaypointPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel0);
    }

    public static void lambda$EHcipiuaw-TT_3RG0YZJa-WhXqs(WaypointPresenter waypointPresenter0, float f) {
    }

    public static void lambda$HdClAyebzCxNNsNYQUXEaiqX4Vc(WaypointPresenter waypointPresenter0, CameraType settingsDefinitions$CameraType0, CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$IrMNsnTisbh4wDhgrnyPcDvkFMw(WaypointPresenter waypointPresenter0) {
    }

    public static Boolean lambda$MMx9aC18hay23A-g4SX3Lqi6kwE(WaypointPresenter waypointPresenter0) {
        return waypointPresenter0.btz();
    }

    public static ObservableSource lambda$M_-x7GcqDMq8xPkCYTCtRB5uGLQ(WaypointPresenter waypointPresenter0, Long long0) {
        return waypointPresenter0.Illllllllllll(long0);
    }

    public static void lambda$NFZa2MQo84_FiPjTTh0XPJmLdWw(WaypointPresenter waypointPresenter0, CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) {
    }

    public static SingleSource lambda$P0dT8PtFnQnTnPWyxuNmoI5Xvjs(WaypointPresenter waypointPresenter0, Long long0) {
    }

    public static void lambda$PT4Uc-Il1VdvFrvGI3gHC35X_6s(WaypointPresenter waypointPresenter0, WaypointMissionModel waypointMissionModel0) {
        waypointPresenter0.Wwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel0);
    }

    public static void lambda$RFFq-ijib43wwcYmic-TQX3WcGw(WaypointPresenter waypointPresenter0, WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public static void lambda$Stm9nrAzjf4v5g1LYVNq_Ouvbx8(WaypointPresenter waypointPresenter0) {
    }

    public static CompletableSource lambda$TZNqq87PCZXH_j9nGOTUGckIorc(WaypointPresenter waypointPresenter0, WaypointMissionModel waypointMissionModel0) {
    }

    public static SingleSource lambda$Uuw6JyZWEEkAasGJF5jkzYknonE(WaypointPresenter waypointPresenter0, Boolean boolean0) {
    }

    public static void lambda$V5zQg1QrzJg9W-5-MvcJ5B12sTw(WaypointPresenter waypointPresenter0, Throwable throwable0) {
    }

    public static void lambda$WDvu4qT8tjOrXQ1bt9rghhqCzPc(WaypointPresenter waypointPresenter0) {
    }

    public static void lambda$XhnA9Y3RfPcI5U8ZP4JPinzIIyI(WaypointPresenter waypointPresenter0, TimelineElement timelineElement0, TimelineEvent timelineEvent0, DJIError dJIError0) {
    }

    public static CompletableSource lambda$_4NuCbUvLrzpfWGTiMBBYToNCA8(WaypointPresenter waypointPresenter0, PilotMissionResumeType pilotMissionResumeType0) {
    }

    public static void lambda$aBYgSTNl7gT2h7WIxBudzuzyNDc(WaypointPresenter waypointPresenter0, Throwable throwable0) {
    }

    public static WaypointMissionModel lambda$boyhU0U2-F-m-FcxaKr0tYNd6pE(WaypointPresenter waypointPresenter0) {
    }

    public static void lambda$cbqYbNHU7sVPEHd_w9lBWB06sCQ(WaypointPresenter waypointPresenter0) {
    }

    public static SingleSource lambda$e5GYvoEiCwf8OCVt5CSilrHhH8M(WaypointPresenter waypointPresenter0, Throwable throwable0) {
    }

    public static void lambda$g9RJIhyCSAJYiptveZUMLlkjyOw(WaypointPresenter waypointPresenter0) {
    }

    public static void lambda$hT1xbUsgGCwwWbqXSmKvaFHmk34(WaypointPresenter waypointPresenter0) {
    }

    public static void lambda$hYEl8m01ZWd9vQxaK-3Oqpx_Y7g(WaypointPresenter waypointPresenter0) {
    }

    public static void lambda$he3WwuWevGIMbQTBc3LrX76pq4s(WaypointPresenter waypointPresenter0) {
    }

    public static CompletableSource lambda$hiP1YLnN3xvWdTuYSrCNRRSzohk(WaypointPresenter waypointPresenter0, MissionExecutionRecordModel missionExecutionRecordModel0) {
        return waypointPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(missionExecutionRecordModel0);
    }

    public static CompletableSource lambda$kxm84sWXd245GAByPutilbydJTI(WaypointPresenter waypointPresenter0, IWaypointMission iWaypointMission0) {
    }

    public static void lambda$lE32bZEAO7-H5YJ9sbWjA4wSIf8(WaypointPresenter waypointPresenter0, Throwable throwable0) {
    }

    public static void lambda$lix3rV1TmJfoV1gKPKPYLMhsqsw(WaypointPresenter waypointPresenter0) {
    }

    public static void lambda$mnY7T73i1zHXYTNH7lzBN4JLYV8(WaypointPresenter waypointPresenter0, CameraIndex cameraIndex0, CompletableEmitter completableEmitter0) {
        waypointPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, completableEmitter0);
    }

    public static Boolean lambda$n4aa9yirOGIpivXWK2CKnqAhftE(WaypointPresenter waypointPresenter0) {
    }

    public static void lambda$ojcymDK2QqfUH2D4akRBjYVLhYU(WaypointPresenter waypointPresenter0) {
        waypointPresenter0.btn();
    }

    public static void lambda$osF4EQFjro_CK3K7iPTAUwtDzM8(WaypointPresenter waypointPresenter0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$pZLyv8lUpIp3DBSxMFsBnzy-QJA(WaypointPresenter waypointPresenter0, List list0) {
    }

    public static SingleSource lambda$xRDorvlRqGypGq71wP-DqiAtqCM(WaypointPresenter waypointPresenter0, String s, List list0) {
    }

    private void setCameraMode() {

        class com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.4 implements SetCallback {
            final WaypointPresenter fQT;

            com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.4() {
                WaypointPresenter.this = waypointPresenter0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                LogUtil.saveLog(WaypointPresenter.access$100(), "setCameraMode success");
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingCallback
    public void setGoAroundStep(GoAroundStep goAroundStep0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingCallback
    public void tB(int v) {
        View waypointContract$View0 = this.fQr;
        if(waypointContract$View0 != null) {
            waypointContract$View0.tB(v);
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingCallback
    public void tC(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingCallback
    public void tF(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.WaypointContract$Presenter
    public Completable x(float f) {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointPresenter.EHcipiuaw-TT_3RG0YZJa-WhXqs(this, f)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.boC());
    }

    private void y(float f) throws Exception {
        this.fCn.buq().aaA().Sss(f);
        this.fCn.B(f);
        this.fCn.jy(true);
    }

    class com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.11 {
        static final int[] drs;

        static {
            com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.11.drs = new int[MissionWorkMode.values().length];
            try {
                com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.11.drs[MissionWorkMode.EDIT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.11.drs[MissionWorkMode.EDIT_GO_AROUND.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.11.drs[MissionWorkMode.EDIT_ON_FLY.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.11.drs[MissionWorkMode.RUNNING.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }


    class com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.3 implements WaypointMissionProgressListener {
        final WaypointPresenter fQT;

        com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.3(WaypointPresenter waypointPresenter0) {
        }

        private void Cccc(Throwable throwable0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void Ooooooooo(long v) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void Wwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            LogUtil.saveLog("WaypointPresenter", "onUploadFailure: " + dJIError0);
            if(dJIError0 != DJIMissionError.USER_CANCEL_UPLOADING_MISSION) {
                PrepareState prepareState0 = new PrepareState(3);
                if(dJIError0 != null) {
                    MissionV2Error errorCode$MissionV2Error0 = MissionV2Error.find(dJIError0.getErrorCode());
                    if(errorCode$MissionV2Error0 == MissionV2Error.UNKNOWN) {
                        prepareState0.jR(WaypointError.getErrorDesc(dJIError0));
                    }
                    else {
                        prepareState0.jR(errorCode$MissionV2Error0.getMessage());
                    }
                }
                this.fQT.fQr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(prepareState0);
            }
            MissionReportInnerUtil.Wwwwwwwwwwwwwwwwwwwwww(false, (dJIError0 == null ? 0xFFFF : dJIError0.getErrorCode()));
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionDownloadEvent missionDownloadEvent0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExecutionProgress executionProgress0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgress uploadProgress0) {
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

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void ix(boolean z) {
        }

        public static void lambda$H1viPi_AVVkyPufOjcikBZ7gjaM(com.dji.industry.pilot.missionflight.waypoint.WaypointPresenter.3 waypointPresenter$30, Throwable throwable0) {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void onDisconnect() {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void onExecutionStart() {
        }

        @Override  // com.dji.industry.pilot.missionflight.common.operator.WaypointMissionProgressListener
        public void onUploadStart() {
        }
    }

}

