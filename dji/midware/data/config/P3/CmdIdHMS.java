package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataHMSFaultPush;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdHMS extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType ClearHistory;
        public static final enum CmdIdType FaultInject;
        public static final enum CmdIdType FaultPush;
        public static final enum CmdIdType GetHistory;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType SetMsgRegistration;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private static final CmdIdType[] kdr;

        static {
            CmdIdType.FaultPush = new CmdIdType("FaultPush", 0, 6, false, DataHMSFaultPush.class);
            CmdIdType.SetMsgRegistration = new CmdIdType("SetMsgRegistration", 1, 5);
            CmdIdType.FaultInject = new CmdIdType("FaultInject", 2, 4);
            CmdIdType.ClearHistory = new CmdIdType("ClearHistory", 3, 9);
            CmdIdType.GetHistory = new CmdIdType("GetHistory", 4, 10);
            CmdIdType.Other = new CmdIdType("Other", 5, 0xFF);
            CmdIdType.kdr = new CmdIdType[]{CmdIdType.FaultPush, CmdIdType.SetMsgRegistration, CmdIdType.FaultInject, CmdIdType.ClearHistory, CmdIdType.GetHistory, CmdIdType.Other};
        }

        private CmdIdType(String s, int v, int v1) {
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
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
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
            return (CmdIdType)Enum.valueOf(CmdIdType.class, s);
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

