package com.dji.industry.pilot.flightbase.setting.center.function;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.flightbase.setting.center.NoTouchEventLinearLayout;

public class MultiRcSettingFunction extends SettingBaseFunction {
    private static final String dPU;
    private static final String dPV;
    private static final String dPW;
    private static final String dPX;
    private static final String dPY;

    private static void Wwwwwwwwwwww(View view0, boolean z) {
        if(!(view0 instanceof ScrollView)) {
            if((view0 instanceof NoTouchEventLinearLayout)) {
                ((NoTouchEventLinearLayout)view0).setCanTouchable(z);
                return;
            }
            view0.setEnabled(z);
        }
        else if((((ScrollView)view0).getChildAt(0) instanceof NoTouchEventLinearLayout)) {
            ((NoTouchEventLinearLayout)((ScrollView)view0).getChildAt(0)).setCanTouchable(z);
            return;
        }
    }

    private static void Wwwwwwwwwwwww(View view0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
        if(view0.getParent() != null && view0.getParent().getParent() != null) {
            View view1 = ((ViewGroup)view0.getParent().getParent()).findViewById(0x7F0A04AB);  // id:fragment_waring_bar
            if(view1 == null) {
                return;
            }
            view1.setVisibility((MultiRcAuthority.getInstance().aqi() ? 0 : 8));
            view1.setOnClickListener(new -..Lambda.MultiRcSettingFunction.syA4ypR-zPCRFmsYlB6mteyyhlI(view1));
            if((view1 instanceof TextView)) {
                int v = -1;
                switch(s) {
                    case "battery": {
                        v = 1;
                        break;
                    }
                    case "flyc": {
                        v = 0;
                        break;
                    }
                    case "perception": {
                        v = 3;
                        break;
                    }
                    case "rtk": {
                        v = 2;
                    }
                }
                switch(v) {
                    case 0: {
                        ((TextView)view1).setText(0x7F111733);  // string:rc_master_slaver_no_flyc_control "Aircraft flight control locked companion 
                                                                // controller. Current RC does not have permissions for modifying flight controller 
                                                                // settings"
                        return;
                    }
                    case 1: {
                        ((TextView)view1).setText(0x7F111731);  // string:rc_master_slaver_no_battery_control "Aircraft flight control locked by companion 
                                                                // controller. Current RC does not have permissions for modifying low battery settings"
                        return;
                    }
                    case 2: {
                        ((TextView)view1).setText(0x7F111736);  // string:rc_master_slaver_no_rtk_control "Aircraft flight control locked by companion 
                                                                // controller. Current RC does not have permissions for modifying RTK settings"
                        return;
                    }
                    case 3: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                ((TextView)view1).setText(0x7F111735);  // string:rc_master_slaver_no_perception_control "Aircraft flight control locked by 
                                                        // companion controller. Current RC does not have permissions for modifying obstacle 
                                                        // avoidance settings."
                return;
            }
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBar seekBar0, boolean z) {
        if(seekBar0 == null) {
            return;
        }
        seekBar0.setOnTouchListener((z ? null : -..Lambda.MultiRcSettingFunction.g82oaFwmuTZ9ZRPySvRkz1Go2vc.INSTANCE));
        seekBar0.setEnabled(z);
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, MotionEvent motionEvent0) {
    }

    public static void apply(View view0, String s) {
    }

    public static boolean lambda$X5liOmV5CQf8BfVZ49oIeuARWWI(View view0, View view1, MotionEvent motionEvent0) {
    }

    public static boolean lambda$g82oaFwmuTZ9ZRPySvRkz1Go2vc(View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$syA4ypR-zPCRFmsYlB6mteyyhlI(View view0, View view1) {
    }
}

