package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGimbalPushGimbalAdjustStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Axis extends Enum {
        public static final enum Axis PITCH;
        public static final enum Axis ROLL;
        public static final enum Axis YAW;
        private static final Axis[] kwG;

        static {
        }

        private Axis(String s, int v) {
        }

        public static Axis valueOf(String s) {
        }

        public static Axis[] values() {
            return (Axis[])Axis.kwG.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DirectionCheckIndex extends Enum {
        public static final enum DirectionCheckIndex FBResult;
        public static final enum DirectionCheckIndex FBSuggestion;
        public static final enum DirectionCheckIndex LRResult;
        public static final enum DirectionCheckIndex LRSuggestion;
        public static final enum DirectionCheckIndex UDResult;
        public static final enum DirectionCheckIndex UDSuggestion;
        private final int id;
        private static final DirectionCheckIndex[] kwH;

        static {
        }

        private DirectionCheckIndex(String s, int v, int v1) {
        }

        public int value() {
        }

        public static DirectionCheckIndex valueOf(String s) {
        }

        public static DirectionCheckIndex[] values() {
        }
    }

    private static DataGimbalPushGimbalAdjustStatus kwE;

    static {
    }

    public int MZ(int v) {
    }

    public int NA(int v) {
        return (byte)(((Byte)this.get(5, 1, Byte.class, v)));
    }

    public int NB(int v) {
    }

    public boolean NC(int v) {
    }

    public boolean ND(int v) {
        return ((int)(((Integer)this.get(7, 4, Integer.class, v)))) >> 2 == 1;
    }

    public int Na(int v) {
    }

    public boolean Ns(int v) {
    }

    public SubId Nt(int v) {
    }

    public int Nu(int v) {
        return ((int)(((Integer)this.get(2, 1, Integer.class, v)))) & 3;
    }

    public int Nv(int v) {
    }

    public int Nw(int v) {
    }

    public int Nx(int v) {
    }

    public int Ny(int v) {
    }

    public int Nz(int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DirectionCheckIndex dataGimbalPushGimbalAdjustStatus$DirectionCheckIndex0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DirectionCheckIndex dataGimbalPushGimbalAdjustStatus$DirectionCheckIndex0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Axis dataGimbalPushGimbalAdjustStatus$Axis0, DirectionCheckIndex dataGimbalPushGimbalAdjustStatus$DirectionCheckIndex0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DirectionCheckIndex dataGimbalPushGimbalAdjustStatus$DirectionCheckIndex0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalPushGimbalAdjustStatus getInstance() {
    }

    class dji.midware.data.model.P3.DataGimbalPushGimbalAdjustStatus.1 {
        static final int[] kwF;

        static {
        }
    }

}

