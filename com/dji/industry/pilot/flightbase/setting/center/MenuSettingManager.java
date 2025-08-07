package com.dji.industry.pilot.flightbase.setting.center;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.dji.industry.pilot.flightbase.setting.center.attr.SettingDataSupport;
import com.dji.industry.pilot.flightbase.setting.center.attr.SettingView;
import java.util.ArrayList;
import java.util.Set;

public class MenuSettingManager {
    static class SingletonHolder {
        private static final MenuSettingManager dPM;

        static {
        }

        static MenuSettingManager aBj() {
        }
    }

    private Set dPK;

    private MenuSettingManager() {
    }

    MenuSettingManager(com.dji.industry.pilot.flightbase.setting.center.MenuSettingManager.1 menuSettingManager$10) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(Fragment fragment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {

        class com.dji.industry.pilot.flightbase.setting.center.MenuSettingManager.1 implements Runnable {
            final MenuSettingManager dPL;
            final Fragment val$fragment;

            com.dji.industry.pilot.flightbase.setting.center.MenuSettingManager.1(Fragment fragment0) {
                MenuSettingManager.this = menuSettingManager0;
                this.val$fragment = fragment0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuSettingManager menuSettingManager0, Fragment fragment0) {
    }

    private void aBi() {
    }

    public void ae(View view0) {
        ArrayList arrayList0 = new ArrayList();
        SettingDataSupport.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, arrayList0);
        for(Object object0: arrayList0) {
            ((SettingView)object0).apply();
        }
    }

    public static MenuSettingManager getInstance() {
    }

    public void lambda$new$0$MenuSettingManager() {
    }
}

