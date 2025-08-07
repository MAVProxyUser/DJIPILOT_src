package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetCapabilityRange extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamType extends Enum {
        private static final ParamType[] $VALUES;
        public static final enum ParamType EIRange;
        public static final enum ParamType LensInfo;
        public static final enum ParamType NativeEI;
        private int paramId;

        static {
        }

        private ParamType(String s, int v, int v1) {
        }

        static int access$000(ParamType dataCameraGetCapabilityRange$ParamType0) {
        }

        public static ParamType valueOf(String s) {
            return (ParamType)Enum.valueOf(ParamType.class, s);
        }

        public static ParamType[] values() {
        }
    }

    private int cmdSet;
    private int operation;
    private ParamType paramType;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCmdSet() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    public int[] getEIRange() {
    }

    public int getNativeEI() {
    }

    public int getOperation() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    private int getParamId() {
    }

    public boolean isSupportMechShutter() {
    }

    public boolean isSupportNDFilter() {
    }

    public DataCameraGetCapabilityRange setCmdSet(int v) {
    }

    public DataCameraGetCapabilityRange setOperation(int v) {
    }

    public DataCameraGetCapabilityRange setParamId(ParamType dataCameraGetCapabilityRange$ParamType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

