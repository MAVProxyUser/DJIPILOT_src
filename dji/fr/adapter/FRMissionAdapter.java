package dji.fr.adapter;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Message;
import dji.common.mission.MissionMsgModel.DownloadedWPDetailedEvent;
import dji.common.mission.MissionMsgModel.DownloadedWPSummaryEvent;
import dji.common.mission.StateHelper;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.fr.inject.FRLibInjectManager;
import dji.fr.logic.FRBaseAdapter;
import dji.fr.natives.FRCore;
import dji.fr.utils.StaticHandler.StaticHoler;
import dji.fr.utils.StaticHandler;
import dji.internal.mission.abstraction.waypoint.WaypointAbstractionDataHolder;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionCurrentEvent;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FRMissionAdapter extends FRBaseAdapter implements Handler.Callback, StaticHoler {
    private static final int jdc;
    private static final int jdd;
    private Subscription jde;
    private StaticHandler mHandler;
    private WaypointMission waypointMission;

    public FRMissionAdapter(Context context0) {
    }

    private void FC(int v) {
    }

    private void FD(int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FRMissionAdapter fRMissionAdapter0, WaypointAbstractionDataHolder waypointAbstractionDataHolder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointAbstractionDataHolder waypointAbstractionDataHolder0) {
        WaypointMissionState waypointMissionState0 = StateHelper.convertToWaypointPublicState(waypointAbstractionDataHolder0.dbI());
        WaypointMissionState waypointMissionState1 = StateHelper.convertToWaypointPublicState(waypointAbstractionDataHolder0.dbJ());
        this.LOGD("get the uploaded data: previousState:" + waypointMissionState0.getName() + " currentState:" + waypointMissionState1.getName());
        if((WaypointMissionState.READY_TO_EXECUTE.equals(waypointMissionState0)) && (WaypointMissionState.EXECUTING.equals(waypointMissionState1))) {
            this.waypointMission = FRLibInjectManager.cTs().getLoadedMission();
            StaticHandler staticHandler0 = this.mHandler;
            if(staticHandler0 != null) {
                staticHandler0.sendEmptyMessageDelayed(1, 100L);
                if(this.waypointMission != null && this.waypointMission.getWaypointCount() > 0) {
                    this.FD(0);
                }
            }
        }
    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSR() {

        class dji.fr.adapter.FRMissionAdapter.1 implements Action1 {
            final FRMissionAdapter jdf;

            dji.fr.adapter.FRMissionAdapter.1(FRMissionAdapter fRMissionAdapter0) {
            }

            public void call(WaypointAbstractionDataHolder waypointAbstractionDataHolder0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.fr.logic.FRBaseAdapter
    public void cSS() {
    }

    private void cTf() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    @Override  // dji.fr.utils.StaticHandler$StaticHoler
    public boolean isFinished() {
    }

    public void onEvent3BackgroundThread(DownloadedWPDetailedEvent missionMsgModel$DownloadedWPDetailedEvent0) {
    }

    public void onEvent3BackgroundThread(DownloadedWPSummaryEvent missionMsgModel$DownloadedWPSummaryEvent0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushWayPointMissionCurrentEvent dataFlycGetPushWayPointMissionCurrentEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
        if(dataFlycGetPushWayPointMissionInfo0.getRecData() != null) {
            FRCore.updateGSMissionStatusData(dataFlycGetPushWayPointMissionInfo0.getRecData());
        }
    }
}

