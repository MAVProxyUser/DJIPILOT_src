package com.dji.industry.pilot.gdpr;

import android.content.Context;
import android.content.DialogInterface;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.homepage.HomeActivity;
import com.dji.industry.pilot.manualflight.ManualActivity;
import com.dji.industry.pilot.utils.Navigator;
import com.hwangjr.rxbus.RxBus;

public class PrivacyAuthManager extends BasePrivacyDataManager {
    static class LazyHolder {
        private static PrivacyAuthManager eDu;

        static {
        }

        static PrivacyAuthManager aQX() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PrivacyRequestType extends Enum {
        public static final enum PrivacyRequestType ManualFlight;
        public static final enum PrivacyRequestType MissionFlight;
        public static final enum PrivacyRequestType OfflineMap;
        public static final enum PrivacyRequestType Other;
        public static final enum PrivacyRequestType SyncFlyRecord;
        public static final enum PrivacyRequestType ViewFlyRecord;
        private static final PrivacyRequestType[] eDv;

        static {
            PrivacyRequestType.ManualFlight = new PrivacyRequestType("ManualFlight", 0);
            PrivacyRequestType.OfflineMap = new PrivacyRequestType("OfflineMap", 1);
            PrivacyRequestType.SyncFlyRecord = new PrivacyRequestType("SyncFlyRecord", 2);
            PrivacyRequestType.ViewFlyRecord = new PrivacyRequestType("ViewFlyRecord", 3);
            PrivacyRequestType.MissionFlight = new PrivacyRequestType("MissionFlight", 4);
            PrivacyRequestType.Other = new PrivacyRequestType("Other", 5);
            PrivacyRequestType.eDv = new PrivacyRequestType[]{PrivacyRequestType.ManualFlight, PrivacyRequestType.OfflineMap, PrivacyRequestType.SyncFlyRecord, PrivacyRequestType.ViewFlyRecord, PrivacyRequestType.MissionFlight, PrivacyRequestType.Other};
        }

        private PrivacyRequestType(String s, int v) {
        }

        public static PrivacyRequestType valueOf(String s) {
        }

        public static PrivacyRequestType[] values() {
        }
    }

    public interface onCheckFinishListener {
        void onCheckFinish(PrivacyDataType arg1);
    }

    private SimpleDialog eDq;
    private boolean eDr;
    private SimpleDialog eDs;

    private PrivacyAuthManager() {
    }

    PrivacyAuthManager(com.dji.industry.pilot.gdpr.PrivacyAuthManager.1 privacyAuthManager$10) {
    }

    public boolean GD() {
        return Navigator.getCurrentActivity() instanceof ManualActivity;
    }

    public boolean GE() {
        return Navigator.getCurrentActivity() instanceof HomeActivity;
    }

