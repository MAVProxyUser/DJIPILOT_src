package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;

public abstract class DataSpecialControl extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlyCtrlCmd extends Enum {
        private static final FlyCtrlCmd[] $VALUES;
        public static final enum FlyCtrlCmd INIT;
        public static final enum FlyCtrlCmd LAND;
        public static final enum FlyCtrlCmd OTHER;
        public static final enum FlyCtrlCmd TAKEOFF;
        private final int data;

        static {
            FlyCtrlCmd.INIT = new FlyCtrlCmd("INIT", 0, 1);
            FlyCtrlCmd.TAKEOFF = new FlyCtrlCmd("TAKEOFF", 1, 2);
            FlyCtrlCmd.LAND = new FlyCtrlCmd("LAND", 2, 3);
            FlyCtrlCmd.OTHER = new FlyCtrlCmd("OTHER", 3, 100);
            FlyCtrlCmd.$VALUES = new FlyCtrlCmd[]{FlyCtrlCmd.INIT, FlyCtrlCmd.TAKEOFF, FlyCtrlCmd.LAND, FlyCtrlCmd.OTHER};
        }

        private FlyCtrlCmd(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static FlyCtrlCmd find(int v) {
            FlyCtrlCmd dataSpecialControl$FlyCtrlCmd0 = FlyCtrlCmd.INIT;
            FlyCtrlCmd[] arr_dataSpecialControl$FlyCtrlCmd = FlyCtrlCmd.values();
            for(int v1 = 0; v1 < arr_dataSpecialControl$FlyCtrlCmd.length; ++v1) {
                FlyCtrlCmd dataSpecialControl$FlyCtrlCmd1 = arr_dataSpecialControl$FlyCtrlCmd[v1];
                if(dataSpecialControl$FlyCtrlCmd1._equals(v)) {
                    return dataSpecialControl$FlyCtrlCmd1;
                }
            }
            return dataSpecialControl$FlyCtrlCmd0;
        }

        public int value() {
        }

        public static FlyCtrlCmd valueOf(String s) {
        }

        public static FlyCtrlCmd[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlyGoHomeStaus extends Enum {
        private static final FlyGoHomeStaus[] $VALUES;
        public static final enum FlyGoHomeStaus EXIT;
        public static final enum FlyGoHomeStaus INIT;
        public static final enum FlyGoHomeStaus START;
        private byte mData;

        static {
            FlyGoHomeStaus.INIT = new FlyGoHomeStaus("INIT", 0, 1);
            FlyGoHomeStaus.START = new FlyGoHomeStaus("START", 1, 2);
            FlyGoHomeStaus.EXIT = new FlyGoHomeStaus("EXIT", 2, 3);
            FlyGoHomeStaus.$VALUES = new FlyGoHomeStaus[]{FlyGoHomeStaus.INIT, FlyGoHomeStaus.START, FlyGoHomeStaus.EXIT};
        }

        private FlyGoHomeStaus(String s, int v, byte b) {
        }

        public boolean _equals(int v) {
        }

        public static FlyGoHomeStaus find(int v) {
        }

        public byte value() {
        }

        public static FlyGoHomeStaus valueOf(String s) {
        }

        public static FlyGoHomeStaus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MulDelValue extends Enum {
        private static final MulDelValue[] $VALUES;
        public static final enum MulDelValue ALL_CANCEL;
        public static final enum MulDelValue ALL_SELECT;
        public static final enum MulDelValue INVALID;
        public static final enum MulDelValue PAGE_CANCEL;
        public static final enum MulDelValue PAGE_SELECT;
        private byte data;

        static {
        }

        private MulDelValue(String s, int v, byte b) {
        }

        public boolean _equals(int v) {
        }

        public static MulDelValue find(byte b) {
        }

        public byte value() {
        }

        public static MulDelValue valueOf(String s) {
        }

        public static MulDelValue[] values() {
            return (MulDelValue[])MulDelValue.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlayBrowseType extends Enum {
        private static final PlayBrowseType[] $VALUES;
        public static final enum PlayBrowseType CANCEL;
        public static final enum PlayBrowseType DELETE;
        public static final enum PlayBrowseType DOWN;
        public static final enum PlayBrowseType DRAG;
        public static final enum PlayBrowseType ENTER;
        public static final enum PlayBrowseType LEFT;
        public static final enum PlayBrowseType MULTIPLY;
        public static final enum PlayBrowseType MULTIPLY_DEL;
        public static final enum PlayBrowseType OTHER;
        public static final enum PlayBrowseType PAGEDOWN;
        public static final enum PlayBrowseType PAGEUP;
        public static final enum PlayBrowseType RIGHT;
        public static final enum PlayBrowseType SCALE;
        public static final enum PlayBrowseType SINGLE;
        public static final enum PlayBrowseType UP;
        public static final enum PlayBrowseType ZOOMIN;
        public static final enum PlayBrowseType ZOOMOUT;
        private int data;

        static {
        }

        private PlayBrowseType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static PlayBrowseType find(int v) {
        }

        public int value() {
        }

        public static PlayBrowseType valueOf(String s) {
        }

        public static PlayBrowseType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlayCtrType extends Enum {
        private static final PlayCtrType[] $VALUES;
        public static final enum PlayCtrType FastForward;
        public static final enum PlayCtrType FastRewind;
        public static final enum PlayCtrType OTHER;
        public static final enum PlayCtrType PAUSE;
        public static final enum PlayCtrType START;
        public static final enum PlayCtrType STOP;
        public static final enum PlayCtrType TouchProgress;
        private int data;

        static {
        }

        private PlayCtrType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static PlayCtrType find(int v) {
        }

        public int value() {
        }

        public static PlayCtrType valueOf(String s) {
        }

        public static PlayCtrType[] values() {
        }
    }

    protected abstract void _reset();

    @Override  // dji.midware.data.manager.P3.DataBase
    public abstract void doPack();

    public static DataSpecialControl getInstance() {
    }

    public abstract DataSpecialControl init();

    protected abstract DataSpecialControl reset();

    public abstract DataSpecialControl resetGimbal();

    public abstract DataSpecialControl selfieGimbal();

    public abstract DataSpecialControl setFlyGoHomeStatus(FlyGoHomeStaus arg1);

    public abstract DataSpecialControl setFlycMode(FlycMode arg1);

    public abstract DataSpecialControl setGimbalMode(MODE arg1);

    public abstract DataSpecialControl setGimbalMode(MODE arg1, boolean arg2);

    public abstract DataSpecialControl setPhotoType(TYPE arg1);

    public abstract DataSpecialControl setPhotoType(TYPE arg1, int arg2, int arg3);

    public abstract DataSpecialControl setPlayBackBrowserScaleType(short arg1);

    public abstract DataSpecialControl setPlayBackBrowserType(PlayBrowseType arg1, byte arg2, byte arg3);

    public abstract DataSpecialControl setPlayBackPlayCtr(PlayCtrType arg1, byte arg2);

    public abstract DataSpecialControl setPlayBackType(boolean arg1);

    public abstract DataSpecialControl setRecordType(boolean arg1);

    public abstract DataSpecialControl setRecordType(boolean arg1, int arg2, int arg3);

    public abstract void start(long arg1);

    public abstract void start(DJIDataCallBack arg1);

    public abstract void stop();

    public static final boolean useNewControl() {
    }
}

