package com.dji.industry.pilot.missionflight.waypoint;

import android.util.SparseArray;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.domain.event.DroneEvent;
import dji.common.error.DJIError;
import dji.common.mission.waypoint.WaypointMissionDownloadEvent;
import dji.common.mission.waypoint.WaypointMissionExecutionEvent;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.mission.waypoint.WaypointMissionUploadEvent;
import dji.sdk.mission.waypoint.WaypointMissionOperator;
import dji.sdk.mission.waypoint.WaypointMissionOperatorListener;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;

public class WaypointExecuteManager {
    private static final String TAG;
    MissionFlightInteractor eFM;
    private static WaypointExecuteManager fQm;
    private WaypointMissionState fQn;
    private final SparseArray fQo;
    private WaypointMissionOperatorListener fQp;
    private WaypointMissionOperator fwo;
    private boolean mInitialized;

    static {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
        int v = this.bsR();
        if(!singleEmitter0.isDisposed()) {
            if(v == 0) {
                singleEmitter0.onError(new RuntimeException("Not Found Executing Mission!"));
                return;
            }
            singleEmitter0.onSuccess(Short.valueOf(((short)v)));
        }
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Short short0) throws Exception {
        String s = (String)this.fQo.get(short0.shortValue());
        return s == null ? this.eFM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short0.shortValue()).Kkkkkkk(new -..Lambda.WaypointExecuteManager.r9mnZo40uOJqOyJKGdEL-_iYZss(this, short0)) : Single.fE(s);
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Short short0, WaypointMissionModel waypointMissionModel0) throws Exception {
        if(waypointMissionModel0 != null && waypointMissionModel0.aaz() != null) {
            String s = waypointMissionModel0.aaz().getName();
            this.fQo.put(short0.shortValue(), s);
            return s;
        }
        return "";
    }

    private void atQ() {
    }

    private void blG() {
    }

    public WaypointMissionState bsQ() {
    }

    public short bsR() {
    }

    public Single bsS() {
    }

    public void create() {
    }

    public void destroy() {
    }

    public static WaypointExecuteManager getInstance() {
        return WaypointExecuteManager.fQm;
    }

    public static void lambda$Oub6aLyOUWOjIIAg_pzeqj-r4VU(WaypointExecuteManager waypointExecuteManager0, SingleEmitter singleEmitter0) {
    }

    public static SingleSource lambda$TQBDagzw5jKdE5ATphHMYkNnU2E(WaypointExecuteManager waypointExecuteManager0, Short short0) {
        return waypointExecuteManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short0);
    }

    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
    }

    public WaypointMissionState produceWaypointMissionState() {
    }

    class com.dji.industry.pilot.missionflight.waypoint.WaypointExecuteManager.1 implements WaypointMissionOperatorListener {
        final WaypointExecuteManager fQq;

        com.dji.industry.pilot.missionflight.waypoint.WaypointExecuteManager.1(WaypointExecuteManager waypointExecuteManager0) {
        }

        @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
        public void onDownloadUpdate(WaypointMissionDownloadEvent waypointMissionDownloadEvent0) {
            LogUtil.d("WaypointExecuteManager", "onDownloadUpdate: ");
            this.fQq.blG();
        }

        @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
        public void onExecutionFinish(DJIError dJIError0) {
            LogUtil.d("WaypointExecuteManager", "onExecutionFinish: ");
            this.fQq.blG();
        }

        @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
        public void onExecutionStart() {
        }

        @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
        public void onExecutionUpdate(WaypointMissionExecutionEvent waypointMissionExecutionEvent0) {
        }

        @Override  // dji.sdk.mission.waypoint.WaypointMissionOperatorListener
        public void onUploadUpdate(WaypointMissionUploadEvent waypointMissionUploadEvent0) {
        }
    }

}

