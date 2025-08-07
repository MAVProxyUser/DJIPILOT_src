package com.dji.industry.pandora.uikit.materialdialogs.prefs;

import android.content.Context;
import android.preference.Preference;
import android.preference.PreferenceManager.OnActivityDestroyListener;
import android.preference.PreferenceManager;
import android.util.AttributeSet;
import java.lang.reflect.Method;

class PrefUtil {
    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Preference preference0, PreferenceManager.OnActivityDestroyListener preferenceManager$OnActivityDestroyListener0) {
        try {
            PreferenceManager preferenceManager0 = preference0.getPreferenceManager();
            Method method0 = preferenceManager0.getClass().getDeclaredMethod("unregisterOnActivityDestroyListener", PreferenceManager.OnActivityDestroyListener.class);
            method0.setAccessible(true);
            method0.invoke(preferenceManager0, preferenceManager$OnActivityDestroyListener0);
        }
        catch(Exception unused_ex) {
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Preference preference0, AttributeSet attributeSet0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Preference preference0, PreferenceManager.OnActivityDestroyListener preferenceManager$OnActivityDestroyListener0) {
    }
}

