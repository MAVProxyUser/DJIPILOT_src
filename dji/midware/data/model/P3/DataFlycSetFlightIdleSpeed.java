package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetFlightIdleSpeed extends DataBase implements DJIDataSyncListener {
    private static DataFlycSetFlightIdleSpeed kuJ;
    private float mSpeed;

    static {
    }

    public DataFlycSetFlightIdleSpeed dh(float f) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycSetFlightIdleSpeed getInstance() {
        DataFlycSetFlightIdleSpeed dataFlycSetFlightIdleSpeed0;
        Class class0 = DataFlycSetFlightIdleSpeed.class;
        synchronized(class0) {
            if(DataFlycSetFlightIdleSpeed.kuJ == null) {
                DataFlycSetFlightIdleSpeed.kuJ = new DataFlycSetFlightIdleSpeed();
            }
            dataFlycSetFlightIdleSpeed0 = DataFlycSetFlightIdleSpeed.kuJ;
        }
        return dataFlycSetFlightIdleSpeed0;
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

