package com.dji.industry.pilot.utils;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.contactus.FeedbackActivity;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.datareporter.reporter.PageReporter;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModule;
import com.dji.industry.pilot.diagnostic.log.activity.LogManagementActivity;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.flightbase.flightinfo.AircraftInfoActivity;
import com.dji.industry.pilot.gdpr.PrivacyAuthActivity;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import com.dji.industry.pilot.homepage.HomeActivity;
import com.dji.industry.pilot.homepage.dpad.DpadAppListActivity;
import com.dji.industry.pilot.homepage.flightacademy.FlightAcademyActivity;
import com.dji.industry.pilot.homepage.setting.HomeSettingActivity;
import com.dji.industry.pilot.login.LoginActivity;
import com.dji.industry.pilot.login.signup.SignUpPhoneSetPasswordActivity;
import com.dji.industry.pilot.missionflight.library.MissionLibraryActivity;
import com.dji.industry.pilot.missionflight.mapping.MappingActivity;
import com.dji.industry.pilot.missionflight.strip.StripActivity;
import com.dji.industry.pilot.nfz.NfzImportLicenseActivity;
import com.dji.industry.pilot.nfz.models.DetailModel;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeActivity;
import java.lang.ref.WeakReference;

public class Navigator {
    private static final String TAG;
    private static WeakReference gEV;

    public Navigator() {
        Log.e("chander", "new Navigator");
    }

    public static void Kkkkkk(Context context0, int v) {
    }

    public static void Kkkkkkk(Context context0, int v) {
    }

    public static void Kkkkkkkk(Context context0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
        if(context0 != null) {
            Intent intent0 = HomeSettingActivity.QQOOOO(context0);
            if(z) {
                intent0.addFlags(0x4000000);
            }
            context0.startActivity(intent0);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MissionType missionType0, long v) {
        if(context0 != null) {
            if(!Navigator.at(context0)) {
                return;
            }
            context0.startActivity(StripActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, missionType0, v));
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1, boolean z, boolean z1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FAQModel fAQModel0) {
        if(context0 != null) {
            context0.startActivity(LogManagementActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, fAQModel0));
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MissionType missionType0, long v) {
        if(context0 != null) {
            if(!Navigator.at(context0)) {
                return;
            }
            context0.startActivity(MappingActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, missionType0, v));
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2) {
        if(context0 != null) {
            context0.startActivity(SignUpPhoneSetPasswordActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, s, s1, s2));
            PageReporter.fP("27");
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1, boolean z, boolean z1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, long v, MissionType missionType0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FAQModel fAQModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MissionType missionType0, long v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DetailModel detailModel0) {
    }

    static WeakReference Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakReference weakReference0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, String s, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1, boolean z, boolean z1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, CameraIndex cameraIndex0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, HmsModule hmsModule0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z, int v) {
        if(context0 != null) {
            Intent intent0 = LoginActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, z);
            if(v == -1) {
                ((Activity)context0).startActivity(intent0);
            }
            else {
                ((Activity)context0).startActivityForResult(intent0, v);
            }
            PageReporter.fP("15");
        }
    }

    public static void aA(Context context0) {
    }

    public static void aB(Context context0) {
    }

    public static void aC(Context context0) {
    }

    public static void aD(Context context0) {
    }

    public static void aE(Context context0) {
        if(context0 != null) {
            context0.startActivity(NfzImportLicenseActivity.QQOOOO(context0));
        }
    }

    public static void aF(Context context0) {
    }

    public static void aG(Context context0) {
        if((context0 instanceof Activity)) {
            ((Activity)context0).startActivityForResult(PrivacyAuthActivity.Llllllllll(context0), 0x604C);
        }
    }

    public static void aH(Context context0) {
    }

    public static void aI(Context context0) {
    }

    public static void aJ(Context context0) {
        if(context0 != null) {
            context0.startActivity(FeedbackActivity.QQOOOO(context0));
            PageReporter.fP("25");
        }
    }

    public static void aK(Context context0) {
    }

    public static void aL(Context context0) {
    }

    public static void aM(Context context0) {
    }

    public static void aN(Context context0) {
    }

    public static void aO(Context context0) {
        if(context0 != null) {
            context0.startActivity(DpadAppListActivity.QQOOOO(context0));
        }
    }

    public static void aP(Context context0) {
        Navigator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, null);
    }

    public static void aQ(Context context0) {
    }

    public static void aR(Context context0) {
    }

    public static void aS(Context context0) {
    }

    public static void aT(Context context0) {
        if(context0 != null) {
            context0.startActivity(BatteryBoxUpgradeActivity.QQOOOO(context0));
            PageReporter.fP("36");
        }
    }

    public static void aU(Context context0) {
    }

    public static void aV(Context context0) {
        if(context0 != null) {
            context0.startActivity(FlightAcademyActivity.QQOOOO(context0));
        }
    }

    public static void aW(Context context0) {
    }

    public static void aX(Context context0) {
    }

    public static void aY(Context context0) {
    }

    public static void aZ(Context context0) {
    }

    public static void ar(Context context0) {
        if(context0 != null) {
            context0.startActivity(HomeActivity.QQOOOO(context0));
            PageReporter.fP("2");
        }
    }

    public static void as(Context context0) {
    }

    private static boolean at(Context context0) {
        if(GlobalParamsManager.getInstance().bNF()) {
            ToastBox.iT(0x7F111C7A);  // string:slave_mode_not_support_mission "Flight route not available in Secondary remote 
                                      // controller"
            return false;
        }
        return true;
    }

    public static void au(Context context0) {
        if(context0 != null) {
            context0.startActivity(AircraftInfoActivity.QQOOOO(context0));
        }
    }

    public static void av(Context context0) {
    }

    public static void aw(Context context0) {
        if(context0 != null) {
            if(!Navigator.at(context0)) {
                return;
            }
            context0.startActivity(MissionLibraryActivity.QQOOOO(context0));
            PageReporter.fP("32");
        }
    }

    public static void ax(Context context0) {
        Navigator.Kkkkkkkk(context0, 33);
    }

    public static void ay(Context context0) {
    }

    public static void az(Context context0) {
    }

    public static void ba(Context context0) {

        final class com.dji.industry.pilot.utils.Navigator.1 implements Application.ActivityLifecycleCallbacks {
            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity0, Bundle bundle0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity0) {
                Navigator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new WeakReference(activity0));
                if((activity0 instanceof HomeActivity)) {
                    PrivacyAuthManager.getInstance().gq(true);
                }
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity0, Bundle bundle0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity0) {
            }

            @Override  // android.app.Application$ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity0) {
            }
        }

    }

    public static Activity getCurrentActivity() {
    }
}

