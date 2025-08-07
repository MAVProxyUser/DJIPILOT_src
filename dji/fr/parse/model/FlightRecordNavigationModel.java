package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;

public class FlightRecordNavigationModel extends DataBase {
    private volatile boolean jhl;
    private byte jhm;
    private FlightRecordNavigationTrackModel jhn;

    public FlightRecordNavigationModel(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        this.jhm = (byte)(((int)(((Integer)this.get(0, 1, Integer.class)))));
        if(2 == this.jhm) {
            if(this.jhn == null) {
                this.jhn = new FlightRecordNavigationTrackModel(false);
            }
            this.jhn.setRecData(arr_b);
        }
    }
}

