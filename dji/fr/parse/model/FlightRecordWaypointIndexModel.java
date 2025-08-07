package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataFlycUploadWayPointMsgByIndex.TURNMODE;
import java.util.ArrayList;

public class FlightRecordWaypointIndexModel extends DataBase {
    public FlightRecordWaypointIndexModel(boolean z) {
        super(z);
    }

    public double cUG() {
    }

    public int cUH() {
        return (int)(((Integer)this.get(0x1F, 2, Integer.class)));
    }

    public boolean cUI() {
        return ((int)(((Integer)this.get(38, 1, Integer.class)))) == 1;
    }

    public short cUJ() {
    }

    public int cUK() {
    }

    public ArrayList cUL() {
    }

    public ArrayList cUM() {
    }

    public float cUr() {
    }

    public short cUs() {
        return (short)(((Short)this.get(25, 2, Short.class)));
    }

    public short cUt() {
    }

    public TURNMODE cUu() {
    }

    public int cUv() {
    }

    public int cUw() {
    }

    public int cUz() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getAltitude() {
    }

    public int getIndex() {
    }

    public double getLatitude() {
    }

    public boolean hasSpeed() {
    }
}

