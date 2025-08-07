package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushFaultInject extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class INJECT_STATUS extends Enum {
        private static final INJECT_STATUS[] $VALUES;
        public static final enum INJECT_STATUS FIT_AUTO_STOP_FOR_SAFE;
        public static final enum INJECT_STATUS FIT_CLOSE_SUCCESS;
        public static final enum INJECT_STATUS FIT_DENY_FOR_DISCONNECT;
        public static final enum INJECT_STATUS FIT_DENY_FOR_FAULT;
        public static final enum INJECT_STATUS FIT_DENY_FOR_FUNC_CLOSED;
        public static final enum INJECT_STATUS FIT_DENY_FOR_UNOPEN;
        public static final enum INJECT_STATUS FIT_DENY_FOR_UNSAFE;
        public static final enum INJECT_STATUS FIT_FDI_DETECT_FAILED;
        public static final enum INJECT_STATUS FIT_FDI_DETECT_SUCCESS;
        public static final enum INJECT_STATUS FIT_INJECT_FAILED;
        public static final enum INJECT_STATUS FIT_INJECT_SUCCESS;
        public static final enum INJECT_STATUS FIT_INVALID_SYSTEM_ID;
        public static final enum INJECT_STATUS FIT_MODULE_CANNOT_FOUND;
        public static final enum INJECT_STATUS FIT_MSG_LEN_ERR;
        public static final enum INJECT_STATUS FIT_OPEN_FAILED;
        public static final enum INJECT_STATUS FIT_OPEN_SUCCESS;
        public static final enum INJECT_STATUS FIT_ROUTE_FAILED;
        public static final enum INJECT_STATUS FIT_TIME_PARA_INVALID;
        public static final enum INJECT_STATUS FIT_UNKNOWN_CMD_ID;
        public static final enum INJECT_STATUS FIT_UNKNOWN_FAULT_TYPE;
        public static final enum INJECT_STATUS FIT_UNKNOWN_MODULE_TYPE;
        public static final enum INJECT_STATUS FIT_UNSUPPORT_NOW;
        public static final enum INJECT_STATUS FIT_VERSION_UNMATCH;
        private int data;

        static {
        }

        private INJECT_STATUS(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static INJECT_STATUS find(int v) {
        }

        public int value() {
        }

        public static INJECT_STATUS valueOf(String s) {
        }

        public static INJECT_STATUS[] values() {
        }
    }

    private static DataFlycGetPushFaultInject instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycGetPushFaultInject getInstance() {
    }

    public INJECT_STATUS getStatus() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

