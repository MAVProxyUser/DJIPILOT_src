package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalActionGimbalAdjust extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubId extends Enum {
        public static final enum SubId BALANCE_CHECK;
        public static final enum SubId CONCENTRICITY_CHECK;
        public static final enum SubId OTHER;
        private final int dataLength;
        private final int id;
        private static final SubId[] kwl;
        private TypeId typeId;

        static {
        }

        private SubId(String s, int v, int v1, int v2, TypeId dataFlycGetParamInfo$TypeId0) {
            super(s, v);
            this.id = v1;
            this.dataLength = v2;
            this.typeId = dataFlycGetParamInfo$TypeId0;
        }

        static TypeId Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId dataGimbalActionGimbalAdjust$SubId0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId dataGimbalActionGimbalAdjust$SubId0) {
            return dataGimbalActionGimbalAdjust$SubId0.dataLength;
        }

        public boolean equals(int v) {
        }

        public static SubId find(int v) {
        }

        public int getDataLength() {
        }

        public TypeId getTypeId() {
        }

        public int value() {
        }

        public static SubId valueOf(String s) {
        }

        public static SubId[] values() {
        }
    }

    public static final int kwg;
    public static final int kwh;
    public static final int kwi;
    public static final int kwj;
    private SubId kwk;
    private Number value;

    public DataGimbalActionGimbalAdjust Wwwwwwww(Number number0) {
    }

    public DataGimbalActionGimbalAdjust Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId dataGimbalActionGimbalAdjust$SubId0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

