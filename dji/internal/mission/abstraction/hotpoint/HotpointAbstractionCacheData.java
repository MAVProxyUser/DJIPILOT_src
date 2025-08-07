package dji.internal.mission.abstraction.hotpoint;

import dji.common.mission.hotpoint.HotpointMission;
import dji.midware.data.model.P3.DataFlycGetPushWayPointMissionInfo;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import java.util.Date;

public class HotpointAbstractionCacheData {
    private RcModeChannel jCQ;
    private FLYC_STATE jCR;
    private Boolean jCS;
    private DataFlycGetPushWayPointMissionInfo jCT;
    private static final double jCZ;
    private HotpointMission jDa;
    private Date jDb;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HotpointMission hotpointMission0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcModeChannel dataOsdGetPushCommon$RcModeChannel0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushWayPointMissionInfo dataFlycGetPushWayPointMissionInfo0) {
    }

    public RcModeChannel dcA() {
    }

    public FLYC_STATE dcB() {
    }

    public Boolean dcC() {
        return this.jCS;
    }

    public DataFlycGetPushWayPointMissionInfo dcD() {
        return this.jCT;
    }

    public void dcK() {
    }

    public boolean dcL() {
        if(this.jDa == null) {
            return false;
        }
        Date date0 = this.jDb;
        return date0 == null ? false : ((double)Math.abs(date0.getTime() - System.currentTimeMillis())) < 5000.0;
    }

    public boolean dcz() {
    }

    public void qa(boolean z) {
    }

    public void reset() {
    }
}

