package com.dji.industry.pilot.missionflight.common.operator;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.manualflight.PilotVoiceNotifyManager.PilotVoiceNotifyType;
import dji.common.error.DJIError;
import dji.common.mission.waypoint.WaypointExecutionProgress;
import dji.common.mission.waypoint.WaypointMissionDownloadEvent;
import dji.common.mission.waypoint.WaypointMissionExecuteState;
import dji.common.mission.waypoint.WaypointMissionExecutionEvent;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.mission.waypoint.WaypointMissionUploadEvent;
import dji.sdk.mission.waypoint.WaypointMissionOperator;
import dji.sdk.mission.waypoint.WaypointMissionOperatorListener;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;

public class PilotMissionControlImplV1 implements PilotMissionControlImpl {
    private static final String TAG;
    private WaypointMissionOperator fwo;
    private PilotMissionControlListener fwp;
    private WaypointExecutionProgress fwq;
    private WaypointMissionExecuteState fwr;
    private WaypointMissionV1Impl fws;
    private WaypointMissionOperatorListener fwt;

    public PilotMissionControlImplV1(PilotMissionControlListener pilotMissionControlListener0) {

        class com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV1.1 implements WaypointMissionOperatorListener {
            final PilotMissionControlImplV1 fwu;

            com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV1.1(PilotMissionControlImplV1 pilotMissionControlImplV10) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionDownloadEvent waypointMissionDownloadEvent0) {
            }

            public static void lambda$DOWqjkw5_47cHuVEhbgnm5_4OCI(com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV1.1 pilotMissionControlImplV1$10, WaypointMissionDownloadEvent waypointMissionDownloadEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onDownloadUpdate(WaypointMissionDownloadEvent waypointMissionDownloadEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionFinish(DJIError dJIError0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionStart() {
                if(PilotMissionControlImplV1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwu) != null) {
                    PilotMissionControlImplV1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fwu).onExecutionStart();
                }
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onExecutionUpdate(WaypointMissionExecutionEvent waypointMissionExecutionEvent0) {
            }

            @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
            public void onUploadUpdate(WaypointMissionUploadEvent waypointMissionUploadEvent0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public boolean Wwwwwwwwwwww(double f, double f1) {
    }

    private void Wwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
        this.fwo.resumeMission(new -..Lambda.PilotMissionControlImplV1.k0Nx4btRiAl8Dnn2ksmhddWI4YU(completableEmitter0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    static WaypointMissionV1Impl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV1 pilotMissionControlImplV10) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    static WaypointExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV1 pilotMissionControlImplV10) {
    }

    static WaypointExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV1 pilotMissionControlImplV10, WaypointExecutionProgress waypointExecutionProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyType pilotVoiceNotifyManager$PilotVoiceNotifyType0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionV1Impl waypointMissionV1Impl0) {
        this.fws = waypointMissionV1Impl0;
        return Completable.ehq();
    }

    static MissionUploadEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV1 pilotMissionControlImplV10, WaypointMissionUploadEvent waypointMissionUploadEvent0) {
    }

    private MissionUploadEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionUploadEvent waypointMissionUploadEvent0) {
    }

    static PilotMissionControlListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV1 pilotMissionControlImplV10) {
    }

