package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;
import java.util.Arrays;

public class DataSDKAgentPushUploadFile extends DataBase implements DJIDataAsync2Listener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AppResponse extends Enum {
        public static final enum AppResponse NOT_SUPPORT;
        public static final enum AppResponse OTHER;
        public static final enum AppResponse OUT_OF_DATE;
        public static final enum AppResponse SUCCESS;
        public static final enum AppResponse UNDEFINE;
        private int data;
        private static final AppResponse[] kEd;

        static {
        }

        private AppResponse(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static AppResponse find(int v) {
        }

        public int value() {
        }

        public static AppResponse valueOf(String s) {
        }

        public static AppResponse[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OpCode extends Enum {
        public static final enum OpCode ACCEPT_FILE;
        public static final enum OpCode OTHER;
        public static final enum OpCode TRANSFER_FILE;
        public static final enum OpCode VERIFY_FILE;
        private int data;
        private static final OpCode[] kEe;

        static {
        }

        private OpCode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static OpCode find(int v) {
        }

        public int value() {
        }

        public static OpCode valueOf(String s) {
            return (OpCode)Enum.valueOf(OpCode.class, s);
        }

        public static OpCode[] values() {
        }
    }

    private static DataSDKAgentPushUploadFile kEc;
    private int senderID;
    private int seq;

    static {
    }

    public byte[] Pz(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppResponse dataSDKAgentPushUploadFile$AppResponse0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppResponse dataSDKAgentPushUploadFile$AppResponse0, byte[] arr_b, int v, int v1) {
        this._sendData = new byte[5];
        this._sendData[0] = (byte)dataSDKAgentPushUploadFile$AppResponse0.value();
        System.arraycopy(arr_b, 0, this._sendData, 1, 4);
        this.seq = v;
        this.senderID = v1;
        this.start();
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public OpCode dxf() {
    }

    public byte[] dxg() {
    }

    public byte[] dxh() {
    }

    public int dxi() {
    }

    public byte[] dxj() {
    }

    public byte[] dxk() {
        return Arrays.copyOfRange(this._recData, 1, 5);
    }

    public int dxl() {
    }

    public static DataSDKAgentPushUploadFile getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

