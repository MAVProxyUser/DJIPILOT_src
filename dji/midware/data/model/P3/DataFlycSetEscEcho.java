package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetEscEcho extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SetEchoCmd extends Enum {
        public static final enum SetEchoCmd CLOSE_ALL;
        public static final enum SetEchoCmd CLOSE_ONE;
        public static final enum SetEchoCmd OPEN_ALL;
        public static final enum SetEchoCmd OPEN_ONE;
        public static final enum SetEchoCmd OTHER;
        public static final enum SetEchoCmd REQUEST_SOME;
        private final int data;
        private static final SetEchoCmd[] kuC;

        static {
            SetEchoCmd.CLOSE_ALL = new SetEchoCmd("CLOSE_ALL", 0, 1);
            SetEchoCmd.OPEN_ALL = new SetEchoCmd("OPEN_ALL", 1, 2);
            SetEchoCmd.CLOSE_ONE = new SetEchoCmd("CLOSE_ONE", 2, 3);
            SetEchoCmd.OPEN_ONE = new SetEchoCmd("OPEN_ONE", 3, 4);
            SetEchoCmd.REQUEST_SOME = new SetEchoCmd("REQUEST_SOME", 4, 5);
            SetEchoCmd.OTHER = new SetEchoCmd("OTHER", 5, 100);
            SetEchoCmd.kuC = new SetEchoCmd[]{SetEchoCmd.CLOSE_ALL, SetEchoCmd.OPEN_ALL, SetEchoCmd.CLOSE_ONE, SetEchoCmd.OPEN_ONE, SetEchoCmd.REQUEST_SOME, SetEchoCmd.OTHER};
        }

        private SetEchoCmd(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static SetEchoCmd find(int v) {
        }

        public int value() {
        }

        public static SetEchoCmd valueOf(String s) {
        }

        public static SetEchoCmd[] values() {
            return (SetEchoCmd[])SetEchoCmd.kuC.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SetResult extends Enum {
        public static final enum SetResult FAIL_ERRORID;
        public static final enum SetResult FAIL_ILLEGALCMD;
        public static final enum SetResult FAIL_MOTORUP;
        public static final enum SetResult FAIL_NONSMART;
        public static final enum SetResult OTHER;
        public static final enum SetResult SUCCESS;
        private final int data;
        private static final SetResult[] kuD;

        static {
            SetResult.SUCCESS = new SetResult("SUCCESS", 0, 0);
            SetResult.FAIL_MOTORUP = new SetResult("FAIL_MOTORUP", 1, 1);
            SetResult.FAIL_NONSMART = new SetResult("FAIL_NONSMART", 2, 2);
            SetResult.FAIL_ILLEGALCMD = new SetResult("FAIL_ILLEGALCMD", 3, 3);
            SetResult.FAIL_ERRORID = new SetResult("FAIL_ERRORID", 4, 4);
            SetResult.OTHER = new SetResult("OTHER", 5, 100);
            SetResult.kuD = new SetResult[]{SetResult.SUCCESS, SetResult.FAIL_MOTORUP, SetResult.FAIL_NONSMART, SetResult.FAIL_ILLEGALCMD, SetResult.FAIL_ERRORID, SetResult.OTHER};
        }

        private SetResult(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SetResult find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static SetResult valueOf(String s) {
        }

        public static SetResult[] values() {
            return (SetResult[])SetResult.kuD.clone();
        }
    }

    private SetEchoCmd kuB;
    private int mIndex;

    public DataFlycSetEscEcho MD(int v) {
    }

    public DataFlycSetEscEcho Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SetEchoCmd dataFlycSetEscEcho$SetEchoCmd0) {
        this.kuB = dataFlycSetEscEcho$SetEchoCmd0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public SetResult dur() {
    }

    public boolean dus() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

