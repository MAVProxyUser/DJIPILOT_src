package com.dji.industry.pilot.flightbase.setting.center.attr;

import android.view.View;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public abstract class SettingDataType extends Enum {
    public static final enum SettingDataType MULTI_RC;
    String attrType;
    private static final SettingDataType[] dPT;

    static {
    }

    private SettingDataType(String s, int v, String s1) {
    }

    SettingDataType(String s, int v, String s1, com.dji.industry.pilot.flightbase.setting.center.attr.SettingDataType.1 settingDataType$10) {
        this(s, v, s1);
    }

    public abstract void apply(View arg1, String arg2);

    public String getAttrType() {
    }

    public static SettingDataType valueOf(String s) {
    }

    public static SettingDataType[] values() {
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.dji.industry.pilot.flightbase.setting.center.attr.SettingDataType.1 extends SettingDataType {
        com.dji.industry.pilot.flightbase.setting.center.attr.SettingDataType.1(String s, int v, String s1) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.center.attr.SettingDataType
        public void apply(View view0, String s) {
        }

        public static void lambda$XkCED1N77Wu5f68Q4z04Zw0JOAw(View view0, String s) {
        }
    }

}

