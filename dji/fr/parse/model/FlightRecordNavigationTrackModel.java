package dji.fr.parse.model;

import dji.common.flightcontroller.DJIVisionTrackMode;
import dji.midware.data.manager.P3.DataBase;

public class FlightRecordNavigationTrackModel extends DataBase {
    public DJIVisionTrackMode jec;
    public boolean jed;
    public float jee;
    public float jef;

    public FlightRecordNavigationTrackModel(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        boolean z = true;
        this.jec = DJIVisionTrackMode.find(((Integer)this.get(1, 1, Integer.class)).intValue());
        if(((int)(((Integer)this.get(2, 1, Integer.class)))) == 0) {
            z = false;
        }
        this.jed = z;
        this.jee = (float)(((Float)this.get(3, 4, Float.class)));
        this.jef = (float)(((Float)this.get(7, 4, Float.class)));
    }
}

