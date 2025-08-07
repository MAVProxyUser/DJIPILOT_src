package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataRcGetControlMode extends DataBase implements DJIDataSyncListener {
    private ArrayList arrayList;
    private ControlMode controlMode;
    private static DataRcGetControlMode instance;
    private DeviceType mReceiverType;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public ArrayList getChannels() {
    }

    public ControlMode getControlType() {
    }

    public static DataRcGetControlMode getInstance() {
        DataRcGetControlMode dataRcGetControlMode0;
        Class class0 = DataRcGetControlMode.class;
        synchronized(class0) {
            if(DataRcGetControlMode.instance == null) {
                DataRcGetControlMode.instance = new DataRcGetControlMode();
            }
            dataRcGetControlMode0 = DataRcGetControlMode.instance;
        }
        return dataRcGetControlMode0;
    }

    public DataRcGetControlMode setReceiverType(DeviceType deviceType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

