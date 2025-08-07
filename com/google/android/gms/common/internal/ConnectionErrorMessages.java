package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.base.R.string;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;

public final class ConnectionErrorMessages {
    private static final SimpleArrayMap zaog;

    static {
        ConnectionErrorMessages.zaog = new SimpleArrayMap();
    }

    public static String getAppName(Context context0) {
    }

    public static String getDefaultNotificationChannelName(Context context0) {
        return context0.getResources().getString(string.common_google_play_services_notification_channel_name);
    }

    public static String getErrorDialogButtonMessage(Context context0, int v) {
    }

    public static String getErrorMessage(Context context0, int v) {
        Resources resources0 = context0.getResources();
        String s = ConnectionErrorMessages.getAppName(context0);
        switch(v) {
            case 1: {
                return resources0.getString(string.common_google_play_services_install_text, new Object[]{s});
            }
            case 2: {
                return DeviceProperties.isWearableWithoutPlayStore(context0) ? resources0.getString(string.common_google_play_services_wear_update_text) : resources0.getString(string.common_google_play_services_update_text, new Object[]{s});
            }
            case 3: {
                return resources0.getString(string.common_google_play_services_enable_text, new Object[]{s});
            }
            case 5: {
                return ConnectionErrorMessages.zaa(context0, "common_google_play_services_invalid_account_text", s);
            }
            case 7: {
                return ConnectionErrorMessages.zaa(context0, "common_google_play_services_network_error_text", s);
            }
            case 9: {
                return resources0.getString(string.common_google_play_services_unsupported_text, new Object[]{s});
            }
            case 16: {
                return ConnectionErrorMessages.zaa(context0, "common_google_play_services_api_unavailable_text", s);
            }
            case 17: {
                return ConnectionErrorMessages.zaa(context0, "common_google_play_services_sign_in_failed_text", s);
            }
            case 18: {
                return resources0.getString(string.common_google_play_services_updating_text, new Object[]{s});
            }
            case 20: {
                return ConnectionErrorMessages.zaa(context0, "common_google_play_services_restricted_profile_text", s);
            }
            default: {
                return resources0.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue, new Object[]{s});
            }
        }
    }

    public static String getErrorNotificationMessage(Context context0, int v) {
    }

    public static String getErrorNotificationTitle(Context context0, int v) {
        String s = v == 6 ? ConnectionErrorMessages.zaa(context0, "common_google_play_services_resolution_required_title") : ConnectionErrorMessages.getErrorTitle(context0, v);
        return s == null ? context0.getResources().getString(string.common_google_play_services_notification_ticker) : s;
    }

    public static String getErrorTitle(Context context0, int v) {
    }

    private static String zaa(Context context0, String s) {
        SimpleArrayMap simpleArrayMap0 = ConnectionErrorMessages.zaog;
        synchronized(simpleArrayMap0) {
            String s1 = (String)ConnectionErrorMessages.zaog.get(s);
            if(s1 != null) {
                return s1;
            }
            Resources resources0 = GooglePlayServicesUtil.getRemoteResource(context0);
            if(resources0 == null) {
                return null;
            }
            int v = resources0.getIdentifier(s, "string", "com.google.android.gms");
            if(v == 0) {
                String s2 = String.valueOf(s);
                Log.w("GoogleApiAvailability", (s2.length() == 0 ? new String("Missing resource: ") : "Missing resource: " + s2));
                return null;
            }
            String s3 = resources0.getString(v);
            if(TextUtils.isEmpty(s3)) {
                String s4 = String.valueOf(s);
                Log.w("GoogleApiAvailability", (s4.length() == 0 ? new String("Got empty resource: ") : "Got empty resource: " + s4));
                return null;
            }
            ConnectionErrorMessages.zaog.put(s, s3);
            return s3;
        }
    }

    private static String zaa(Context context0, String s, String s1) {
    }
}

