package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataFlycUploadWayPointMsgByIndex.ACTION;
import dji.midware.data.model.P3.DataFlycUploadWayPointMsgByIndex.TURNMODE;
import java.util.ArrayList;

public class FlightRecordWPDownloadIndexModel extends DataBase {
    public FlightRecordWPDownloadIndexModel(boolean z) {
    }

    public int app() {
    }

    public ArrayList cUA() {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < 16; ++v) {
            arrayList0.add(ACTION.find(((Integer)this.get(v + 42, 1, Integer.class)).intValue()));
        }
        return arrayList0;
    }

    public ArrayList cUB() {
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < 16; ++v) {
            arrayList0.add(Integer.valueOf(((Short)this.get(v * 2 + 58, 2, Short.class)).shortValue()));
        }
        return arrayList0;
    }

    public float cUr() {
    }

    public short cUs() {
    }

    public short cUt() {
    }

    public TURNMODE cUu() {
    }

    public int cUv() {
    }

    public int cUw() {
    }

    public boolean cUx() {
    }

    public short cUy() {
    }

    public int cUz() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getAltitude() {
        return (float)(((Float)this.get(17, 4, Float.class)));
    }

    public int getIndex() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public int getRepeatNum() {
    }

    public boolean hasSpeed() {
    }
}

