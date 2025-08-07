package com.dji.industry.pilot.flightbase.setting;

import com.dji.industry.pilot.datareporter.reporter.AccessoryReporter;
import com.dji.industry.pilot.flightbase.setting.accessory.searchlight.SearchlightSettingFragment;
import com.dji.industry.pilot.flightbase.setting.accessory.speaker.SpeakerSettingFragment;
import com.dji.industry.pilot.flightbase.setting.battery.BatteryMenuFragment;
import com.dji.industry.pilot.flightbase.setting.common.CommonMenuFragment;
import com.dji.industry.pilot.flightbase.setting.flyc.FlycMenuFragment;
import com.dji.industry.pilot.flightbase.setting.gimbal.GimbalMenuFragment;
import com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment;
import com.dji.industry.pilot.flightbase.setting.omniperception.OmniPerceptionMenuFragment;
import com.dji.industry.pilot.flightbase.setting.payload.PayloadFragment;
import com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuFragment;
import com.dji.industry.pilot.flightbase.setting.rc.RCMenuFragment;
import com.dji.industry.pilot.flightbase.setting.rtk.RtkMenuFragment;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;

public class MenuFragmentFactory {
    public static final String dKW;
    public static final String dKX;
    public static final String dKY;
    public static final String dKZ;
    public static final String dLa;
    public static final String dLb;
    public static final String dLc;
    public static final String dLd;
    public static final String dLe;
    public static final String dLf;
    public static final String dLg;

    public static MenuFragment hb(String s) {
        if("FlycMenuFragment".equals(s)) {
            return new FlycMenuFragment();
        }
        if("GimbalMenuFragment".equals(s)) {
            return new GimbalMenuFragment();
        }
        if("RCMenuFragment".equals(s)) {
            return new RCMenuFragment();
        }
        if("PerceptionMenuFragment".equals(s)) {
            return ProductTypeUtils.Illllllllllllllll(GlobalParamsManager.getInstance().bNK()) ? new OmniPerceptionMenuFragment() : new PerceptionMenuFragment();
        }
        if("HDMenuFragment".equals(s)) {
            return new HDMenuFragment();
        }
        if("BatteryMenuFragment".equals(s)) {
            return new BatteryMenuFragment();
        }
        if("CommonMenuFragment".equals(s)) {
            return new CommonMenuFragment();
        }
        if("PayloadFragment".equals(s)) {
            return new PayloadFragment();
        }
        if("SpeakerSettingFragment".equals(s)) {
            AccessoryReporter.QQOOOOOOO("entry", "2");
            return new SpeakerSettingFragment();
        }
        if("SearchlightSettingFragment".equals(s)) {
            AccessoryReporter.QQOOOOOOO("entry", "2");
            return new SearchlightSettingFragment();
        }
        if("RtkMenuFragment".equals(s)) {
            return new RtkMenuFragment();
        }
        throw new IllegalArgumentException("Not support now.");
    }
}

