package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataRcSetControlMode extends DataBase implements DJIDataSyncListener {
    public static class ChannelCustomModel {
        public int direction;
        public int kCM;

        public ChannelCustomModel() {
        }

        public ChannelCustomModel(int v, int v1) {
        }

        public ChannelCustomModel dwN() {
            return new ChannelCustomModel(this.direction, this.kCM);
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ChannelType extends Enum {
        public static final enum ChannelType A;
        public static final enum ChannelType E;
        public static final enum ChannelType None;
        public static final enum ChannelType OTHER;
        public static final enum ChannelType R;
        public static final enum ChannelType T;
        private int data;
        private static final ChannelType[] kCN;

        static {
        }

        private ChannelType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ChannelType find(int v) {
            ChannelType dataRcSetControlMode$ChannelType0 = ChannelType.OTHER;
            for(int v1 = 0; v1 < ChannelType.values().length; ++v1) {
                if(ChannelType.values()[v1]._equals(v)) {
                    return ChannelType.values()[v1];
                }
            }
            return dataRcSetControlMode$ChannelType0;
        }

        public int value() {
            return this.data;
        }

        public static ChannelType valueOf(String s) {
            return (ChannelType)Enum.valueOf(ChannelType.class, s);
        }

        public static ChannelType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlMode extends Enum {
        public static final enum ControlMode America;
        public static final enum ControlMode China;
        public static final enum ControlMode Custom;
        public static final enum ControlMode Japan;
        public static final enum ControlMode OTHER;
        private int data;
        private static final ControlMode[] kCO;

        static {
        }

        private ControlMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static ControlMode find(int v) {
            ControlMode dataRcSetControlMode$ControlMode0 = ControlMode.OTHER;
            for(int v1 = 0; v1 < ControlMode.values().length; ++v1) {
                if(ControlMode.values()[v1]._equals(v)) {
                    return ControlMode.values()[v1];
                }
            }
            return dataRcSetControlMode$ControlMode0;
        }

        public int value() {
        }

        public static ControlMode valueOf(String s) {
        }

        public static ControlMode[] values() {
        }
    }

    private ArrayList arrayList;
    private ControlMode controlMode;
    private static DataRcSetControlMode kCL;
    private DeviceType mReceiverType;

    static {
    }

    public DataRcSetControlMode(boolean z) {
    }

    public DataRcSetControlMode Kkkkkkkkkkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    public DataRcSetControlMode Wwwwwwwwwww(DeviceType deviceType0) {
    }

    public DataRcSetControlMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlMode dataRcSetControlMode$ControlMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public void dwL() {
    }

    public int dwM() {
    }

    public ControlMode getControlType() {
    }

    public static DataRcSetControlMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

