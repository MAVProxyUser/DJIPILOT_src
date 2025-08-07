package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.ACTION_ON_RC_LOST;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.FINISH_ACTION;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.GIMBAL_PITCH_MODE;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.GOTO_FIRST_POINT_ACTION;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.TRACE_MODE;
import dji.midware.data.model.P3.DataFlycUploadWayPointMissionMsg.YAW_MODE;

public class FlightRecordWPUploadSummaryModel extends DataBase {
    private float cmdSpeed;
    private float idleSpeed;
    private int jhY;
    private int jhZ;
    private int jia;
    private int jib;
    private int jic;
    private int jid;
    private int jie;
    private double jif;
    private double jig;
    private float jih;
    private int jii;

    public FlightRecordWPUploadSummaryModel(boolean z) {
    }

    public TRACE_MODE cUC() {
    }

    public GIMBAL_PITCH_MODE cUD() {
        return GIMBAL_PITCH_MODE.find(((Integer)this.get(14, 1, Integer.class)).intValue());
    }

    public float cUE() {
    }

    public GOTO_FIRST_POINT_ACTION cUF() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public ACTION_ON_RC_LOST getActionOnRCLost() {
    }

    public float getCmdSpeed() {
    }

    public FINISH_ACTION getFinishAction() {
    }

    public double getHPLat() {
    }

    public double getHPLng() {
    }

    public float getIdleSpeed() {
    }

    public int getRepeatNum() {
    }

    public int getWayPointCount() {
    }

    public YAW_MODE getYawMode() {
        return YAW_MODE.find(((Integer)this.get(11, 1, Integer.class)).intValue());
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        this.jhY = this.getWayPointCount();
        this.cmdSpeed = this.getCmdSpeed();
        this.idleSpeed = this.getIdleSpeed();
        this.jhZ = (int)(((Integer)this.get(9, 1, Integer.class)));
        this.jia = this.getRepeatNum();
        this.jib = (int)(((Integer)this.get(11, 1, Integer.class)));
        this.jic = (int)(((Integer)this.get(12, 1, Integer.class)));
        this.jid = (int)(((Integer)this.get(13, 1, Integer.class)));
        this.jie = (int)(((Integer)this.get(14, 1, Integer.class)));
        this.jif = this.getHPLat();
        this.jig = this.getHPLng();
        this.jih = this.cUE();
        this.jii = (int)(((Integer)this.get(35, 1, Integer.class)));
    }
}

