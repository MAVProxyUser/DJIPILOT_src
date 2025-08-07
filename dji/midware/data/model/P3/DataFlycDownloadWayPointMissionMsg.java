package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycDownloadWayPointMissionMsg extends DataBase implements DJIDataSyncListener {
    private static int VALID_REQUIRE_ID_LENGTH;
    private static DataFlycDownloadWayPointMissionMsg instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public ACTION_ON_RC_LOST getActionOnRCLost() {
    }

    public byte[] getBodyData() {
    }

    public float getCmdSpeed() {
    }

    public FINISH_ACTION getFinishAction() {
    }

    public GIMBAL_PITCH_MODE getGimbalPitchMode() {
        return GIMBAL_PITCH_MODE.find(((Integer)this.get(15, 1, Integer.class)).intValue());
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

    public static DataFlycDownloadWayPointMissionMsg getInstance() {
    }

    public int getMissionID() {
    }

    public int getRepeatNum() {
    }

    public int getResult() {
    }

    public TRACE_MODE getTraceMode() {
        return TRACE_MODE.find(((Integer)this.get(13, 1, Integer.class)).intValue());
    }

    public int getWayPointCount() {
    }

    public YAW_MODE getYawMode() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