    static WaypointMissionV1Impl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV1 pilotMissionControlImplV10, WaypointMissionV1Impl waypointMissionV1Impl0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionControlImplV1 pilotMissionControlImplV10, WaypointExecutionProgress waypointExecutionProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionV1Impl waypointMissionV1Impl0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointExecutionProgress waypointExecutionProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotMissionResumeType pilotMissionResumeType0) {
        LogUtil.saveLog("PilotMissionControlImplV1", "resumeMission");
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV1.Ajtftu8xIHLGUBQmvFiikpe3I7Y(this));
    }

    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionV1Impl waypointMissionV1Impl0) {
        LogUtil.saveLog("PilotMissionControlImplV1", "uploadMission");
        this.fws = waypointMissionV1Impl0;
        this.fwq = null;
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV1.-DIgHaEqod1pxj4CytYeM3sLRo0(this, waypointMissionV1Impl0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV1.yAEcFU7xwjRCgFlIRAZfFsx4L_Q(this)));
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImpl
    public IWaypointMission bkK() {
        IWaypointMission iWaypointMission0 = this.fws;
        return iWaypointMission0 != null ? iWaypointMission0 : new WaypointMissionV1Impl(this.fwo.getLoadedMission());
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
        LogUtil.saveLog("PilotMissionControlImplV1", "cancelUploadingMission");
        if(this.fwo.getCurrentState() != WaypointMissionState.UPLOADING) {
            LogUtil.saveLog("PilotMissionControlImplV1", "cancelUploadingMission current state is not uploading,Return.");
            return Completable.ehq();
        }
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV1.9tF-RM3PeTANViLXaDuAbgLTPMg(this));
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkS() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkT() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public Completable bkU() {
        LogUtil.saveLog("PilotMissionControlImplV1", "stopMission");
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.PilotMissionControlImplV1.kjM59oX8N3DshCFf24FpE1oLthY(this));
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
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionControl
    public WaypointMissionState getCurrentState() {
    }

    public static void lambda$-DIgHaEqod1pxj4CytYeM3sLRo0(PilotMissionControlImplV1 pilotMissionControlImplV10, WaypointMissionV1Impl waypointMissionV1Impl0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$1KynB-8WUJsfH3eJsVsSU-kNQt4(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$3yTk5gPzuq9Z47bNsQCdPy41Nxg(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$5GQq1ezQzQtzjMHo39mGhC6Qa5Y(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0) {
        pilotMissionControlImplV10.Wwwwwwwwwwwwwwwwwwww(completableEmitter0);
    }

    public static void lambda$9elvNJzwKspvdo6uAn1bMq4iyUw(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        PilotMissionControlImplV1.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(completableEmitter0, dJIError0);
    }

    public static void lambda$9tF-RM3PeTANViLXaDuAbgLTPMg(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0) {
        pilotMissionControlImplV10.Wwwwwwwwwwwwwwwwwww(completableEmitter0);
    }

    public static void lambda$Ajtftu8xIHLGUBQmvFiikpe3I7Y(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$AkcrU1jSNmrlBfciuFxjA1qBdC8(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$CYuUoO_52hTkCtj4nJfcdaCv1qQ(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$FiFGXr9H4Z7izWCdwWGmmte3XhY(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$PIMnVhZdDAxz1d3bIxlujyKNkzE(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$QMuUJ6n1OH2ukQIKzWGxsh3fHf8(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0, DJIError dJIError0) {
        pilotMissionControlImplV10.Wwwwwwwwwwwwwwwwwwwwwwwwwww(completableEmitter0, dJIError0);
    }

    public static void lambda$Z3yb0O3mkOXBuIKTz__ILbGXAvE(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        PilotMissionControlImplV1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableEmitter0, dJIError0);
    }

    public static void lambda$k0Nx4btRiAl8Dnn2ksmhddWI4YU(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$kjM59oX8N3DshCFf24FpE1oLthY(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$lHJKfSG0iapQ9EEhfCBDG17ptrw(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$yAEcFU7xwjRCgFlIRAZfFsx4L_Q(PilotMissionControlImplV1 pilotMissionControlImplV10, CompletableEmitter completableEmitter0) {
    }

    private boolean ry(int v) {
        return this.fws != null && (this.fws.ry(v));
    }

    private boolean rz(int v) {
        return this.fws != null && (this.fws.rz(v));
    }

    class com.dji.industry.pilot.missionflight.common.operator.PilotMissionControlImplV1.2 {
        static final int[] $SwitchMap$dji$common$mission$waypoint$WaypointMissionExecuteState;

        static {
        }
    }

}

