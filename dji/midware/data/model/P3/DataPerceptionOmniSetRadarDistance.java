package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataPerceptionOmniSetRadarDistance extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DirectionType extends Enum {
        public static final enum DirectionType Back;
        public static final enum DirectionType Down;
        public static final enum DirectionType Front;
        public static final enum DirectionType Horizontal;
        public static final enum DirectionType Left;
        public static final enum DirectionType Right;
        public static final enum DirectionType Up;
        public static final enum DirectionType Vertical;
        private int data;
        private static final DirectionType[] kAX;

        static {
            DirectionType.Down = new DirectionType("Down", 0, 0);
            DirectionType.Front = new DirectionType("Front", 1, 1);
            DirectionType.Back = new DirectionType("Back", 2, 2);
            DirectionType.Right = new DirectionType("Right", 3, 3);
            DirectionType.Left = new DirectionType("Left", 4, 4);
            DirectionType.Up = new DirectionType("Up", 5, 5);
            DirectionType.Horizontal = new DirectionType("Horizontal", 6, 6);
            DirectionType.Vertical = new DirectionType("Vertical", 7, 7);
            DirectionType.kAX = new DirectionType[]{DirectionType.Down, DirectionType.Front, DirectionType.Back, DirectionType.Right, DirectionType.Left, DirectionType.Up, DirectionType.Horizontal, DirectionType.Vertical};
        }

        private DirectionType(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectionType dataPerceptionOmniSetRadarDistance$DirectionType0) {
            return dataPerceptionOmniSetRadarDistance$DirectionType0.value();
        }

        public boolean equals(int v) {
            return this.data == v;
        }

        private int value() {
        }

        public static DirectionType valueOf(String s) {
            return (DirectionType)Enum.valueOf(DirectionType.class, s);
        }

        public static DirectionType[] values() {
            return (DirectionType[])DirectionType.kAX.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ParamType extends Enum {
        public static final enum ParamType Get;
        public static final enum ParamType Set;
        private int data;
        private static final ParamType[] kAY;

        static {
        }

        private ParamType(String s, int v, int v1) {
        }

        public boolean equals(int v) {
        }

        public int value() {
        }

        public static ParamType valueOf(String s) {
        }

        public static ParamType[] values() {
        }
    }

    private int distance;
    private ParamType kAV;
    private DirectionType kAW;

    public DataPerceptionOmniSetRadarDistance OU(int v) {
    }

    public DataPerceptionOmniSetRadarDistance Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectionType dataPerceptionOmniSetRadarDistance$DirectionType0) {
    }

    public DataPerceptionOmniSetRadarDistance Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamType dataPerceptionOmniSetRadarDistance$ParamType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

