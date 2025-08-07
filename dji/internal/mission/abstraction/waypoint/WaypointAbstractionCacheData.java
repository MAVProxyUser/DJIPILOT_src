package dji.internal.mission.abstraction.waypoint;

import dji.common.mission.waypoint.WaypointExecutionProgress;
import dji.common.mission.waypoint.WaypointMission.Builder;
import dji.common.mission.waypoint.WaypointUploadProgress;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import java.util.Date;

public class WaypointAbstractionCacheData {
    public RcModeChannel jCQ;
    public FLYC_STATE jCR;
    public DataFlycGetPushWayPointMissionInfo jCT;
    private static final double jCZ;
    public Date jDb;
    public Boolean jEa;
    public Boolean jEb;
    public Boolean jEc;
    public Boolean jEd;
    public Integer jEe;
    public WaypointUploadProgress jEf;
    public Integer jEg;
    public Integer jEh;
    public Builder jEi;
    public WaypointExecutionProgress jEj;
    public Integer jEk;
    public Integer jEl;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder waypointMission$Builder0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    public void dcK() {
    }

    public boolean dcL() {
    }

    public void ddr() {
    }

    public boolean dds() {
    }

    public void reset() {
        this.jCQ = null;
        this.jCR = null;
        this.jEa = null;
        this.jEb = null;
        this.jEc = null;
        this.jEd = null;
        this.jEe = null;
        this.jEf = null;
        this.jEg = null;
        this.jEh = null;
        this.jDb = null;
        this.jCT = new DataFlycGetPushWayPointMissionInfo();
    }
}

