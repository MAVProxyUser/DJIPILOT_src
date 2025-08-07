package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetPerceptionGesture extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CommandType extends Enum {
        public static final enum CommandType CODEC_ENABLED;
        public static final enum CommandType FLASH_LIGHT;
        public static final enum CommandType LOG_ENABLED;
        public static final enum CommandType PERCEPTION_GESTURE;
        public static final enum CommandType SINGLE_VISION_SENSOR;
        public static final enum CommandType UNKNOWN;
        private Class classType;
        private static final CommandType[] krF;
        private int length;
        private int type;

        static {
            CommandType.PERCEPTION_GESTURE = new CommandType("PERCEPTION_GESTURE", 0, 0, 1);
            CommandType.CODEC_ENABLED = new CommandType("CODEC_ENABLED", 1, 1, 1);
            CommandType.LOG_ENABLED = new CommandType("LOG_ENABLED", 2, 2, 1);
            CommandType.FLASH_LIGHT = new CommandType("FLASH_LIGHT", 3, 3, 1);
            CommandType.SINGLE_VISION_SENSOR = new CommandType("SINGLE_VISION_SENSOR", 4, 4, 1);
            CommandType.UNKNOWN = new CommandType("UNKNOWN", 5, 0xFF, 1);
            CommandType.krF = new CommandType[]{CommandType.PERCEPTION_GESTURE, CommandType.CODEC_ENABLED, CommandType.LOG_ENABLED, CommandType.FLASH_LIGHT, CommandType.SINGLE_VISION_SENSOR, CommandType.UNKNOWN};
        }

        private CommandType(String s, int v, int v1, int v2) {
        }

        public int getLength() {
        }

        public int getType() {
        }

        public static CommandType valueOf(String s) {
        }

        public static CommandType[] values() {
        }
    }

    private CommandType command;
    private static DataEyeSetPerceptionGesture krC;
    private byte[] krD;
    private int value;

    static {
    }

    public DataEyeSetPerceptionGesture LY(int v) {
    }

    public DataEyeSetPerceptionGesture Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommandType dataEyeSetPerceptionGesture$CommandType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[3];
        this._sendData[0] = (byte)this.command.getType();
        this._sendData[1] = (byte)this.command.getLength();
        switch(dji.midware.data.model.P3.DataEyeSetPerceptionGesture.1.krE[this.command.ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                this._sendData[2] = (byte)this.value;
                return;
            }
            default: {
                return;
            }
        }
    }

    public static DataEyeSetPerceptionGesture getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.P3.DataEyeSetPerceptionGesture.1 {
        static final int[] krE;

        static {
        }
    }

}

