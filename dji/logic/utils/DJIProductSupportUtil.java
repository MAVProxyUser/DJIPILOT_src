package dji.logic.utils;

import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import java.util.HashMap;

public class DJIProductSupportUtil {
    public static boolean Kkk(ProductType productType0) {
    }

    public static int Kkkk(ProductType productType0) {
    }

    public static boolean Kkkkk(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        return productType0 == ProductType.LonganMobile;
    }

    public static boolean Kkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkkk(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        return DJIProductSupportUtil.Kkkkkkkkkkkk(productType0);
    }

    public static boolean Kkkkkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkkkkkk(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        return productType0 == ProductType.LonganMobile;
    }

    public static boolean Kkkkkkkkkkkk(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        return productType0 == ProductType.Longan || productType0 == ProductType.LonganPro || productType0 == ProductType.LonganRaw || productType0 == ProductType.LonganZoom || productType0 == ProductType.LonganMobile || productType0 == ProductType.LonganMobile2;
    }

    public static ProductType Wwwwwwwwwwww(HashMap hashMap0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
        if(ProductType.Orange != productType0 && ProductType.BigBanana != productType0 && ProductType.OrangeRAW != productType0 && ProductType.Olives != productType0) {
            if(ProductType.litchiS != productType0 && ProductType.litchiX != productType0) {
                if(ProductType.litchiC == productType0) {
                    return "P3C";
                }
                if(ProductType.Longan == productType0) {
                    return "OSMO";
                }
                if(ProductType.LonganPro == productType0) {
                    return "OSMO_X5";
                }
                if(ProductType.LonganRaw == productType0) {
                    return "OSMO_X5R";
                }
                if(ProductType.LonganMobile == productType0) {
                    return "HG300";
                }
                if(ProductType.P34K == productType0) {
                    return "P3XW";
                }
                return ProductType.LonganZoom == productType0 ? "OSMO_FC350Z" : null;
            }
            return "P3XS";
        }
        return "WM610";
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }
}

