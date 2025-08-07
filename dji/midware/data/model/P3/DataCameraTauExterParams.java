package dji.midware.data.model.P3;

import java.util.ArrayList;

public class DataCameraTauExterParams extends DataCameraTauParamer {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExterParamId extends Enum {
        public static final enum ExterParamId ATMOSPHERE_TEMP;
        public static final enum ExterParamId ATMOSPHERE_TRANSMISSION;
        public static final enum ExterParamId BACKGROUND_TEMP;
        public static final enum ExterParamId DEFAULT;
        public static final enum ExterParamId OTHER;
        public static final enum ExterParamId TARGET_EMISSIVITY;
        public static final enum ExterParamId WINDOW_REFLECTED_TEMP;
        public static final enum ExterParamId WINDOW_REFLECTION;
        public static final enum ExterParamId WINDOW_TEMP;
        public static final enum ExterParamId WINDOW_TRANSMISSION;
        private final int _value;
        private static final ExterParamId[] koa;

        static {
        }

        private ExterParamId(String s, int v, int v1) {
            super(s, v);
            this._value = v1;
        }

        private boolean _equals(int v) {
        }

        public static ExterParamId find(int v) {
        }

        public int value() {
        }

        public static ExterParamId valueOf(String s) {
        }

        public static ExterParamId[] values() {
        }
    }

    static final class ExterParamInfo {
        private ExterParamId kob;
        private short koc;

        private ExterParamInfo(ExterParamId dataCameraTauExterParams$ExterParamId0, short v) {
            this.kob = ExterParamId.DEFAULT;
            this.koc = 0;
            this.kob = dataCameraTauExterParams$ExterParamId0;
            this.koc = v;
        }

        ExterParamInfo(ExterParamId dataCameraTauExterParams$ExterParamId0, short v, dji.midware.data.model.P3.DataCameraTauExterParams.1 dataCameraTauExterParams$10) {
            this(dataCameraTauExterParams$ExterParamId0, v);
        }

        static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExterParamInfo dataCameraTauExterParams$ExterParamInfo0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExterParamInfo dataCameraTauExterParams$ExterParamInfo0) {
        }

        private int dqT() {
        }

        private byte[] toBytes() {
        }
    }

    private final ArrayList knZ;
    private int mDataLength;

    public DataCameraTauExterParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExterParamId dataCameraTauExterParams$ExterParamId0, short v) {
        ExterParamInfo dataCameraTauExterParams$ExterParamInfo0 = new ExterParamInfo(dataCameraTauExterParams$ExterParamId0, v, null);
        this.mDataLength += ExterParamInfo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraTauExterParams$ExterParamInfo0);
        this.knZ.add(dataCameraTauExterParams$ExterParamInfo0);
        return this;
    }

    @Override  // dji.midware.data.model.P3.DataCameraTauParamer
    public void doPack() {
        this.kom = new byte[this.mDataLength];
        int v = this.knZ.size();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            ExterParamInfo dataCameraTauExterParams$ExterParamInfo0 = (ExterParamInfo)this.knZ.get(v1);
            int v3 = ExterParamInfo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraTauExterParams$ExterParamInfo0);
            System.arraycopy(ExterParamInfo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraTauExterParams$ExterParamInfo0), 0, this.kom, v2, v3);
            v2 += v3;
        }
        super.doPack();
    }

    class dji.midware.data.model.P3.DataCameraTauExterParams.1 {
    }

}

