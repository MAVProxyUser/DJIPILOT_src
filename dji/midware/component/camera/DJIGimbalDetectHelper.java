package dji.midware.component.camera;

import android.util.SparseArray;
import dji.midware.component.DJIComponentManager.GimbalComponentType;
import dji.midware.data.model.P3.DataGimbalGetPushType.DJIGimbalType;

public class DJIGimbalDetectHelper {
    private SparseArray kct;

    private GimbalComponentType Iw(int v) {
    }

    private GimbalComponentType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalType dataGimbalGetPushType$DJIGimbalType0) {
        switch(dji.midware.component.camera.DJIGimbalDetectHelper.1.kcu[dataGimbalGetPushType$DJIGimbalType0.ordinal()]) {
            case 1: {
                return GimbalComponentType.Ronin;
            }
            case 2: {
                return GimbalComponentType.X5sGimbal;
            }
            case 3: {
                return GimbalComponentType.X4sGimbal;
            }
            case 4: {
                return GimbalComponentType.GD600Gimbal;
            }
            case 5: {
                return GimbalComponentType.FoldingDroneGimbal;
            }
            case 6: {
                return GimbalComponentType.X7Gimbal;
            }
            case 7: {
                return GimbalComponentType.X9Gimbal;
            }
            case 8: {
                return GimbalComponentType.PayloadGimbal;
            }
            case 9: {
                return GimbalComponentType.XT2;
            }
            case 10: {
                return GimbalComponentType.TP1810;
            }
            case 11: {
                return GimbalComponentType.GD620;
            }
            case 12: {
                return GimbalComponentType.OSMO_2;
            }
            case 13: {
                return GimbalComponentType.XtGimbal;
            }
            case 14: {
                return GimbalComponentType.GD610Gimbal;
            }
            default: {
                return GimbalComponentType.Unknow;
            }
        }
    }

    public SparseArray dow() {
    }

    class dji.midware.component.camera.DJIGimbalDetectHelper.1 {
        static final int[] kcu;

        static {
        }
    }

}

