package dji.waypointv2.abstraction;

import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointActionType;
import dji.common.mission.waypoint.WaypointDownloadProgress;
import dji.common.mission.waypoint.WaypointExecutionProgress;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionExecuteState;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.common.mission.waypoint.WaypointMissionGotoWaypointMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.mission.waypoint.WaypointTurnMode;
import dji.common.mission.waypoint.WaypointUploadProgress;
import dji.sdksharedlib.extension.CacheHelper;
import dji.waypointv2.common.waypointv1.ActionType;
import dji.waypointv2.common.waypointv1.FinishedAction;
import dji.waypointv2.common.waypointv1.FlightPathMode;
import dji.waypointv2.common.waypointv1.GotoWaypointMode;
import dji.waypointv2.common.waypointv1.HeadingMode;
import dji.waypointv2.common.waypointv1.LocationCoordinate2D;
import dji.waypointv2.common.waypointv1.TurnMode;
import dji.waypointv2.common.waypointv1.V1AbstractionEvent;
import dji.waypointv2.common.waypointv1.V1AbstractionState;
import dji.waypointv2.common.waypointv1.V1DownloadProgress;
import dji.waypointv2.common.waypointv1.V1ExecuteState;
import dji.waypointv2.common.waypointv1.V1ExecutionProgress;
import dji.waypointv2.common.waypointv1.V1UploadProgress;
import dji.waypointv2.common.waypointv1.V1WaypointItem;
import dji.waypointv2.common.waypointv1.V1WaypointMission;
import dji.waypointv2.common.waypointv1.WaypointAction;
import java.util.ArrayList;
import java.util.List;

public class TypeConverter {
    public static WaypointMissionState Wb(int v) {
        switch(v) {
            case 0: {
                return WaypointMissionState.UNKNOWN;
            }
            case 1: {
                return WaypointMissionState.DISCONNECTED;
            }
            case 2: {
                return WaypointMissionState.RECOVERING;
            }
            case 3: {
                return WaypointMissionState.NOT_SUPPORTED;
            }
            case 7: 
            case 8: {
                return WaypointMissionState.READY_TO_EXECUTE;
            }
            case 11: 
            case 12: 
            case 15: {
                return WaypointMissionState.EXECUTION_PAUSED;
            }
            case 9: 
            case 10: 
            case 13: 
            case 14: 
            case 16: {
                return WaypointMissionState.EXECUTING;
            }
            case 4: 
            case 5: 
            case 17: {
                return WaypointMissionState.READY_TO_UPLOAD;
            }
            case 6: 
            case 18: {
                return WaypointMissionState.UPLOADING;
            }
            default: {
                return WaypointMissionState.UNKNOWN;
            }
        }
    }

    public static FinishedAction Wwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public static V1WaypointItem Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0) {
    }

    public static HeadingMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    public static LocationCoordinate2D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.model.LocationCoordinate2D locationCoordinate2D0) {
    }

    public static FlightPathMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFlightPathMode waypointMissionFlightPathMode0) {
    }

    public static GotoWaypointMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionGotoWaypointMode waypointMissionGotoWaypointMode0) {
    }

    public static V1WaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMission waypointMission0) {
    }

    public static WaypointAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.mission.waypoint.WaypointAction waypointAction0) {
    }

    public static MissionEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1AbstractionEvent v1AbstractionEvent0) {
    }

    public static MissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1AbstractionState v1AbstractionState0) {
    }

    public static Waypoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WaypointItem v1WaypointItem0) {
    }

    public static dji.common.mission.waypoint.WaypointAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointAction waypointAction0) {
    }

    public static WaypointActionType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionType actionType0) {
    }

    public static WaypointDownloadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1DownloadProgress v1DownloadProgress0) {
    }

    public static WaypointExecutionProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1ExecutionProgress v1ExecutionProgress0) {
    }

    public static WaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1WaypointMission v1WaypointMission0) {
    }

    public static WaypointMissionExecuteState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1ExecuteState v1ExecuteState0) {
    }

    public static WaypointMissionFinishedAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FinishedAction finishedAction0) {
    }

    public static WaypointMissionFlightPathMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightPathMode flightPathMode0) {
    }

    public static WaypointMissionGotoWaypointMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GotoWaypointMode gotoWaypointMode0) {
    }

    public static WaypointMissionHeadingMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadingMode headingMode0) {
    }

    public static WaypointTurnMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TurnMode turnMode0) {
    }

    public static WaypointUploadProgress Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(V1UploadProgress v1UploadProgress0) {
        if(v1UploadProgress0 == null) {
            return null;
        }
        WaypointUploadProgress waypointUploadProgress0 = new WaypointUploadProgress();
        waypointUploadProgress0.isSummaryUploaded = CacheHelper.toBool(v1UploadProgress0.is_waypoint_summary_uploaded);
        waypointUploadProgress0.totalWaypointCount = CacheHelper.toInt(v1UploadProgress0.total_waypoint_count);
        waypointUploadProgress0.uploadedWaypointIndex = CacheHelper.toInt(v1UploadProgress0.uploaded_waypoint_index);
        return waypointUploadProgress0;
    }

    public static dji.common.model.LocationCoordinate2D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate2D locationCoordinate2D0) {
    }

    public static ActionType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionType waypointActionType0) {
    }

    public static TurnMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointTurnMode waypointTurnMode0) {
    }

    public static double dV(float f) {
    }

    public static List gr(List list0) {
    }

    public static List gs(List list0) {
        if(list0 == null) {
            return null;
        }
        List list1 = new ArrayList();
        for(Object object0: list0) {
            Waypoint waypoint0 = (Waypoint)object0;
            if(waypoint0 == null) {
                continue;
            }
            list1.add(TypeConverter.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(waypoint0));
        }
        return list1;
    }

    public static List gt(List list0) {
        if(list0 == null) {
            return null;
        }
        List list1 = new ArrayList();
        for(Object object0: list0) {
            dji.common.mission.waypoint.WaypointAction waypointAction0 = TypeConverter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointAction)object0));
            if(waypointAction0 == null) {
                continue;
            }
            list1.add(waypointAction0);
        }
        return list1;
    }

    public static List gu(List list0) {
        if(list0 == null) {
            return null;
        }
        List list1 = new ArrayList();
        for(Object object0: list0) {
            dji.common.mission.waypoint.WaypointAction waypointAction0 = (dji.common.mission.waypoint.WaypointAction)object0;
            if(waypointAction0 == null) {
                continue;
            }
            list1.add(TypeConverter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointAction0));
        }
        return list1;
    }

    class dji.waypointv2.abstraction.TypeConverter.1 {
        static final int[] $SwitchMap$dji$waypointv2$common$waypointv1$V1AbstractionEvent;
        static final int[] ngU;

        static {
        }
    }

}

