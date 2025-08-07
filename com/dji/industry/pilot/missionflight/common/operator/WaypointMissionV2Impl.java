package com.dji.industry.pilot.missionflight.common.operator;

import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.industry.pilot.missionflight.waypoint.utils.WaypointUtils2;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.mission.waypointv2.Action.ActionTypes.ActionTriggerType;
import dji.common.mission.waypointv2.Action.WaypointActuator;
import dji.common.mission.waypointv2.Action.WaypointTrigger;
import dji.common.mission.waypointv2.Action.WaypointV2Action;
import dji.common.mission.waypointv2.WaypointV2;
import dji.common.mission.waypointv2.WaypointV2Mission;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.MissionFinishedAction;
import java.util.List;

public class WaypointMissionV2Impl implements IWaypointMission {
    private static final String TAG;
    WaypointV2Mission fxC;
    List fxD;

    public WaypointMissionV2Impl(WaypointV2Mission waypointV2Mission0, List list0) {
        this.fxC = waypointV2Mission0;
        this.fxD = list0;
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public WaypointException Kkkkkk(float f, float f1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointTrigger waypointTrigger0, WaypointActuator waypointActuator0) {
        int v = waypointTrigger0.getTriggerType() != ActionTriggerType.ASSOCIATE || waypointTrigger0.getAssociateParam() == null ? 0 : ((int)waypointTrigger0.getAssociateParam().getWaitingTime());
        switch(com.dji.industry.pilot.missionflight.common.operator.WaypointMissionV2Impl.1.fxE[waypointActuator0.getActuatorType().ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                return v + 1;
            }
            case 5: {
                return v + 5;
            }
            default: {
                return v;
            }
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0, int v, boolean z) {
        if(v >= 0 && v < this.fxC.getWaypointCount()) {
            WaypointV2Mission waypointV2Mission0 = this.fxC;
            if(waypointV2Mission0 != null) {
                List list0 = waypointV2Mission0.getWaypointList();
                if(CollectionUtil.isEmpty(list0)) {
                    return 0;
                }
                float f = this.fxC.getAutoFlightSpeed();
                if(z) {
                    WaypointV2 waypointV20 = (WaypointV2)list0.get(0);
                    WaypointV2 waypointV21 = (WaypointV2)list0.get(list0.size() - 1);
                    return location3D0 == null || !location3D0.isAvailable() ? WaypointUtils2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Location3D(waypointV21.getCoordinate().getLatitude(), waypointV21.getCoordinate().getLongitude(), ((float)waypointV21.getAltitude())), new Location3D(waypointV20.getCoordinate().getLatitude(), waypointV20.getCoordinate().getLongitude(), ((float)waypointV20.getAltitude())), f) : WaypointUtils2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(location3D0, new Location3D(waypointV20.getCoordinate().getLatitude(), waypointV20.getCoordinate().getLongitude(), ((float)waypointV20.getAltitude())), f);
                }
                if(v > 0 && v <= list0.size()) {
                    WaypointV2 waypointV22 = (WaypointV2)list0.get(v - 1);
                    if((waypointV22.isUsingWaypointAutoFlightSpeed()) && ((waypointV22.getAutoFlightSpeed() > 0.0f))) {
                        f = waypointV22.getAutoFlightSpeed();
                    }
                }
                Location3D location3D1 = location3D0 == null || !location3D0.isAvailable() ? null : location3D0;
                float f1 = f;
                Location3D location3D2 = null;
                int v1 = 0;
                int v2 = v;
                while(v2 < list0.size()) {
                    WaypointV2 waypointV23 = (WaypointV2)list0.get(v2);
                    Location3D location3D3 = new Location3D(waypointV23.getCoordinate().getLatitude(), waypointV23.getCoordinate().getLongitude(), ((float)waypointV23.getAltitude()));
                    if(location3D1 != null) {
                        v1 += WaypointUtils2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(location3D1, location3D3, f1);
                    }
                    if((waypointV23.isUsingWaypointAutoFlightSpeed()) && ((waypointV23.getAutoFlightSpeed() > 0.0f))) {
                        f1 = waypointV23.getAutoFlightSpeed();
                    }
                    ++v2;
                    location3D1 = location3D3;
                    location3D2 = location3D1;
                    list0 = list0;
                }
                List list1 = this.fxD;
                if(list1 != null) {
                    int v3 = 0;
                    for(Object object0: list1) {
                        WaypointV2Action waypointV2Action0 = (WaypointV2Action)object0;
                        if(v3 == 0) {
                            WaypointTrigger waypointTrigger0 = waypointV2Action0.getTrigger();
                            if(waypointTrigger0.getTriggerType() != ActionTriggerType.REACH_POINT || waypointTrigger0.getReachPointParam().getStartIndex() < v) {
                                continue;
                            }
                            v3 = 1;
                            continue;
                        }
                        v1 += this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2Action0.getTrigger(), waypointV2Action0.getActuator());
                    }
                }
                if(this.fxC.getFinishedAction() == MissionFinishedAction.GO_FIRST_WAYPOINT) {
                    WaypointV2 waypointV24 = (WaypointV2)list0.get(0);
                    return location3D2 == null ? v1 : v1 + WaypointUtils2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(location3D2, new Location3D(waypointV24.getCoordinate().getLatitude(), waypointV24.getCoordinate().getLongitude(), ((float)waypointV24.getAltitude())), this.fxC.getAutoFlightSpeed());
                }
                return v1;
            }
        }
        return 0;
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public WaypointException Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, LocationCoordinate3D locationCoordinate3D0, LocationCoordinate3D locationCoordinate3D1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public int bkB() {
        return this.fxC.getWaypointList().size();
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public float bkC() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public WaypointException bkD() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public Object bkE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean bkF() {
    }

    public WaypointV2Mission blI() {
    }

    public int blJ() {
    }

    public List getActions() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public long getMissionId() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public int getWaypointCount() {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean isGimbalElevationOptimizeEnabled() {
        return false;
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public int rA(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean ry(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.common.operator.IWaypointMission
    public boolean rz(int v) {
    }

    class com.dji.industry.pilot.missionflight.common.operator.WaypointMissionV2Impl.1 {
        static final int[] fxE;

        static {
        }
    }

}

