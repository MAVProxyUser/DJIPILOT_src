package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;

public class FlightRecordGSMissionEventModel extends DataBase {
    private int iEI;
    private int jgp;
    private int jgq;
    private int jgr;
    private int jgs;
    private int jgt;
    private int jgu;
    private int jgv;
    private int jgw;

    public FlightRecordGSMissionEventModel(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getEventType() {
    }

    public int getFinishIncidentIsRepeat() {
    }

    public int getFinishIncidentResrved() {
    }

    public int getReachIncidentCurrentStatus() {
    }

    public int getReachIncidentReserved() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public int getReachIncidentWayPointIndex() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public int getUploadIncidentEstimatedTime() {
    }

    public int getUploadIncidentIsValid() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public int getUploadIncidentReserved() {
        return (int)(((Integer)this.get(4, 2, Integer.class)));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        this.iEI = this.getEventType();
        this.jgp = this.getUploadIncidentIsValid();
        this.jgq = this.getUploadIncidentEstimatedTime();
        this.jgr = this.getUploadIncidentReserved();
        this.jgs = this.getFinishIncidentIsRepeat();
        this.jgt = this.getFinishIncidentResrved();
        this.jgu = this.getReachIncidentWayPointIndex();
        this.jgv = this.getReachIncidentCurrentStatus();
        this.jgw = this.getReachIncidentReserved();
    }
}

