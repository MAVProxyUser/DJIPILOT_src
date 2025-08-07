package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.domain.model.UpgradeRequest;
import java.util.Locale;

public class AppUpgradeUtils {
    private static final String APP_KEY;
    private static final String gCM;
    private static final String gCN;

    public static UpgradeRequest bNb() {
    }

    private static String getLanguage() {
        Locale locale0 = Locale.getDefault();
        String s = locale0.getLanguage().toLowerCase();
        if(("zh".equals(s)) && ("cn".equals(locale0.getCountry().toLowerCase()))) {
            return "zh_cn";
        }
        return "ja".equals(s) ? "ja_japanese" : "en_us";
    }
}

