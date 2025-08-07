package com.dji.industry.pilot.upgrade2.utils;

import com.dji.industry.pandora.utils.AndUtil;
import dji.common.batterybox.ChargerChBatteryState;
import dji.common.error.DJIError;
import dji.internal.logics.CommonUtil;
import dji.midware.data.manager.Dpad.DpadProductManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.internal.component.UpgradeComponentImpl;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentProductType;
import java.util.List;

public class UpgradeResHelper {
    private static final String TAG;

    static {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
        if((upgradeComponent0 instanceof UpgradeComponentImpl)) {
            switch(com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[((UpgradeComponentImpl)upgradeComponent0).ndW.ordinal()]) {
                case 4: {
                    return 0x7F080700;  // drawable:pic_skyport
                }
                case 5: {
                    return 0x7F08070B;  // drawable:pic_x_port
                }
                case 10: {
                    return 0x7F080732;  // drawable:pm430_icon
                }
                case 11: {
                    return 0x7F0807B9;  // drawable:rm500_icon
                }
                case 12: {
                    break;
                }
                default: {
                    return 0x7F0809CB;  // drawable:upgrade_id_unknow_product
                }
            }
            return CommonUtil.isGD610DualCamera(0) ? 0x7F0802D6 : 0x7F0802DC;  // drawable:gd610_dual
        }
        return 0x7F0809CB;  // drawable:upgrade_id_unknow_product
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
        CacheHelper.AT("Connection");
        StringBuilder stringBuilder0 = new StringBuilder();
        if((upgradeComponent0 instanceof UpgradeComponentImpl)) {
            switch(com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[((UpgradeComponentImpl)upgradeComponent0).ndW.ordinal()]) {
                case 1: 
                case 2: 
                case 3: {
                    stringBuilder0.append(AndUtil.iY(0x7F111F6F));  // string:upgrade_100mc_tip "Before updating, make sure that the remote controller 
                                                                    // has over 50% remaining battery. Do not power off or exit the app screen during the 
                                                                    // update. If disconnect from your Wi-Fi connection, please reconnect."
                    break;
                }
                case 4: 
                case 5: {
                    stringBuilder0.append(AndUtil.iY(0x7F111F78));  // string:upgrade_430mc_tip "Before updating, ensure the remaining battery level is 
                                                                    // at 40% or higher and the aircraft remains connected to the remote controller. Ensure 
                                                                    // DJI Pilot remains open during the update. If network connection is lost during the 
                                                                    // update, reconnect and try again."
                    break;
                }
                case 6: 
                case 7: 
                case 8: 
                case 9: {
                    stringBuilder0.append(AndUtil.iY(0x7F111F70));  // string:upgrade_100rc_tip "Before updating, do not disconnect the remote controller 
                                                                    // and make sure that it has over 30% remaining battery. Updating will take around 
                                                                    // 10 minutes. Do not power off during the update."
                    break;
                }
                case 10: {
                    if(DpadProductManager.getInstance().isPM430()) {
                        stringBuilder0.append(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111F79, new Object[]{((int)25), ((int)50)}));  // string:upgrade_430mc_tip2 "Before updating, make sure the remaining battery level 
                                                                                                                                       // for the aircraft and the RC is at least %1$d%% and %2$d%% respectively. Make sure 
                                                                                                                                       // the aircraft remains connected to the RC and DJI Pilot remains open during the update. 
                                                                                                                                       // If the network connection is lost during the update, reconnect and try again."
                    }
                    else {
                        stringBuilder0.append(AndUtil.iY(0x7F111F77));  // string:upgrade_430_not_support_tip "Firmware update not supported via DJI Pilot 
                                                                        // installed on external device. Update via remote controller"
                    }
                    break;
                }
                case 11: {
                    if(DpadProductManager.getInstance().isPM430()) {
                        stringBuilder0.append(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111F7A, new Object[]{((int)50)}));  // string:upgrade_430rc_tip "Ensure that the controller is charged to at least %d%%. 
                                                                                                                            // Do not turn off the controller during update."
                    }
                    else {
                        stringBuilder0.append(AndUtil.iY(0x7F111F77));  // string:upgrade_430_not_support_tip "Firmware update not supported via DJI Pilot 
                                                                        // installed on external device. Update via remote controller"
                    }
                }
            }
        }
        else {
            stringBuilder0.append("");
        }
        UpgradeLog.LOGD(UpgradeResHelper.TAG, "getPrepareUpgradeTipsRes " + stringBuilder0.toString());
        return stringBuilder0.toString();
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChargerChBatteryState chargerChBatteryState0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0, String s) {
    }

    public static String[] bMZ() {
    }

    public static String dg(List list0) {
    }

    class com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1 {
        static final int[] gCH;

        static {
            com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH = new int[UpgradeComponentProductType.values().length];
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.AircraftMavic2Enterprise.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.AircraftMavic2EnterpriseDualLight.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.AircraftMavicPro2.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.SkyPort2.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.GimbalGD620.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.RCMavicPro2.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.RCMavic2Enterprise.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.RCMavic2EnterprisePigeon.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.RCMavicPro2Pigeon.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.AircraftPM430.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.RCPM430.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper.1.gCH[UpgradeComponentProductType.CameraGD610.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