    private static void Kkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwww(DialogInterface dialogInterface0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, PrivacyRequestType privacyAuthManager$PrivacyRequestType0, onCheckFinishListener privacyAuthManager$onCheckFinishListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z, CharSequence[] arr_charSequence, CharSequence[] arr_charSequence1, PrivacyDataType[] arr_privacyDataType, onCheckFinishListener privacyAuthManager$onCheckFinishListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, PrivacyRequestType privacyAuthManager$PrivacyRequestType0, onCheckFinishListener privacyAuthManager$onCheckFinishListener0) {
        CharSequence[] arr_charSequence = new CharSequence[1];
        switch(com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.eDt[privacyAuthManager$PrivacyRequestType0.ordinal()]) {
            case 3: {
                arr_charSequence[0] = AndUtil.iZ(0x7F110BED);  // string:gdpr_fly_record_dialog_device_info_content "You have not authorized DJI to 
                                                               // access your DJI device hardware information. The Flight Record viewing cannot function 
                                                               // as intended. It is recommended that you authorize it."
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, new CharSequence[]{AndUtil.iZ(0x7F110BEA)}, arr_charSequence, new PrivacyDataType[]{PrivacyDataType.DEVICE_INFORMATION}, privacyAuthManager$onCheckFinishListener0);  // string:gdpr_dialog_device_info_title "DJI request to access your <font color=\"#1FA3F6\">DJI 
                                                                                                                                                                                                                                        // device hardware information</font>"
                return;
            }
            case 4: {
                arr_charSequence[0] = AndUtil.iZ(0x7F110BFA);  // string:gdpr_mission_fly_dialog_device_info_content "You have not authorized DJI 
                                                               // to access your mobile device GPS information. The Mission Flight cannot function 
                                                               // as intended. It is recommended that you authorize it."
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, new CharSequence[]{AndUtil.iZ(0x7F110BEA)}, arr_charSequence, new PrivacyDataType[]{PrivacyDataType.DEVICE_INFORMATION}, privacyAuthManager$onCheckFinishListener0);  // string:gdpr_dialog_device_info_title "DJI request to access your <font color=\"#1FA3F6\">DJI 
                                                                                                                                                                                                                                        // device hardware information</font>"
                return;
            }
            case 5: {
                arr_charSequence[0] = AndUtil.iZ(0x7F110BEF);  // string:gdpr_fly_sync_dialog_device_info_content "You have not authorized DJI to 
                                                               // access your DJI device hardware information. The Flight Record synchronization cannot 
                                                               // function as intended. It is recommended that you authorize it."
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, new CharSequence[]{AndUtil.iZ(0x7F110BEA)}, arr_charSequence, new PrivacyDataType[]{PrivacyDataType.DEVICE_INFORMATION}, privacyAuthManager$onCheckFinishListener0);  // string:gdpr_dialog_device_info_title "DJI request to access your <font color=\"#1FA3F6\">DJI 
                                                                                                                                                                                                                                        // device hardware information</font>"
                return;
            }
            default: {
                arr_charSequence[0] = AndUtil.iZ(0x7F110BBE);  // string:gdpr_access_dialog_device_info_content "You have not authorized DJI to access 
                                                               // your DJI device hardware information. This will cause related features to no longer 
                                                               // function properly."
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, new CharSequence[]{AndUtil.iZ(0x7F110BEA)}, arr_charSequence, new PrivacyDataType[]{PrivacyDataType.DEVICE_INFORMATION}, privacyAuthManager$onCheckFinishListener0);  // string:gdpr_dialog_device_info_title "DJI request to access your <font color=\"#1FA3F6\">DJI 
                                                                                                                                                                                                                                        // device hardware information</font>"
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.gdpr.BasePrivacyDataManager
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyDataType privacyDataType0) {
        return ServiceConfig.isLDMEnabled() ? true : super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(privacyDataType0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onCheckFinishListener privacyAuthManager$onCheckFinishListener0, Context context0, PrivacyDataType privacyDataType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyDataType privacyDataType0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(privacyDataType0, true);
        RxBus.aWN().post(new PrivacyDataEvent(privacyDataType0, true));
        materialDialog0.dismiss();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, PrivacyDataType privacyDataType0, Context context0, CharSequence[] arr_charSequence, CharSequence[] arr_charSequence1, PrivacyDataType[] arr_privacyDataType, onCheckFinishListener privacyAuthManager$onCheckFinishListener0, DialogInterface dialogInterface0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, PrivacyRequestType privacyAuthManager$PrivacyRequestType0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, privacyAuthManager$PrivacyRequestType0, null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, PrivacyRequestType privacyAuthManager$PrivacyRequestType0, onCheckFinishListener privacyAuthManager$onCheckFinishListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z, CharSequence[] arr_charSequence, CharSequence[] arr_charSequence1, PrivacyDataType[] arr_privacyDataType, onCheckFinishListener privacyAuthManager$onCheckFinishListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, PrivacyDataType[] arr_privacyDataType) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CharSequence[] arr_charSequence, CharSequence[] arr_charSequence1, PrivacyDataType[] arr_privacyDataType, onCheckFinishListener privacyAuthManager$onCheckFinishListener0) {
    }

    @Override  // com.dji.industry.pilot.gdpr.BasePrivacyDataManager
    public Context aQL() {
        return Navigator.getCurrentActivity();
    }

    public boolean aQW() {
        return (this.eDr) && Navigator.getCurrentActivity() != null;
    }

    public boolean axQ() {
        return (this.aQG()) && (this.aQF());
    }

    public static PrivacyAuthManager getInstance() {
        return LazyHolder.aQX();
    }

    public void gq(boolean z) {
        this.eDr = z;
    }

    public static void lambda$4ODlQkg3gGAKbtGxhC1Uxv6Lkeo(PrivacyAuthManager privacyAuthManager0, boolean z, PrivacyDataType privacyDataType0, Context context0, CharSequence[] arr_charSequence, CharSequence[] arr_charSequence1, PrivacyDataType[] arr_privacyDataType, onCheckFinishListener privacyAuthManager$onCheckFinishListener0, DialogInterface dialogInterface0) {
    }

    public static void lambda$N4jGHwGW7QAPl_VOGyngdoFhGUA(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$it2LCjxFbBi-lZBOgCcQbLN0qlo(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        PrivacyAuthManager.Kkkkkk(materialDialog0, dialogAction0);
    }

    public static void lambda$jwExL5_55iShYfxZ3EflAdHVe_g(PrivacyAuthManager privacyAuthManager0, DialogInterface dialogInterface0) {
    }

    public static void lambda$qqA3croJ6ag9UiUCywxmaTWtkg0(PrivacyAuthManager privacyAuthManager0, onCheckFinishListener privacyAuthManager$onCheckFinishListener0, Context context0, PrivacyDataType privacyDataType0) {
    }

    public static void lambda$vARuc6EAZUn0jq8BeXVFAe94K88(PrivacyAuthManager privacyAuthManager0, PrivacyDataType privacyDataType0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    class com.dji.industry.pilot.gdpr.PrivacyAuthManager.1 {
        static final int[] eDt;
        static final int[] ezE;

        static {
            com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.eDt = new int[PrivacyRequestType.values().length];
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.eDt[PrivacyRequestType.ManualFlight.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.eDt[PrivacyRequestType.OfflineMap.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.eDt[PrivacyRequestType.ViewFlyRecord.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.eDt[PrivacyRequestType.MissionFlight.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.eDt[PrivacyRequestType.SyncFlyRecord.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.ezE = new int[PrivacyDataType.values().length];
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.ezE[PrivacyDataType.MOBILE_ACCURATE_GPS.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.ezE[PrivacyDataType.DEVICE_ACCURATE_GPS.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.ezE[PrivacyDataType.DEVICE_INFORMATION.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.ezE[PrivacyDataType.ESTIMATED_LOCATION.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.gdpr.PrivacyAuthManager.1.ezE[PrivacyDataType.PRODUCT_IMPROVEMENT.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

