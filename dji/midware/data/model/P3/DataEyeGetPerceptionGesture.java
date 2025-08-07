package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeGetPerceptionGesture extends DataBase implements DJIDataSyncListener {
    static class SingletonHolder {
        private static final DataEyeGetPerceptionGesture INSTANCE;

        static {
            SingletonHolder.INSTANCE = new DataEyeGetPerceptionGesture();
        }

        static DataEyeGetPerceptionGesture access$000() {
        }
    }

    private CommandType command;
    private int value;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPerceptionGesture getInstance() {
        return SingletonHolder.access$000();
    }

    public int getType() {
    }

    public int getValue() {
    }

    public DataEyeGetPerceptionGesture setCommand(CommandType dataEyeSetPerceptionGesture$CommandType0) {
    }

    public DataEyeGetPerceptionGesture setValue(int v) {
        this.value = v;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

