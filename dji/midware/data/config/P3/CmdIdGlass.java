package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataGlassPushParam;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdGlass extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType Other;
        public static final enum CmdIdType ParamPush;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private boolean isNeedCcode;
        private static CmdIdType[] kdp;
        private static final CmdIdType[] kdq;

        static {
            CmdIdType.ParamPush = new CmdIdType("ParamPush", 0, 5, false, true, DataGlassPushParam.class);
            CmdIdType.Other = new CmdIdType("Other", 1, 0x1FF);
            CmdIdType.kdq = new CmdIdType[]{CmdIdType.ParamPush, CmdIdType.Other};
            CmdIdType.kdp = CmdIdType.values();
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
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
            CmdIdType cmdIdGlass$CmdIdType0 = CmdIdType.Other;
            for(int v1 = 0; true; ++v1) {
                CmdIdType[] arr_cmdIdGlass$CmdIdType = CmdIdType.kdp;
                if(v1 >= arr_cmdIdGlass$CmdIdType.length) {
                    return cmdIdGlass$CmdIdType0;
                }
                if(arr_cmdIdGlass$CmdIdType[v1]._equals(v)) {
                    return CmdIdType.kdp[v1];
                }
            }
            return cmdIdGlass$CmdIdType0;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
            return this.isMix;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
            return this.isNeedCcode;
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

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

