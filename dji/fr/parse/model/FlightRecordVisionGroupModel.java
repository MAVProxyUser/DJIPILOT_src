package dji.fr.parse.model;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataEyeGetPushAvoidanceParam;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance.SensorType;
import dji.midware.data.model.P3.DataFlycGetPushAvoidParam;
import java.util.HashMap;

public class FlightRecordVisionGroupModel extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VisionGroupDataType extends Enum {
        public static final enum VisionGroupDataType END;
        public static final enum VisionGroupDataType GUIDANCE_DETECT;
        public static final enum VisionGroupDataType MC_AVOID_STATUS;
        public static final enum VisionGroupDataType OTHER;
        public static final enum VisionGroupDataType RADAR_BACK;
        public static final enum VisionGroupDataType RADAR_BOTTOM;
        public static final enum VisionGroupDataType RADAR_FRONT;
        public static final enum VisionGroupDataType RADAR_LEFT;
        public static final enum VisionGroupDataType RADAR_RESERVE_1;
        public static final enum VisionGroupDataType RADAR_RESERVE_2;
        public static final enum VisionGroupDataType RADAR_RIGHT;
        public static final enum VisionGroupDataType RADAR_TOP;
        public static final enum VisionGroupDataType WARN_STATUS;
        private int data;
        private static final VisionGroupDataType[] jhX;

        static {
        }

        private VisionGroupDataType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static VisionGroupDataType find(int v) {
            VisionGroupDataType flightRecordVisionGroupModel$VisionGroupDataType0 = VisionGroupDataType.OTHER;
            for(int v1 = 0; v1 < VisionGroupDataType.values().length; ++v1) {
                if(VisionGroupDataType.values()[v1]._equals(v)) {
                    return VisionGroupDataType.values()[v1];
                }
            }
            return flightRecordVisionGroupModel$VisionGroupDataType0;
        }

        public byte value() {
            return (byte)this.data;
        }

        public static VisionGroupDataType valueOf(String s) {
            return (VisionGroupDataType)Enum.valueOf(VisionGroupDataType.class, s);
        }

        public static VisionGroupDataType[] values() {
            return (VisionGroupDataType[])VisionGroupDataType.jhX.clone();
        }
    }

    public static final SensorType[] jhO;
    public static HashMap jhP;
    public static DataFlycGetPushAvoidParam jhQ;
    public static DataEyeGetPushAvoidanceParam jhR;
    public static DataEyeGetPushException jhS;
    private HashMap jhT;
    private boolean jhU;
    private boolean jhV;
    private boolean jhW;

    static {
    }

    public FlightRecordVisionGroupModel(boolean z) {
        super(z);
        this.jhT = new HashMap(6);
        this.jhU = false;
        this.jhV = false;
        this.jhW = false;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBase dataBase0, DataBase dataBase1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SensorType dataEyeGetPushFrontAvoidance$SensorType0) {
    }

    private int cUp() {
    }

    private byte[] cUq() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

