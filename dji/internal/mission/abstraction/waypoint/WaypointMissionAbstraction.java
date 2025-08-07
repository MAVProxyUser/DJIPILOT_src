package dji.internal.mission.abstraction.waypoint;

import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.mission.MissionUtils;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointEvent;
import dji.common.mission.waypoint.WaypointExecutionProgress;
import dji.common.mission.waypoint.WaypointMission.Builder;
import dji.common.mission.waypoint.WaypointMissionExecuteState;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.common.mission.waypoint.WaypointUploadProgress;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.BaseMissionAbstraction;
import dji.internal.mission.fsm.FSMTempStateTimer;
import dji.internal.mission.fsm.FiniteStateMachine;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycDownloadWayPointMissionMsg;
import dji.midware.data.model.P3.DataFlycDownloadWayPointMsgByIndex;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionCurrentEvent;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;
import dji.midware.data.model.P3.DataFlycUploadWayPointMsgByIndex;
import dji.midware.data.model.P3.DataFlycWayPointMissionPauseOrResume.CMD;
import dji.midware.data.model.P3.DataFlycWayPointMissionPauseOrResume;
import dji.midware.data.model.P3.DataFlycWayPointMissionSwitch;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class WaypointMissionAbstraction extends BaseMissionAbstraction {
    private static final boolean DEBUG;
    private static final String TAG;
    private DJIParamAccessListener connectionListener;
    private MissionState jDg;
    private static final int jEm;
    private static final int jEn;
    private static final int jEo;
    private static final int jEp;
    private static final int jEq;
    private static final String jEr;
    private static final String jEs;
    private boolean jEt;
    private AtomicBoolean jEu;
    private AtomicBoolean jEv;
    private boolean jEw;
    private int jEx;
    private WaypointAbstractionCacheData jEy;
    private int retryTimes;

    public void Wwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    public DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0) {
        if(!missionState0.equals(MissionState.EXECUTING) && !missionState0.equals(MissionState.EXECUTION_PAUSED) && !missionState0.equals(MissionState.EXECUTION_PAUSING) && !missionState0.equals(MissionState.EXECUTION_RESUMING) && !missionState0.equals(MissionState.EXECUTION_STARTING) && !missionState0.equals(MissionState.READY_TO_EXECUTE)) {
            if(missionState0.equals(MissionState.DISCONNECTED)) {
                return DJIError.COMMON_DISCONNECTED;
            }
            return missionState0.equals(MissionState.NOT_SUPPORTED) ? DJIError.COMMON_UNSUPPORTED : DJIError.COMMON_EXECUTION_FAILED;
        }
        return null;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    private WaypointExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    static FSMTempStateTimer Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(waypointMission$Builder0 != null) {
            int v = waypointMission$Builder0.getWaypointList() == null || waypointMission$Builder0.getWaypointList().size() == 0 ? 0 : waypointMission$Builder0.getWaypointList().size();
            DataFlycDownloadWayPointMsgByIndex dataFlycDownloadWayPointMsgByIndex0 = DataFlycDownloadWayPointMsgByIndex.getInstance();
            dataFlycDownloadWayPointMsgByIndex0.Ms(v).start(new DJIDataCallBack(v, dataFlycDownloadWayPointMsgByIndex0, waypointMission$Builder0, commonCallbacks$CompletionCallback0) {
                final Builder jEC;
                final DataFlycDownloadWayPointMsgByIndex jEG;
                final WaypointMissionAbstraction jEz;
                final CompletionCallback val$callback;
                final int val$index;

                {
                    WaypointMissionAbstraction.this = waypointMissionAbstraction0;
                    this.val$index = v;
                    this.jEG = dataFlycDownloadWayPointMsgByIndex0;
                    this.jEC = waypointMission$Builder0;
                    this.val$callback = commonCallbacks$CompletionCallback0;
                    super();
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    private MissionEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.8 implements DJIDataCallBack {
            final Builder jEB;
            final DataFlycDownloadWayPointMissionMsg jEF;
            final WaypointMissionAbstraction jEz;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.8(DataFlycDownloadWayPointMissionMsg dataFlycDownloadWayPointMissionMsg0, Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
                WaypointMissionAbstraction.this = waypointMissionAbstraction0;
                this.jEF = dataFlycDownloadWayPointMissionMsg0;
                this.jEB = waypointMission$Builder0;
                this.val$callback = commonCallbacks$CompletionCallback0;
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

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    static WaypointAbstractionCacheData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
    }

    private MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.6 implements CompletionCallback {
            final Builder jEC;
            final WaypointMissionAbstraction jEz;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.6(WaypointMissionAbstraction waypointMissionAbstraction0, Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0, int v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycWayPointMissionPauseOrResume dataFlycWayPointMissionPauseOrResume0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycWayPointMissionSwitch dataFlycWayPointMissionSwitch0) {
    }

    static MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(waypointMission$Builder0 != null && waypointMission$Builder0.getWaypointList() != null && waypointMission$Builder0.getWaypointList().size() != 0) {
            DataFlycUploadWayPointMsgByIndex dataFlycUploadWayPointMsgByIndex0 = MissionUtils.getWayPointMsgByIndex(((Waypoint)waypointMission$Builder0.getWaypointList().get(v)), v);
            dataFlycUploadWayPointMsgByIndex0.start(new DJIDataCallBack(dataFlycUploadWayPointMsgByIndex0, commonCallbacks$CompletionCallback0) {
                final DataFlycUploadWayPointMsgByIndex jEE;
                final WaypointMissionAbstraction jEz;
                final CompletionCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionCurrentEvent dataFlycGetPushWayPointMissionCurrentEvent0) {
    }

    public DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJIError dJIError0 = this.ddz();
        if(dJIError0 == null && !this.jEv.get()) {
            if(waypointMission$Builder0.isMissionComplete()) {
                this.jEv.set(false);
                CallbackUtils.onSuccess(commonCallbacks$CompletionCallback0);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMission$Builder0);
                return;
            }
            this.jEv.set(true);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMission$Builder0, new CompletionCallback(waypointMission$Builder0, commonCallbacks$CompletionCallback0) {
                final Builder jEB;
                final WaypointMissionAbstraction jEz;
                final CompletionCallback val$callback;

                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            });
            return;
        }
        this.jEv.set(false);
        CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, dJIError0);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0, int v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycWayPointMissionSwitch dataFlycWayPointMissionSwitch0) {
    }

    private WaypointExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionCurrentEvent dataFlycGetPushWayPointMissionCurrentEvent0) {
        int v = 0;
        if(dataFlycGetPushWayPointMissionCurrentEvent0.getEventType() == 2) {
            int v1 = dataFlycGetPushWayPointMissionCurrentEvent0.getReachIncidentWayPointIndex();
            WaypointExecutionProgress waypointExecutionProgress0 = new WaypointExecutionProgress();
            waypointExecutionProgress0.targetWaypointIndex = dataFlycGetPushWayPointMissionCurrentEvent0.getReachIncidentWayPointIndex();
            waypointExecutionProgress0.isWaypointReached = true;
            waypointExecutionProgress0.executeState = WaypointMissionExecuteState.find(dataFlycGetPushWayPointMissionCurrentEvent0.getReachIncidentCurrentStatus());
            if(this.jEy != null && this.jEy.jEi != null) {
                v = this.jEy.jEi.getWaypointCount();
                if(this.jEy.jEi.getFlightPathMode() == WaypointMissionFlightPathMode.CURVED && v1 == v - 2 && this.jEy.jEl != null && v1 < ((int)this.jEy.jEl)) {
                    v1 = v - 1;
                }
            }
            waypointExecutionProgress0.totalWaypointCount = v;
            waypointExecutionProgress0.targetWaypointIndex = v1;
            this.jEy.jEk = v1;
            return waypointExecutionProgress0;
        }
        if(dataFlycGetPushWayPointMissionCurrentEvent0.getEventType() == 1 && (this.jEy != null && this.jEy.jEi != null)) {
            int v2 = this.jEy.jEi.getWaypointCount();
            if(this.jEy.jEi.getFinishedAction() == WaypointMissionFinishedAction.GO_FIRST_WAYPOINT) {
                WaypointExecutionProgress waypointExecutionProgress1 = new WaypointExecutionProgress();
                waypointExecutionProgress1.isWaypointReached = true;
                waypointExecutionProgress1.targetWaypointIndex = 0;
                waypointExecutionProgress1.executeState = WaypointMissionExecuteState.RETURN_TO_FIRST_WAYPOINT;
                waypointExecutionProgress1.totalWaypointCount = v2;
                return waypointExecutionProgress1;
            }
            if(this.jEy.jEi.getFlightPathMode() == WaypointMissionFlightPathMode.CURVED) {
                WaypointExecutionProgress waypointExecutionProgress2 = new WaypointExecutionProgress();
                if(((int)this.jEy.jEk) != v2 - 1) {
                    waypointExecutionProgress2.isWaypointReached = true;
                    waypointExecutionProgress2.targetWaypointIndex = v2 - 1;
                    this.jEy.jEk = (int)(v2 - 1);
                    waypointExecutionProgress2.executeState = WaypointMissionExecuteState.CURVE_MODE_MOVING;
                    waypointExecutionProgress2.totalWaypointCount = v2;
                    return waypointExecutionProgress2;
                }
            }
        }
        return null;
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Builder waypointMission$Builder0) {
        WaypointUploadProgress waypointUploadProgress0 = new WaypointUploadProgress();
        waypointUploadProgress0.isSummaryUploaded = true;
        waypointUploadProgress0.uploadedWaypointIndex = v;
        if(waypointMission$Builder0 != null) {
            waypointUploadProgress0.totalWaypointCount = waypointMission$Builder0.getWaypointCount();
        }
        WaypointBuilder waypointAbstractionDataHolder$WaypointBuilder0 = new WaypointBuilder(WaypointEvent.UPLOAD_DONE);
        waypointAbstractionDataHolder$WaypointBuilder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dbO());
        waypointAbstractionDataHolder$WaypointBuilder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEvent.UPLOAD_DONE);
        waypointAbstractionDataHolder$WaypointBuilder0.eV(waypointUploadProgress0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointAbstractionDataHolder$WaypointBuilder0.ddt());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, DJIError dJIError0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0, int v, Builder waypointMission$Builder0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0, Builder waypointMission$Builder0, DJIError dJIError0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0, Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
        waypointMissionAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMission$Builder0, commonCallbacks$CompletionCallback0);
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIError dJIError0, Builder waypointMission$Builder0, boolean z) {
        MissionState missionState0 = MissionState.UPLOADING;
        WaypointUploadProgress waypointUploadProgress0 = new WaypointUploadProgress();
        waypointUploadProgress0.isSummaryUploaded = z;
        waypointUploadProgress0.uploadedWaypointIndex = v;
        if(waypointMission$Builder0 != null) {
            waypointUploadProgress0.totalWaypointCount = waypointMission$Builder0.getWaypointCount();
        }
        WaypointBuilder waypointAbstractionDataHolder$WaypointBuilder0 = new WaypointBuilder(WaypointEvent.UPLOAD_PROGRESS_UPDATE);
        waypointAbstractionDataHolder$WaypointBuilder0.Kkkkkkkkkkkkk(dJIError0);
        waypointAbstractionDataHolder$WaypointBuilder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dbO());
        waypointAbstractionDataHolder$WaypointBuilder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEvent.UPLOAD_PROGRESS_UPDATE);
        waypointAbstractionDataHolder$WaypointBuilder0.eV(waypointUploadProgress0);
        if(dJIError0 != null) {
            MissionState missionState1 = v == -1 || !dJIError0.equals(DJIError.COMMON_TIMEOUT) ? MissionState.READY_TO_RETRY_UPLOAD : MissionState.READY_TO_RETRY_UPLOAD;
            waypointAbstractionDataHolder$WaypointBuilder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEvent.UPLOAD_FAILED);
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState1, waypointAbstractionDataHolder$WaypointBuilder0);
        }
        this.jEy.jEf = waypointUploadProgress0;
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionState0, waypointAbstractionDataHolder$WaypointBuilder0)) {
            return true;
        }
        waypointAbstractionDataHolder$WaypointBuilder0.Kkkkkkkkkkkkk(this.ddw());
        waypointAbstractionDataHolder$WaypointBuilder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dbO());
        waypointAbstractionDataHolder$WaypointBuilder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEvent.UPLOAD_FAILED);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointAbstractionDataHolder$WaypointBuilder0.ddt());
        return false;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0, int v, DJIError dJIError0, Builder waypointMission$Builder0, boolean z) {
        return waypointMissionAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dJIError0, waypointMission$Builder0, z);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction waypointMissionAbstraction0, MissionState missionState0, dji.internal.mission.abstraction.AbstractionDataHolder.Builder abstractionDataHolder$Builder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMission$Builder0, v, new CompletionCallback(v, waypointMission$Builder0, commonCallbacks$CompletionCallback0) {
            final Builder jEC;
            final WaypointMissionAbstraction jEz;
            final CompletionCallback val$callback;
            final int val$index;

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {

                class dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.4.1 implements Runnable {
                    final dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.4 jED;

                    dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.4.1() {
                        dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.4.this = waypointMissionAbstraction$40;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(waypointMission$Builder0 == null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.NULL_MISSION);
            return;
        }
        if(!waypointMission$Builder0.isMissionComplete()) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIMissionError.INCOMPLETE_MISSION);
            return;
        }
        if(!this.jCa.Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionState.UPLOAD_STARTING)) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        this.jEw = false;
        WaypointAbstractionCacheData waypointAbstractionCacheData0 = this.jEy;
        if(waypointAbstractionCacheData0 != null) {
            waypointAbstractionCacheData0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMission$Builder0);
            this.jEy.jEf = null;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMission$Builder0, new CompletionCallback(waypointMission$Builder0, commonCallbacks$CompletionCallback0) {
            final Builder jEB;
            final WaypointMissionAbstraction jEz;
            final CompletionCallback val$callback;

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        });
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    public void cancelUploadingMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public FiniteStateMachine dbN() {
    }

    private void dcF() {
        if(DataFlycGetPushWayPointMissionCurrentEvent.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataFlycGetPushWayPointMissionCurrentEvent.getInstance());
        }
        if(DataFlycGetPushWayPointMissionInfo.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataFlycGetPushWayPointMissionInfo.getInstance());
        }
        if(DataOsdGetPushCommon.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataOsdGetPushCommon.getInstance());
        }
        if(DataOsdGetPushHome.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataOsdGetPushHome.getInstance());
        }
    }

    private void dcN() {

        class dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.2 implements CompletionCallback {
            final Builder jEB;
            final WaypointMissionAbstraction jEz;

            dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.2(WaypointMissionAbstraction waypointMissionAbstraction0, Builder waypointMission$Builder0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                int v = 0;
                WaypointMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jEz).set(false);
                if((this.jEz.dbO().equals(MissionState.RECOVERING)) && this.jEz.Wwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jEz)) == null) {
                    v = 1;
                }
                if(v != 0) {
                    if(dJIError0 != null) {
                        WaypointMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jEz);
                        return;
                    }
                    if(WaypointMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jEz) != null) {
                        WaypointMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jEz).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jEB);
                        WaypointMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jEz).dcK();
                    }
                    this.jEz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jEz), WaypointEvent.INITIALIZED);
                }
            }
        }

    }

    private MissionState dcj() {
    }

    public WaypointAbstractionCacheData ddA() {
    }

    public void ddu() {
    }

    public boolean ddv() {
    }

    private DJIError ddw() {
    }

    public void ddx() {
    }

    private boolean ddy() {
    }

    private DJIError ddz() {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void destroy() {
    }

    public void getPreviousInterruption(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.10 implements DJIGetCallback {
            final WaypointMissionAbstraction jEz;
            final CompletionCallbackWith val$callback;

            dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.10(WaypointMissionAbstraction waypointMissionAbstraction0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public static int lambda$2wsTpUTrm2t-MVgLgD1WJ7ajR-0(DataFlycWayPointMissionPauseOrResume dataFlycWayPointMissionPauseOrResume0) {
        return dataFlycWayPointMissionPauseOrResume0.getResult();
    }

    public static int lambda$8xXVVUY7DTNhpV437dkONd6bPlM(DataFlycWayPointMissionSwitch dataFlycWayPointMissionSwitch0) {
    }

    public static int lambda$Ub3bkxEbo1aV1KgK8vm6EipFbE4(DataFlycWayPointMissionPauseOrResume dataFlycWayPointMissionPauseOrResume0) {
    }

    public static int lambda$l-wgSpTPiS9NZ8vuldp-srLTjMA(DataFlycWayPointMissionSwitch dataFlycWayPointMissionSwitch0) {
    }

    public static void lambda$n7DxkePrWxVaUac6uydOEwBo-q8(Builder waypointMission$Builder0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushWayPointMissionCurrentEvent dataFlycGetPushWayPointMissionCurrentEvent0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
        if(dataOsdGetPushCommon0.isGetted()) {
            WaypointAbstractionCacheData waypointAbstractionCacheData0 = this.jEy;
            if(waypointAbstractionCacheData0 != null) {
                if(waypointAbstractionCacheData0.jCR != null && (dataOsdGetPushCommon0.getFlycState() != FLYC_STATE.NaviGo || !this.jEy.jCR.equals(FLYC_STATE.NaviGo))) {
                    boolean z = dataOsdGetPushCommon0.getFlycState() != FLYC_STATE.NaviGo;
                }
                WaypointAbstractionCacheData waypointAbstractionCacheData1 = this.jEy;
                waypointAbstractionCacheData1.jCQ = dataOsdGetPushCommon0.getModeChannel();
                WaypointAbstractionCacheData waypointAbstractionCacheData2 = this.jEy;
                waypointAbstractionCacheData2.jCR = dataOsdGetPushCommon0.getFlycState();
                this.ddu();
            }
        }
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    public void pauseMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void reset() {
    }

    public void resumeMission(CompletionCallback commonCallbacks$CompletionCallback0) {
        WaypointBuilder waypointAbstractionDataHolder$WaypointBuilder0 = new WaypointBuilder(WaypointEvent.EXECUTION_PROGRESS_UPDATE);
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState.EXECUTION_RESUMING, waypointAbstractionDataHolder$WaypointBuilder0)) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        DataFlycWayPointMissionPauseOrResume dataFlycWayPointMissionPauseOrResume0 = new DataFlycWayPointMissionPauseOrResume();
        dataFlycWayPointMissionPauseOrResume0.setCMD(CMD.RESUME);
        -..Lambda.WaypointMissionAbstraction.2wsTpUTrm2t-MVgLgD1WJ7ajR-0 -$$Lambda$WaypointMissionAbstraction$2wsTpUTrm2t-MVgLgD1WJ7ajR-00 = new -..Lambda.WaypointMissionAbstraction.2wsTpUTrm2t-MVgLgD1WJ7ajR-0(dataFlycWayPointMissionPauseOrResume0);
        ArrayList arrayList0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MissionState[]{MissionState.EXECUTING});
        WaypointBuilder waypointAbstractionDataHolder$WaypointBuilder1 = new WaypointBuilder(MissionEvent.EXECUTION_RESUME_FAILED);
        dataFlycWayPointMissionPauseOrResume0.start(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$WaypointMissionAbstraction$2wsTpUTrm2t-MVgLgD1WJ7ajR-00, MissionState.EXECUTION_RESUMING, arrayList0, MissionState.EXECUTION_PAUSED, waypointAbstractionDataHolder$WaypointBuilder1, commonCallbacks$CompletionCallback0));
    }

    public void setAutoFlightSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void startListen() {
    }

    public void startMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.11 {
        static final int[] $SwitchMap$dji$common$mission$waypoint$WaypointMissionExecuteState;
        static final int[] jEA;

        static {
        }
    }


    class dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.1 implements DJIParamAccessListener {
        final WaypointMissionAbstraction jEz;

        dji.internal.mission.abstraction.waypoint.WaypointMissionAbstraction.1(WaypointMissionAbstraction waypointMissionAbstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

