package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetActiveResult extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIActivationState extends Enum {
        public static final enum DJIActivationState FailedForNet;
        public static final enum DJIActivationState InvalidId;
        public static final enum DJIActivationState NoNetwork;
        public static final enum DJIActivationState OTHER;
        public static final enum DJIActivationState Success;
        private int data;
        private static final DJIActivationState[] kuy;

        static {
        }

        private DJIActivationState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIActivationState find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static DJIActivationState valueOf(String s) {
        }

        public static DJIActivationState[] values() {
        }
    }

    private static DataFlycSetActiveResult kut;
    private DJIActivationState kuu;
    private int kuv;
    private int kuw;
    private String kux;

    static {
    }

    public DataFlycSetActiveResult MB(int v) {
        this.kuv = v;
        return this;
    }

    public DataFlycSetActiveResult MC(int v) {
    }

    public DataFlycSetActiveResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActivationState dataFlycSetActiveResult$DJIActivationState0) {
        this.kuu = dataFlycSetActiveResult$DJIActivationState0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycSetActiveResult getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataFlycSetActiveResult xZ(String s) {
    }
}

