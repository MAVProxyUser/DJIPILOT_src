package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.ArrayList;

public class DataADSBGetPushAvoidanceAction extends DataBase {
    static class SingletonHolder {
        private static final DataADSBGetPushAvoidanceAction instance;

        static {
        }

        static DataADSBGetPushAvoidanceAction access$000() {
        }
    }

    private static final int dimension;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getActionCountDown() {
    }

    public int getActionMode() {
    }

    public ArrayList getEscapeVelocity() {
    }

    public static DataADSBGetPushAvoidanceAction getInstance() {
    }

    public boolean isConnectAdsb() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) == 1;
    }
}

