package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataRcSetSlaveMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlMode extends Enum {
        public static final enum ControlMode Custom;
        public static final enum ControlMode Default;
        public static final enum ControlMode OTHER;
        private int data;
        private static final ControlMode[] kDF;

        static {
        }

        private ControlMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static ControlMode find(int v) {
        }

        public int value() {
        }

        public static ControlMode valueOf(String s) {
        }

        public static ControlMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ModeFunction extends Enum {
        public static final enum ModeFunction None;
        public static final enum ModeFunction OTHER;
        public static final enum ModeFunction Pitch;
        public static final enum ModeFunction Roll;
        public static final enum ModeFunction Yaw;
        private int data;
        private static final ModeFunction[] kDG;

        static {
            ModeFunction.None = new ModeFunction("None", 0, 0);
            ModeFunction.Pitch = new ModeFunction("Pitch", 1, 1);
            ModeFunction.Roll = new ModeFunction("Roll", 2, 2);
            ModeFunction.Yaw = new ModeFunction("Yaw", 3, 3);
            ModeFunction.OTHER = new ModeFunction("OTHER", 4, 100);
            ModeFunction.kDG = new ModeFunction[]{ModeFunction.None, ModeFunction.Pitch, ModeFunction.Roll, ModeFunction.Yaw, ModeFunction.OTHER};
        }

        private ModeFunction(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static ModeFunction find(int v) {
            ModeFunction dataRcSetSlaveMode$ModeFunction0 = ModeFunction.OTHER;
            for(int v1 = 0; v1 < ModeFunction.values().length; ++v1) {
                if(ModeFunction.values()[v1]._equals(v)) {
                    return ModeFunction.values()[v1];
                }
            }
            return dataRcSetSlaveMode$ModeFunction0;
        }

        public int value() {
        }

        public static ModeFunction valueOf(String s) {
            return (ModeFunction)Enum.valueOf(ModeFunction.class, s);
        }

        public static ModeFunction[] values() {
        }
    }

    public static class SlaveCustomModel {
        public int direction;
        public int kCM;

        public SlaveCustomModel() {
        }

        public SlaveCustomModel(int v, int v1) {
        }

        public SlaveCustomModel dwV() {
        }
    }

    private ArrayList arrayList;
    private ControlMode controlMode;
    private static DataRcSetSlaveMode kDE;

    static {
    }

    public DataRcSetSlaveMode Kkkkkkkkkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    public DataRcSetSlaveMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlMode dataRcSetSlaveMode$ControlMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetSlaveMode getInstance() {
        DataRcSetSlaveMode dataRcSetSlaveMode0;
        Class class0 = DataRcSetSlaveMode.class;
        synchronized(class0) {
            if(DataRcSetSlaveMode.kDE == null) {
                DataRcSetSlaveMode.kDE = new DataRcSetSlaveMode();
            }
            dataRcSetSlaveMode0 = DataRcSetSlaveMode.kDE;
        }
        return dataRcSetSlaveMode0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

