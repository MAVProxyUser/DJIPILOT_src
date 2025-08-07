package dji.internal.mission.abstraction.intelligenthotpoint;

import dji.common.flightcontroller.flightassistant.IntelligentHotpointMissionMode;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointMission;
import dji.midware.data.model.P3.DataEyeGetPushPOIExecutionParams;
import dji.midware.data.model.P3.DataEyeGetPushPOITargetInformation;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import java.util.Calendar;
import java.util.Date;

public class IntelligentHotpointAbstractionCacheData {
    private RcModeChannel jCQ;
    private static final double jCZ;
    private Date jDb;
    private IntelligentHotpointMission jDp;
    private DataEyeGetPushPOIExecutionParams jDq;
    private DataEyeGetPushPOITargetInformation jDr;
    private boolean jDs;
    private IntelligentHotpointMissionMode missionMode;

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentHotpointMission intelligentHotpointMission0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPOIExecutionParams dataEyeGetPushPOIExecutionParams0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPOITargetInformation dataEyeGetPushPOITargetInformation0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentHotpointMissionMode intelligentHotpointMissionMode0) {
        this.missionMode = intelligentHotpointMissionMode0;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcModeChannel dataOsdGetPushCommon$RcModeChannel0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPOIExecutionParams dataEyeGetPushPOIExecutionParams0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushPOITargetInformation dataEyeGetPushPOITargetInformation0) {
    }

    protected RcModeChannel dcA() {
        return this.jCQ;
    }

    protected void dcK() {
        if(this.jDp != null) {
            this.jDb = Calendar.getInstance().getTime();
        }
    }

    protected boolean dcL() {
        if(this.jDp == null) {
            return false;
        }
        Date date0 = this.jDb;
        return date0 == null ? false : ((double)Math.abs(date0.getTime() - System.currentTimeMillis())) < 5000.0;
    }

    protected boolean dcQ() {
    }

    protected DataEyeGetPushPOIExecutionParams dcR() {
    }

    public DataEyeGetPushPOITargetInformation dcS() {
    }

    protected boolean dcz() {
        return this.jDq != null;
    }

    protected IntelligentHotpointMissionMode getMissionMode() {
    }

    protected boolean isPoi2Enabled() {
    }

    protected void qb(boolean z) {
    }

    protected void reset() {
        this.jDp = null;
        this.jDb = null;
        this.jDq = null;
        this.jDr = null;
        this.jDs = false;
        this.missionMode = null;
        this.jCQ = null;
    }
}

