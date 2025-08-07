package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdNarrowBand extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType BaseInfoConfig;
        public static final enum CmdIdType ExchangeMode;
        public static final enum CmdIdType GetPushDeviceList;
        public static final enum CmdIdType GetPushStateInfo;
        public static final enum CmdIdType Other;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private boolean isNeedCcode;
        private static CmdIdType[] kdu;
        private static final CmdIdType[] kdv;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
            super(s, v);
            this.isBlock = true;
            this.isNeedCcode = true;
            this.isMix = false;
            this.data = v1;
            this.isNeedCcode = z;
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
            super(s, v);
            this.isBlock = true;
            this.isNeedCcode = true;
            this.isMix = false;
            this.data = v1;
            this.isBlock = z;
            this.cls = class0;
            this.dataBase = DataUtil.getDataBaseInstRefl(class0);
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
            return this.dataBase;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

