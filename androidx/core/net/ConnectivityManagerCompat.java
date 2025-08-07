package androidx.core.net;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build.VERSION;

public final class ConnectivityManagerCompat {
    public @interface RestrictBackgroundStatus {
    }

    public static final int RESTRICT_BACKGROUND_STATUS_DISABLED;
    public static final int RESTRICT_BACKGROUND_STATUS_ENABLED;
    public static final int RESTRICT_BACKGROUND_STATUS_WHITELISTED;

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectivityManager connectivityManager0) {
    }

    public static NetworkInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectivityManager connectivityManager0, Intent intent0) {
        NetworkInfo networkInfo0 = (NetworkInfo)intent0.getParcelableExtra("networkInfo");
        return networkInfo0 == null ? null : connectivityManager0.getNetworkInfo(networkInfo0.getType());
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectivityManager connectivityManager0) {
        if(Build.VERSION.SDK_INT >= 16) {
            return connectivityManager0.isActiveNetworkMetered();
        }
        NetworkInfo networkInfo0 = connectivityManager0.getActiveNetworkInfo();
        if(networkInfo0 == null) {
            return true;
        }
        switch(networkInfo0.getType()) {
            case 0: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                return true;
            }
            case 1: 
            case 7: 
            case 9: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
}

