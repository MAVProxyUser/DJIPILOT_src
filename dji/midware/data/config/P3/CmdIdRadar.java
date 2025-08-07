package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdRadar extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType ObstacleAvoidanceInfo;
        public static final enum CmdIdType Other;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private static final CmdIdType[] kdG;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
            super(s, v);
            this.isBlock = true;
            this.isMix = false;
            this.data = v1;
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
            super(s, v);
            this.isBlock = true;
            this.isMix = false;
            this.data = v1;
            this.isBlock = z;
            this.cls = class0;
            this.dataBase = DataUtil.getDataBaseInstRefl(class0);
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
            return this.dataBase;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
            return this.cls;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
            return this.isBlock;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
            return this.data;
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

