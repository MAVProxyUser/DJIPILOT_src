package dji.internal;

import android.util.SparseIntArray;
import dji.midware.component.DJIComponentManager.PayloadComponentType;

public class DJIComponentIndexMapper {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ComponentType extends Enum {
        public static final enum ComponentType CAMERA;
        public static final enum ComponentType GIMBAL;
        public static final enum ComponentType PAYLOAD;
        private static final ComponentType[] jjK;

        static {
        }

        private ComponentType(String s, int v) {
            super(s, v);
        }

        public static ComponentType valueOf(String s) {
        }

        public static ComponentType[] values() {
        }
    }

    public static final int jjA;
    public static final int jjB;
    public static final int jjC;
    public static final int jjD;
    public static final int jjE;
    public static final int jjF;
    public static final int jjG;
    public static final int jjH;
    public static final int jjI;
    private static final int jjx;
    private static SparseIntArray jjy;
    public static final int jjz;

    static {
    }

    private static int FT(int v) {
        if(v != 0) {
            switch(v) {
                case 1: {
                    return 2;
                }
                case 2: {
                    return 4;
                }
                default: {
                    return -1;
                }
            }
            return 4;
        }
        return 0;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ComponentType dJIComponentIndexMapper$ComponentType0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, ComponentType dJIComponentIndexMapper$ComponentType0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ComponentType dJIComponentIndexMapper$ComponentType0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadComponentType dJIComponentManager$PayloadComponentType0, int v) {
    }

    private static int vC(int v) {
    }

    class dji.internal.DJIComponentIndexMapper.1 {
        static final int[] jjJ;

        static {
        }
    }

}

