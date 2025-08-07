package dji.common.util;

import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataCameraGetImageSize.RatioType;
import dji.midware.data.model.P3.DataCameraGetMode.MODE;
import dji.midware.data.model.P3.DataCameraGetPushFovParam;

public class VisualUtils {
    static final int FPS_120;
    static final int VR_1920_1080P;
    static final int VR_2704_1520P;
    static final int VR_3840_1920P;
    static final int VR_3840_2160P;
    static final int VR_3840_2880P;
    static final int VR_4096_2048P;
    static final int VR_4096_2160P;

    public static float cameraHorizontalFov() {
    }

    private static float cameraHorizontalFovOfKumquat(MODE dataCameraGetMode$MODE0) {
    }

    private static float cameraHorizontalFovOfP4(MODE dataCameraGetMode$MODE0) {
    }

    private static float cameraHorizontalFovOfPomato(MODE dataCameraGetMode$MODE0) {
    }

    public static float cameraHorizontalStandardFov() {
    }

    public static float cameraVerticalFov(RatioType dataCameraGetImageSize$RatioType0) {
        if(DataCameraGetPushFovParam.getInstance().hasFovData()) {
            return DataCameraGetPushFovParam.getInstance().getFovV();
        }
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        if(productType0 != ProductType.Orange2 && productType0 != ProductType.M200 && productType0 != ProductType.M210 && productType0 != ProductType.M210RTK) {
            if(productType0 == ProductType.WM230) {
                return DataCameraGetPushFovParam.getInstance().getFovV();
            }
            if(productType0 != ProductType.WM240 && productType0 != ProductType.WM245) {
                float f = VisualUtils.cameraHorizontalFov();
                if(dataCameraGetImageSize$RatioType0 == RatioType.R_4_3) {
                    return f * 3.0f / 4.0f;
                }
                return dataCameraGetImageSize$RatioType0 == RatioType.R_3_2 ? f * 2.0f / 3.0f : f * 9.0f / 16.0f;
            }
            return DataCameraGetPushFovParam.getInstance().getFovV();
        }
        return 60.599998f;
    }

    public static boolean isKumquatSeries(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        return productType0 == ProductType.KumquatX || productType0 == ProductType.KumquatS;
    }
}

