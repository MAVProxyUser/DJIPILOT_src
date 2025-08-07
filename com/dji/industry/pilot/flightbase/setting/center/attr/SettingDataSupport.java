package com.dji.industry.pilot.flightbase.setting.center.attr;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

public class SettingDataSupport {
    private static final String dPQ;
    private static final String dPR;
    private static final String dPS;

    public static List Kkkkkkkkkkkkkkkkkkkkkkk(Fragment fragment0) {
        if(fragment0 == null) {
            return null;
        }
        List list0 = new ArrayList();
        if(fragment0.getView() == null) {
            return null;
        }
        SettingDataSupport.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0.getView(), list0);
        return list0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, List list0) {
        SettingView settingView0 = SettingDataSupport.ag(view0);
        if(settingView0 != null) {
            list0.add(settingView0);
        }
        if((view0 instanceof ViewGroup)) {
            int v1 = ((ViewGroup)view0).getChildCount();
            for(int v = 0; v < v1; ++v) {
                SettingDataSupport.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ViewGroup)view0).getChildAt(v), list0);
            }
        }
    }

    public static SettingView ag(View view0) {
    }

    private static void ah(View view0) {
    }

    private static List hh(String s) {
    }

    private static SettingDataType hi(String s) {
    }
}

