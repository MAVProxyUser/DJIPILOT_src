package com.dji.industry.pilot.upgrade.check.manager;

import android.text.TextUtils;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.repository.UserDataRepository;
import com.dji.industry.pilot.domain.model.User;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeService;
import dji.dbox.upgrade.p4.statemachine.UpgradeReDoEvent;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;
import java.util.Locale;

public class UpgradeManager {
    private static final String TAG;
    private static final String gtk;

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0, int v, int v1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradeCompleteReason dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0) {
    }

    public static boolean bGI() {
    }

    public static void bGJ() {
        User user0 = UserDataRepository.getInstance().ahv();
        if(user0 == null) {
            LogUtil.d("UpgradeManager", "user account is null");
        }
        else {
            String s = user0.getEmail();
            String s1 = "";
            String s2 = TextUtils.isEmpty(s) ? "" : s.trim().toLowerCase(Locale.US);
            if(!TextUtils.isEmpty(user0.getToken())) {
                s1 = user0.getToken();
            }
            DJIUpConstants.Ccccccccc(s1, s2);
            if(DJIUpgradeService.getInstance().bGk() != null) {
                DJIUpgradeService.getInstance().bGk().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeReDoEvent.ReDo);
                return;
            }
        }
    }

    class com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$DeviceType;
        static final int[] gsv;

        static {
            com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType = new int[DeviceType.values().length];
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.FLYC.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.DIGITAL.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.BATTERY.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.CAMERA.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.CENTER.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.OFDM.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.DM368.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.GIMBAL.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv = new int[DJIUpDeviceType.values().length];
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm331.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm332.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm620.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm220.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm330.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.pm410.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.pm420.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc001.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc003.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc240.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc245.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc246.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc002.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc420.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc010.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.rc011.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.gl300k.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.ag410.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm230.ordinal()] = 19;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm221.ordinal()] = 20;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.gl811.ordinal()] = 21;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm240.ordinal()] = 22;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm245.ordinal()] = 23;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm246.ordinal()] = 24;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm247.ordinal()] = 25;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm100ac.ordinal()] = 26;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.bs420.ordinal()] = 27;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm334.ordinal()] = 28;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade.check.manager.UpgradeManager.1.gsv[DJIUpDeviceType.wm335.ordinal()] = 29;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

