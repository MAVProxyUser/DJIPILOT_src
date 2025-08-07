package dji.midware.component.camera;

import android.util.SparseArray;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;

public class DJICameraDetectHelper {
    private SparseArray kcr;

    public DJICameraDetectHelper() {
        this.kcr = new SparseArray();
    }

    private CameraComponentType Iv(int v) {
    }

    public static CameraComponentType Wwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
        switch(dji.midware.component.camera.DJICameraDetectHelper.1.kcs[dataCameraGetPushStateInfo$CameraType0.ordinal()]) {
            case 1: {
                return CameraComponentType.P3c;
            }
            case 2: {
                return CameraComponentType.P3s;
            }
            case 3: {
                return CameraComponentType.P3x;
            }
            case 4: {
                return CameraComponentType.P3w;
            }
            case 5: {
                return CameraComponentType.P4;
            }
            case 6: {
                return CameraComponentType.X3;
            }
            case 7: {
                return CameraComponentType.X5;
            }
            case 8: {
                return CameraComponentType.X5R;
            }
            case 9: {
                return CameraComponentType.TAU336;
            }
            case 10: {
                return CameraComponentType.TAU640;
            }
            case 11: {
                return CameraComponentType.FoldingDroneX;
            }
            case 12: {
                return CameraComponentType.FoldingDroneS;
            }
            case 13: {
                return CameraComponentType.Spark;
            }
            case 14: {
                return CameraComponentType.P4P;
            }
            case 15: {
                return CameraComponentType.P4S;
            }
            case 16: {
                return CameraComponentType.Z3;
            }
            case 17: {
                return CameraComponentType.X4S;
            }
            case 18: {
                return CameraComponentType.X5S;
            }
            case 19: {
                return CameraComponentType.X7;
            }
            case 20: {
                return CameraComponentType.GD600;
            }
            case 21: {
                return CameraComponentType.WM230;
            }
            case 22: {
                return CameraComponentType.WM240;
            }
            case 23: {
                return CameraComponentType.WM240Hasselblad;
            }
            case 24: {
                return CameraComponentType.WM245;
            }
            case 25: {
                return CameraComponentType.XT2;
            }
            case 26: {
                return CameraComponentType.WM245DualLightCamera;
            }
            case 27: {
                return CameraComponentType.PayloadCamera;
            }
            case 28: {
                return CameraComponentType.XTI;
            }
            case 29: {
                return CameraComponentType.GD610DualLightCamera;
            }
            case 30: {
                return CameraComponentType.GD610TripleLightCamera;
            }
            case 0x1F: {
                return CameraComponentType.P4M;
            }
            case 0x20: {
                return CameraComponentType.WM247;
            }
            default: {
                return CameraComponentType.None;
            }
        }
    }

    public SparseArray dou() {
    }

    private void dov() {
    }

    class dji.midware.component.camera.DJICameraDetectHelper.1 {
        static final int[] kcs;

        static {
        }
    }

}

