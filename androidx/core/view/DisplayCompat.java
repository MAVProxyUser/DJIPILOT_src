package androidx.core.view;

import android.content.Context;
import android.graphics.Point;
import android.os.Build.VERSION;
import android.view.Display.Mode;
import android.view.Display;
import java.util.ArrayList;

public final class DisplayCompat {
    public static final class ModeCompat {
        private final Display.Mode WW;
        private final Point WX;
        private final boolean WY;

        ModeCompat(Point point0) {
        }

        ModeCompat(Display.Mode display$Mode0, boolean z) {
        }

        public int getPhysicalHeight() {
        }

        public int getPhysicalWidth() {
        }

        public Display.Mode hg() {
        }

        public boolean hh() {
        }
    }

    private static final int WU;
    private static final int WV;

    private static String Kkkkkkkkkkkkkk(String s) {
    }

    private static Point Kkkkkkkkkkkkkkk(String s) throws NumberFormatException {
    }

    private static boolean Kkkkkkkkkkkkkkkkkk(Context context0) {
    }

    private static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Display display0) {
        Point point0 = Build.VERSION.SDK_INT >= 28 ? DisplayCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("vendor.display-size", display0) : DisplayCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("sys.display-size", display0);
        if(point0 != null) {
            return point0;
        }
        if(DisplayCompat.Kkkkkkkkkkkkkkkkkk(context0)) {
            return new Point(0xF00, 0x870);
        }
        Point point1 = new Point();
        if(Build.VERSION.SDK_INT >= 23) {
            Display.Mode display$Mode0 = display0.getMode();
            point1.x = display$Mode0.getPhysicalWidth();
            point1.y = display$Mode0.getPhysicalHeight();
            return point1;
        }
        if(Build.VERSION.SDK_INT >= 17) {
            display0.getRealSize(point1);
            return point1;
        }
        display0.getSize(point1);
        return point1;
    }

    private static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Display display0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Display.Mode display$Mode0, Point point0) {
    }

    public static ModeCompat[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Display display0) {
        Point point0 = DisplayCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, display0);
        if(Build.VERSION.SDK_INT >= 23) {
            Display.Mode[] arr_display$Mode = display0.getSupportedModes();
            ArrayList arrayList0 = new ArrayList(arr_display$Mode.length);
            int v1 = 0;
            for(int v = 0; v < arr_display$Mode.length; ++v) {
                if(DisplayCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_display$Mode[v], point0)) {
                    arrayList0.add(v, new ModeCompat(arr_display$Mode[v], true));
                    v1 = 1;
                }
                else {
                    arrayList0.add(v, new ModeCompat(arr_display$Mode[v], false));
                }
            }
            if(v1 == 0) {
                arrayList0.add(new ModeCompat(point0));
            }
            return (ModeCompat[])arrayList0.toArray(new ModeCompat[0]);
        }
        return new ModeCompat[]{new ModeCompat(point0)};
    }

    private static boolean isTv(Context context0) {
    }
}

