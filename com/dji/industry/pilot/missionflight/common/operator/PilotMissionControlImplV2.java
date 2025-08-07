package com.dji.industry.pilot.missionflight.common.operator;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.exception.ErrorCode.MissionV2Error;
import com.dji.industry.pilot.data.exception.ErrorCode.WaypointError;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager.PilotVoiceNotifyType;
import dji.common.error.DJIError;
import dji.common.error.DJIWaypointV2Error;
import dji.common.mission.waypoint.WaypointDownloadProgress;
import dji.common.mission.waypoint.WaypointMissionDownloadEvent;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.mission.waypoint.WaypointMissionUploadEvent;
import dji.common.mission.waypoint.WaypointUploadProgress;
import dji.common.mission.waypointv2.Action.ActionDownloadEvent;
import dji.common.mission.waypointv2.Action.ActionExecutionEvent;
import dji.common.mission.waypointv2.Action.ActionExecutionProgress;
import dji.common.mission.waypointv2.Action.ActionState;
import dji.common.mission.waypointv2.Action.ActionUploadEvent;
import dji.common.mission.waypointv2.Action.ActionUploadProgress;
import dji.common.mission.waypointv2.Action.InterruptRecoverActionType;
import dji.common.mission.waypointv2.WaypointV2DownloadProgress;
import dji.common.mission.waypointv2.WaypointV2ExecutionProgress;
import dji.common.mission.waypointv2.WaypointV2MissionDownloadEvent;
import dji.common.mission.waypointv2.WaypointV2MissionExecuteState;
import dji.common.mission.waypointv2.WaypointV2MissionExecutionEvent;
import dji.common.mission.waypointv2.WaypointV2MissionState;
import dji.common.mission.waypointv2.WaypointV2MissionUploadEvent;
import dji.common.mission.waypointv2.WaypointV2SuspendType;
import dji.common.mission.waypointv2.WaypointV2UploadProgress;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.mission.abstraction.waypointv2.WaypointV2ExecutionProgressImpl.Builder;
import dji.internal.mission.abstraction.waypointv2.WaypointV2ExecutionProgressImpl;
import dji.sdk.mission.MissionControl;
import dji.sdk.mission.waypoint.WaypointV2ActionListener;
import dji.sdk.mission.waypoint.WaypointV2MissionOperator;
import dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;

public class PilotMissionControlImplV2 implements PilotMissionControlImpl {
    private static final String TAG;
    private WaypointV2MissionExecuteState fwA;
    private WaypointV2SuspendType fwB;
    private int fwC;
    private PilotMissionControlListener fwp;
    private WaypointV2MissionOperator fwv;
    private WaypointMissionV2Impl fww;
    private WaypointV2ActionListener fwx;
    private WaypointV2MissionOperatorListener fwy;
    private WaypointV2ExecutionProgress fwz;

