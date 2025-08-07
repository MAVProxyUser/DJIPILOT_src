package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOsdOsmoPushCalibration extends DataBase {
    private static DataOsdOsmoPushCalibration kzl;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dvL() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int dvM() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public static DataOsdOsmoPushCalibration getInstance() {
    }
}

