package com.dji.industry.pilot.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

public final class AppLanguageUtils {
    private static final String gCJ;
    private static Locale gCK;
    public static final AppLanguageUtils gCL;

    static {
    }

    public final Context Illlllll(Context context0) {
    }

    public final void Kkkkkkkkkkkkkkkkkk(Activity activity0) {
    }

    public final SupportLanguages Mmmmmmm(Context context0) {
    }

    public final ArrayList Mmmmmmmm(Context context0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        ArrayList arrayList0 = new ArrayList();
        SupportLanguages[] arr_supportLanguages = SupportLanguages.values();
        for(int v = 0; v < arr_supportLanguages.length; ++v) {
            SupportLanguages supportLanguages0 = arr_supportLanguages[v];
            arrayList0.add(context0.getResources().getString(supportLanguages0.getStrRes()));
        }
        return arrayList0;
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0) {
    }

    private final Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Locale locale0) {
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, Locale locale0) {
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, SupportLanguages supportLanguages0) {
        SharedPreferencesUtil.putString("SP_APP_LANGUAGE_KEY", supportLanguages0.toString(), false);
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Locale locale0) {
        Resources resources0 = context0.getResources();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(resources0, "context.getResources()");
        Configuration configuration0 = resources0.getConfiguration();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(configuration0, "resources.getConfiguration()");
        if(Build.VERSION.SDK_INT >= 17) {
            configuration0.setLocale(locale0);
        }
        else {
            configuration0.locale = locale0;
        }
        DisplayMetrics displayMetrics0 = resources0.getDisplayMetrics();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(displayMetrics0, "resources.getDisplayMetrics()");
        resources0.updateConfiguration(configuration0, displayMetrics0);
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Activity activity0) {
    }

    public final Locale bNa() {
    }
}

