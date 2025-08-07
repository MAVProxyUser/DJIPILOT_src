package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.ACTION_ON_RC_LOST;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.FINISH_ACTION;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.GIMBAL_PITCH_MODE;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.TRACE_MODE;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.YAW_MODE;

public class FlightRecordWPDownloadSummaryModel extends DataBase {
    public FlightRecordWPDownloadSummaryModel(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public ACTION_ON_RC_LOST getActionOnRCLost() {
    }

    public float getCmdSpeed() {
        return (float)(((Float)this.get(1, 4, Float.class)));
    }

    public FINISH_ACTION getFinishAction() {
        return FINISH_ACTION.find(((Integer)this.get(9, 1, Integer.class)).intValue());
    }

    public GIMBAL_PITCH_MODE getGimbalPitchMode() {
    }

    public int getGotoFirstFlag() {
    }

    public float getHPHeight() {
    }

    public double getHPLat() {
    }

    public double getHPLng() {
    }

    public float getIdleSpeed() {
    }

    public int getRepeatNum() {
    }

    public TRACE_MODE getTraceMode() {
        return TRACE_MODE.find(((Integer)this.get(12, 1, Integer.class)).intValue());
    }

    public int getWayPointCount() {
    }

    public YAW_MODE getYawMode() {
    }
}

