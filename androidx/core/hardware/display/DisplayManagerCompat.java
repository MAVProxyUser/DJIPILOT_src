package androidx.core.hardware.display;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build.VERSION;
import android.view.Display;
import android.view.WindowManager;
import java.util.WeakHashMap;

public final class DisplayManagerCompat {
    public static final String DISPLAY_CATEGORY_PRESENTATION;
    private static final WeakHashMap SV;
    private final Context mContext;

    static {
    }

    private DisplayManagerCompat(Context context0) {
    }

    public Display getDisplay(int v) {
    }

    public Display[] getDisplays() {
        return Build.VERSION.SDK_INT < 17 ? new Display[]{((WindowManager)this.mContext.getSystemService("window")).getDefaultDisplay()} : ((DisplayManager)this.mContext.getSystemService("display")).getDisplays();
    }

    public Display[] getDisplays(String s) {
    }

    public static DisplayManagerCompat getInstance(Context context0) {
        WeakHashMap weakHashMap0 = DisplayManagerCompat.SV;
        synchronized(weakHashMap0) {
            DisplayManagerCompat displayManagerCompat0 = (DisplayManagerCompat)DisplayManagerCompat.SV.get(context0);
            if(displayManagerCompat0 == null) {
                displayManagerCompat0 = new DisplayManagerCompat(context0);
                DisplayManagerCompat.SV.put(context0, displayManagerCompat0);
            }
            return displayManagerCompat0;
        }
    }
}

