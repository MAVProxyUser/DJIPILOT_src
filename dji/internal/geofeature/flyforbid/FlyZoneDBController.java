package dji.internal.geofeature.flyforbid;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;

public class FlyZoneDBController {
    static class LazyHolder {
        private static final FlyZoneDBController INSTANCE;

        static {
        }

        static FlyZoneDBController access$000() {
        }
    }

    private static final String TAG;
    private Context context;
    private SharedPreferences.Editor editor;
    private SharedPreferences sharedPref;

    public void destroy() {
    }

    public static FlyZoneDBController getInstance() {
    }

    public void init(Context context0) {
    }
}

