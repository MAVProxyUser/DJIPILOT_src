package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushWayPointMissionCurrentEvent extends DataBase {
    private static DataFlycGetPushWayPointMissionCurrentEvent instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getEventType() {
    }

    public int getFinishIncidentIsRepeat() {
    }

    public int getFinishIncidentResrved() {
        return (int)(((Integer)this.get(2, 2, Integer.class)));
    }

    public static DataFlycGetPushWayPointMissionCurrentEvent getInstance() {
    }

    public int getReachIncidentCurrentStatus() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public int getReachIncidentReserved() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public int getReachIncidentWayPointIndex() {
    }

    public int getUploadIncidentEstimatedTime() {
    }

    public int getUploadIncidentIsValid() {
    }

    public int getUploadIncidentReserved() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

