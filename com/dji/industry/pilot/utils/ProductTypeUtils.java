package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.domain.model.AircraftModel;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.config.P3.ProductType;

public class ProductTypeUtils {
    public static boolean Illlllllllllllll(Model model0) {
    }

    public static boolean Illllllllllllllll(Model model0) {
        return ProductTypeUtils.Wwwwwwwww(model0);
    }

    public static boolean Illlllllllllllllll(Model model0) {
        return (ProductTypeUtils.Wwwwwwwwww(model0)) || model0 == Model.PHANTOM_4_RTK;
    }

    public static boolean Illllllllllllllllll(Model model0) {
    }

    public static boolean Illlllllllllllllllll(Model model0) {
    }

    public static boolean Illllllllllllllllllll(Model model0) {
        return model0 == Model.UNKNOWN_AIRCRAFT || (ProductTypeUtils.Kkkkkkkkkkkkkkkkkkkkkk(model0)) || (ProductTypeUtils.Wwwwwww(model0)) || (ProductTypeUtils.Wwww(model0));
    }

    public static boolean Illlllllllllllllllllll(Model model0) {
    }

    public static boolean Illllllllllllllllllllll(Model model0) {
    }

    public static boolean Illlllllllllllllllllllll(Model model0) {
        return (ProductTypeUtils.Kkkkkkkkkkkkkkkkkkkkk(model0)) || (ProductTypeUtils.Wwwwwwww(model0)) || (ProductTypeUtils.Kkkkkkkkkkkkkkkkkkkkkkkkk(model0)) || (ProductTypeUtils.Wwwwwww(model0)) || (ProductTypeUtils.Wwwww(model0));
    }

    public static boolean Illllllllllllllllllllllll(Model model0) {
    }

    public static boolean Illlllllllllllllllllllllll(Model model0) {
    }

    public static boolean Illllllllllllllllllllllllll(Model model0) {
    }

    public static boolean Illlllllllllllllllllllllllll(Model model0) {
    }

    public static boolean Illllllllllllllllllllllllllll(Model model0) {
        return (ProductTypeUtils.Kkkkkkkkkkkkkkkkkkk(model0)) || (ProductTypeUtils.Kkkkkkkkkkkkkkkkkkkkkk(model0)) || model0 == Model.INSPIRE_2 || (ProductTypeUtils.Wwwwwwww(model0)) || model0 == Model.Spark || model0 == Model.MAVIC_AIR || (ProductTypeUtils.Wwwwwww(model0));
    }

    public static boolean Kk(Model model0) {
        return !ProductTypeUtils.Kkkk(model0) && !ProductTypeUtils.Wwww(model0);
    }

    public static boolean Kkk(Model model0) {
        return ProductTypeUtils.Kkkk(model0) ^ 1;
    }

    public static boolean Kkkk(Model model0) {
    }

    public static float Kkkkk(Model model0) {
        if(model0 != Model.PHANTOM_4_PRO && Model.PHANTOM_4_ADVANCED != model0 && Model.PHANTOM_4_RTK != model0) {
            if(model0 != Model.INSPIRE_2 && !ProductTypeUtils.Wwwwwwww(model0)) {
                if(model0 == Model.Spark) {
                    return 3.0f;
                }
                return model0 == Model.MAVIC_AIR ? 8.0f : 10.0f;
            }
            return 15.0f;
        }
        return 14.0f;
    }

    public static boolean Kkkkkk(Model model0) {
    }

    public static boolean Kkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkk(Model model0) {
        return model0 == Model.MAVIC_PRO;
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkkkk(ProductType productType0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkkkkk(Model model0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkkkkk(ProductType productType0) {
        return productType0 == ProductType.Orange2 || productType0 == ProductType.OrangeCV600 || productType0 == ProductType.Orange || productType0 == ProductType.BigBanana || productType0 == ProductType.OrangeRAW;
    }

    public static boolean Www(Model model0) {
    }

    public static boolean Www(ProductType productType0) {
        return ProductType.M200 == productType0 || ProductType.M210 == productType0 || ProductType.M210RTK == productType0 || ProductType.PM420 == productType0 || ProductType.PM420PRO == productType0 || ProductType.PM420PRO_RTK == productType0 || ProductType.PM430PRO_RTK == productType0;
    }

    public static boolean Wwww(Model model0) {
    }

    public static boolean Wwww(ProductType productType0) {
    }

    public static boolean Wwwww(Model model0) {
        return model0 == Model.MAVIC_PRO;
    }

    public static boolean Wwwwww(Model model0) {
    }

    public static boolean Wwwwwww(Model model0) {
        return model0 == Model.MAVIC_2_ENTERPRISE || model0 == Model.MAVIC_2_ENTERPRISE_DUAL || model0 == Model.MAVIC_2 || model0 == Model.MAVIC_2_ZOOM || model0 == Model.MAVIC_2_PRO || model0 == Model.MAVIC_2_ENTERPRISE_ADVANCED;
    }

    public static boolean Wwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwww(Model model0) {
        return model0 == Model.MATRICE_300_RTK;
    }

    public static boolean Wwwwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwwwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwwwwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwwwwwwwwwww(Model model0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
        return (ProductTypeUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(aircraftModel0)) || (ProductTypeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(aircraftModel0));
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
        return aircraftModel0 == AircraftModel.PHANTOM_4 || aircraftModel0 == AircraftModel.PHANTOM_4_ADVANCED || aircraftModel0 == AircraftModel.PHANTOM_4_PRO || aircraftModel0 == AircraftModel.PHANTOM_4_PRO_V2 || aircraftModel0 == AircraftModel.PHANTOM_4_RTK;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0) {
    }

    public static boolean bOO() {
        return DJIComponentManager.getInstance().dmE() == RcComponentType.PM430;
    }

    public static boolean isMultiRcSupported() {
    }
}