    public PilotMissionControlImplV2(PilotMissionControlListener pilotMissionControlListener0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Www(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwww(CompletableEmitter completableEmitter0) throws Exception {
        this.fwv.cancelV2UploadAction(new -..Lambda.PilotMissionControlImplV2._LPteWcz6dPDeTgMlugEH4usr7w(completableEmitter0));
    }

    private void Wwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
        if(this.fwv != null) {
            completableEmitter0.onComplete();
            return;
        }
        LogUtil.saveLog("PilotMissionControlImplV2", "pauseMission fail operator is null!");
        completableEmitter0.onError(new WaypointException(WaypointError.MISSION_PARAM_NOT_VALID));
    }

    private void Wwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public boolean Wwwwwwwwwwww(double f, double f1) {
        WaypointV2ExecutionProgress waypointV2ExecutionProgress0 = this.fwz;
        if(waypointV2ExecutionProgress0 != null) {
            int v = waypointV2ExecutionProgress0.getTargetWaypointIndex() != 0 || this.fwz.getExecuteState() != WaypointV2MissionExecuteState.RETURN_TO_FIRST_WAYPOINT ? 0 : 1;
            if(this.fww == null) {
                return false;
            }
            return this.fwz.getTargetWaypointIndex() >= this.fww.getWaypointCount() - 1 || v != 0 ? this.fww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, this.fww.getWaypointCount() - 1) : false;
        }
        return this.fww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, this.fww.getWaypointCount() - 1);
    }

    private void Wwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
        if(dJIWaypointV2Error0 != null) {
            LogUtil.saveLog("PilotMissionControlImplV2", "uploadMission fail upload mission error " + dJIWaypointV2Error0.getErrorCode());
            Object[] arr_object = {MissionV2Error.find(dJIWaypointV2Error0.getErrorCode()).getMessage()};
            completableEmitter0.onError(new WaypointException(WaypointError.WAYPOINT_MISSION_UPLOAD_FAILED, arr_object));
            return;
        }
        completableEmitter0.onComplete();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
        if(dJIWaypointV2Error0 != null) {
            LogUtil.saveLog("PilotMissionControlImplV2", "retryUploadMission fail error " + dJIWaypointV2Error0.getErrorCode());
            Object[] arr_object = {MissionV2Error.find(dJIWaypointV2Error0.getErrorCode()).getMessage()};
            completableEmitter0.onError(new WaypointException(WaypointError.WAYPOINT_MISSION_RETRY_UPLOAD_FAILED, arr_object));
            return;
        }
        completableEmitter0.onComplete();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        if(dJIError0 != null) {
            LogUtil.saveLog("PilotMissionControlImplV2", "cancelV2UploadAction fail error " + dJIError0.getErrorCode());
            Object[] arr_object = {MissionV2Error.find(dJIError0.getErrorCode()).getMessage()};
            completableEmitter0.onError(new WaypointException(WaypointError.WAYPOINT_MISSION_CANCEL_UPLOAD_FAILED, arr_object));
            return;
        }
        LogUtil.saveLog("PilotMissionControlImplV2", "cancelV2UploadAction complete");
        completableEmitter0.onComplete();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    static WaypointMissionV2Impl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    static MissionUploadEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, ActionUploadEvent actionUploadEvent0) {
        return pilotMissionControlImplV20.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionUploadEvent0);
    }

    static MissionUploadEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
        return pilotMissionControlImplV20.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2MissionUploadEvent0);
    }

    static PilotMissionControlListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20) {
    }

    private WaypointMissionUploadEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionUploadEvent actionUploadEvent0) {
        return "ActionUploadEventImpl{previousState=" + actionUploadEvent0.getPreviousState() + ", currentState=" + actionUploadEvent0.getCurrentState() + ", djiError=" + actionUploadEvent0.getError() + ", progress=" + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionUploadEvent0.getProgress()) + '}';
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2ExecutionProgress waypointV2ExecutionProgress0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2UploadProgress waypointV2UploadProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType pilotVoiceNotifyManager$PilotVoiceNotifyType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointV2ExecutionProgress waypointV2ExecutionProgress0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
        if(dJIWaypointV2Error0 != null) {
            LogUtil.saveLog("PilotMissionControlImplV2", "stopMission fail error " + dJIWaypointV2Error0.getErrorCode());
            Object[] arr_object = {MissionV2Error.find(dJIWaypointV2Error0.getErrorCode()).getMessage()};
            completableEmitter0.onError(new WaypointException(WaypointError.WAYPOINT_MISSION_STOP_FAILED, arr_object));
            return;
        }
        completableEmitter0.onComplete();
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionV2Impl waypointMissionV2Impl0) {
    }

    private MissionUploadEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionUploadEvent actionUploadEvent0) {
        int v1;
        MissionUploadEvent missionUploadEvent0 = new MissionUploadEvent(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionUploadEvent0.getPreviousState()), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionUploadEvent0.getCurrentState()));
        if(missionUploadEvent0.getPreviousState() == WaypointMissionState.UNKNOWN && actionUploadEvent0.getError() != null) {
            missionUploadEvent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState.UPLOADING);
        }
        missionUploadEvent0.setError(actionUploadEvent0.getError());
        ActionUploadProgress actionUploadProgress0 = actionUploadEvent0.getProgress();
        WaypointMissionV2Impl waypointMissionV2Impl0 = this.fww;
        if(waypointMissionV2Impl0 != null) {
            if(actionUploadProgress0 == null) {
                v1 = waypointMissionV2Impl0.getWaypointCount() * 100 / (this.fww.blJ() + this.fww.getWaypointCount());
            }
            else {
                int v = this.fww.getWaypointCount();
                v1 = (waypointMissionV2Impl0.getWaypointCount() + actionUploadProgress0.getLastUploadedWaypointIndex() + 1) * 100 / (this.fww.blJ() + v);
            }
            missionUploadEvent0.setProgress(v1);
        }
        return missionUploadEvent0;
    }

    private MissionUploadEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
    }

    static WaypointMissionV2Impl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointMissionV2Impl waypointMissionV2Impl0) {
    }

    private WaypointDownloadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2DownloadProgress waypointV2DownloadProgress0) {
    }

    private WaypointMissionDownloadEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionDownloadEvent waypointV2MissionDownloadEvent0) {
    }

    private WaypointMissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionState actionState0) {
    }

    private WaypointMissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionState waypointV2MissionState0) {
    }

    private WaypointUploadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2UploadProgress waypointV2UploadProgress0) {
    }

    static WaypointV2ExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20) {
    }

    static WaypointV2ExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointV2ExecutionProgress waypointV2ExecutionProgress0) {
    }

    static WaypointV2SuspendType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointV2SuspendType waypointV2SuspendType0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, ActionExecutionEvent actionExecutionEvent0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, ActionUploadEvent actionUploadEvent0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointV2MissionExecutionEvent waypointV2MissionExecutionEvent0) {
        return pilotMissionControlImplV20.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2MissionExecutionEvent0);
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
        return pilotMissionControlImplV20.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2MissionUploadEvent0);
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionExecutionEvent actionExecutionEvent0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionExecutionProgress actionExecutionProgress0) {
        return actionExecutionProgress0 == null ? "" : "{actionID=" + actionExecutionProgress0.getExecutionActionID() + ", isSuccess=" + actionExecutionProgress0.isSuccess() + '}';
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionUploadProgress actionUploadProgress0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionExecutionEvent waypointV2MissionExecutionEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2 pilotMissionControlImplV20, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0, CompletableEmitter completableEmitter0) throws Exception {
        if(this.fwB == WaypointV2SuspendType.INTERRUPT) {
            InterruptRecoverActionType interruptRecoverActionType0 = InterruptRecoverActionType.GoBackToRecordPoint;
            if(pilotMissionResumeType0 == PilotMissionResumeType.NEXT_POINT) {
                interruptRecoverActionType0 = InterruptRecoverActionType.GoBackToNextPoint;
            }
            else if(pilotMissionResumeType0 == PilotMissionResumeType.DOUBLE_NEXT_POINT) {
                interruptRecoverActionType0 = InterruptRecoverActionType.GoBackToNextNextPoint;
            }
            this.fwv.recoverMission(interruptRecoverActionType0, new -..Lambda.PilotMissionControlImplV2.EcowLLgflNGXuuz7aCzoDXHHmgw(completableEmitter0));
            return;
        }
        this.fwv.recoverMission(new -..Lambda.PilotMissionControlImplV2.a5exUp2wgQnsvPvrze_OHJZg20Q(completableEmitter0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionV2Impl waypointMissionV2Impl0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWaypointV2Error dJIWaypointV2Error0) {
        if(dJIWaypointV2Error0 != null) {
            LogUtil.saveLog("PilotMissionControlImplV2", "upload actions error " + dJIWaypointV2Error0.getErrorCode());
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2ExecutionProgress waypointV2ExecutionProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionV2Impl waypointMissionV2Impl0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public IWaypointMission bkK() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public Completable bkL() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public boolean bkM() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public boolean bkN() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public boolean bkO() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public boolean bkP() {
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
        LogUtil.saveLog("PilotMissionControlImplV2", "stopMission");
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV2.WBPObxMeEVEwDDU8-rDZocYBi94(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV2.GJCXrJI1872XE_jDVmabNWAQqaU(this)));
    }

    private void bkV() {

        class com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.1 implements WaypointV2ActionListener {
            final PilotMissionControlImplV2 fwD;

            com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.1(PilotMissionControlImplV2 pilotMissionControlImplV20) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionUploadEvent actionUploadEvent0) {
                if(PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD) != null) {
                    PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD, actionUploadEvent0));
                }
            }

            private void bkW() {
                if(PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD) != null) {
                    PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MissionExecutionEvent(PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD).getTargetWaypointIndex(), (PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD) == null ? 0 : PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD).getWaypointCount())));
                }
            }

            public static void lambda$NT-1g3n5vjs_lbvXzBZRSkaA4bo(com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.1 pilotMissionControlImplV2$10, ActionUploadEvent actionUploadEvent0) {
            }

            public static void lambda$mqtYfQOXzXMqtqIVzkrmVfMd31k(com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.1 pilotMissionControlImplV2$10) {
                pilotMissionControlImplV2$10.bkW();
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2ActionListener
            public void onDownloadUpdate(ActionDownloadEvent actionDownloadEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2ActionListener
            public void onExecutionFinish(DJIWaypointV2Error dJIWaypointV2Error0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2ActionListener
            public void onExecutionStart() {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2ActionListener
            public void onExecutionUpdate(ActionExecutionEvent actionExecutionEvent0) {
                LogUtil.saveLog("PilotMissionControlImplV2", "action execution update " + PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD, actionExecutionEvent0));
                if(PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD) != null && PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD).getTargetWaypointIndex() == 0 && !PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD).isWaypointReached() && actionExecutionEvent0.getProgress() != null) {
                    LogUtil.saveLog("PilotMissionControlImplV2", "execute progress abnormal, fix manual");
                    WaypointV2ExecutionProgressImpl waypointV2ExecutionProgressImpl0 = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionExecuteState.MOVING).qe(true).Hh(1).ddI();
                    PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD, waypointV2ExecutionProgressImpl0);
                    AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV2.1.mqtYfQOXzXMqtqIVzkrmVfMd31k(this));
                }
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2ActionListener
            public void onUploadUpdate(ActionUploadEvent actionUploadEvent0) {
                LogUtil.saveLog("PilotMissionControlImplV2", "action upload update:" + PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwD, actionUploadEvent0));
                AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV2.1.NT-1g3n5vjs_lbvXzBZRSkaA4bo(this, actionUploadEvent0));
            }
        }


        class com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.2 implements WaypointV2MissionOperatorListener {
            final PilotMissionControlImplV2 fwD;

            com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.2(PilotMissionControlImplV2 pilotMissionControlImplV20) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIWaypointV2Error dJIWaypointV2Error0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionDownloadEvent waypointV2MissionDownloadEvent0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2MissionExecutionEvent waypointV2MissionExecutionEvent0) {
            }

            private void bkX() {
            }

            public static void lambda$4xECO2k6cqpB8K3TXd4Dqr-Ctg0(com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.2 pilotMissionControlImplV2$20, DJIWaypointV2Error dJIWaypointV2Error0) {
            }

            public static void lambda$6-NPsq2voVvurvF6vgKQvjodAYk(com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.2 pilotMissionControlImplV2$20, WaypointV2MissionDownloadEvent waypointV2MissionDownloadEvent0) {
            }

            public static void lambda$7ee2c4oceqqBDh-S7iCxBjJnGDQ(com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.2 pilotMissionControlImplV2$20) {
                pilotMissionControlImplV2$20.bkX();
            }

            public static void lambda$IZ8X1uaMdE3tlGTRn5pErIdZbyo(com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.2 pilotMissionControlImplV2$20, WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
            }

            public static void lambda$weqEYCmdWiBq5MBD14pz2oh1GO8(com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.2 pilotMissionControlImplV2$20, WaypointV2MissionExecutionEvent waypointV2MissionExecutionEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
            public void onDownloadUpdate(WaypointV2MissionDownloadEvent waypointV2MissionDownloadEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
            public void onExecutionFinish(DJIWaypointV2Error dJIWaypointV2Error0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
            public void onExecutionStart() {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
            public void onExecutionStopped() {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
            public void onExecutionUpdate(WaypointV2MissionExecutionEvent waypointV2MissionExecutionEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointV2MissionOperatorListener
            public void onUploadUpdate(WaypointV2MissionUploadEvent waypointV2MissionUploadEvent0) {
            }
        }


        class com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.3 implements CompletionCallbackWith {
            final PilotMissionControlImplV2 fwD;

            com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.3() {
                PilotMissionControlImplV2.this = pilotMissionControlImplV20;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2SuspendType waypointV2SuspendType0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public boolean bkY() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable ca(Object object0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable cb(Object object0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public void destroy() {
        WaypointV2MissionOperator waypointV2MissionOperator0 = this.fwv;
        if(waypointV2MissionOperator0 != null) {
            waypointV2MissionOperator0.removeActionListener(this.fwx);
            this.fwv.removeWaypointListener(this.fwy);
        }
        MissionControl.getInstance().destroy();
        this.fww = null;
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public WaypointMissionState getCurrentState() {
    }

    public static void lambda$058BzIaWspc774DxxIAUdIUZG3o(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$1LZY8QCwyp5qOwZsWcMAi2YwgrE(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$CEcu3QHSUX912uLqutoxOj28w1Y(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$EEtS75xZ5pJlw356s2qjN0t4aDI(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$EcowLLgflNGXuuz7aCzoDXHHmgw(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$GJCXrJI1872XE_jDVmabNWAQqaU(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$I2TiHlZ8b6TwkSPtpjXe2SMZk_M(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
        pilotMissionControlImplV20.Wwwwwwwwwwww(completableEmitter0);
    }

    public static void lambda$ILNcJZLS24wI-K7bm2t0vC6RkNY(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$Jhj0Kgk0WBB56r4Vjrhtzxlab4U(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$KqG-FrGE9P9KGhiQjMZ6sINHtzE(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$MkKljG0evb_oZt9PdAmvZwYbX4o(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
        pilotMissionControlImplV20.Kkkkkkkkkkkkkkkkkkkkkkkkkk(completableEmitter0);
    }

    public static void lambda$QTVX0iQw4e8689o0_EEloA3Z1no(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
        pilotMissionControlImplV20.Wwwwww(completableEmitter0);
    }

    public static void lambda$SolvZpCqY1G2b6Dip7uT-NMx5Bo(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$Swbyrea8MJ5JuxlFJmN8Bm82Dy8(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$UuimODYo8j_Z7m7BQmhYzj158k4(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
        pilotMissionControlImplV20.Wwwwwwwwwwwwwwww(completableEmitter0);
    }

    public static void lambda$WBPObxMeEVEwDDU8-rDZocYBi94(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$WkTrdSsjrfVobdOWGQcQd4NO-oU(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$XBBLZkDQcS_ddY2zPgu7UkvHf_Y(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
        PilotMissionControlImplV2.Wwwwwwwwwwwwwwwwwwwwwwwwww(completableEmitter0, dJIWaypointV2Error0);
    }

    public static void lambda$_LPteWcz6dPDeTgMlugEH4usr7w(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$a5exUp2wgQnsvPvrze_OHJZg20Q(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$bFmCjI7SeUNPwWmamh6y6Bgh1qU(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointMissionV2Impl waypointMissionV2Impl0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$cRzGGkmOaJKE2FuaysS-O2QJWA4(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$drQqgVQKjh5GwzEwAueLHnwImBo(PilotMissionControlImplV2 pilotMissionControlImplV20, PilotMissionResumeType pilotMissionResumeType0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$gawQHyIlMZiIlu8QJ4hJLfewHa8(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$htvjXchjrQ3YX2EmM2X4xxxd83Q(DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$pBUEkEkXlrsPocGvb7A2t_kE6UA(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$rWjw1CtA3hHSUSfcLBYjOkGYgSc(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$tC8E6jaEWpihaF2bvS0Bj-tg55A(CompletableEmitter completableEmitter0, DJIWaypointV2Error dJIWaypointV2Error0) {
    }

    public static void lambda$udZk9xJAQ-deQZI9_knXoKJTvrk(PilotMissionControlImplV2 pilotMissionControlImplV20, CompletableEmitter completableEmitter0) {
    }

    private void z(List list0) {
    }

    class com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV2.4 {
        static final int[] fwE;
        static final int[] fwF;
        static final int[] fwG;

        static {
        }
    }

}

