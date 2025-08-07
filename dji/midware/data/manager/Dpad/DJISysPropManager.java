package dji.midware.data.manager.Dpad;

import android.content.Context;

public class DJISysPropManager {
    private static final String TAG;
    private static final String keA;
    private static final String keB;
    private static final String keC;
    private static final String keD;
    private static final String keE;
    private static final String keF;
    private static final String keG;
    private static final String keH;
    public static final int ket;
    public static final String keu;
    public static final String kev;
    private static final String kew;
    private static final String kex;
    private static final String kez;

    private static String IIlllllllll(String s, String s1) {
        String s2;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("getProp( key = ");
        stringBuilder0.append(s);
        stringBuilder0.append(", defaultValue=");
        stringBuilder0.append(s1);
        stringBuilder0.append(")");
        try {
            Class class0 = Class.forName("android.os.SystemProperties");
            s2 = (String)class0.getMethod("get", String.class, String.class).invoke(class0, s, s1);
        }
        catch(Exception exception0) {
            StringBuilder stringBuilder1 = new StringBuilder();
            stringBuilder1.append("getProp bus-error, ");
            stringBuilder1.append(exception0.getMessage());
            goto label_16;
        }
        s1 = s2;
    label_16:
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("getProp ");
        stringBuilder2.append(s);
        stringBuilder2.append(" = ");
        stringBuilder2.append(s1);
        return s1;
    }

    private static void LOGE(String s) {
    }

    private static boolean cU(Context context0) {
    }

    public static int getBoardVer() {
        return Integer.parseInt(DJISysPropManager.IIlllllllll("persist.board.version", "0"));
    }

    public static boolean getEnableGo4Fps() {
    }

    public static int getFps() {
    }

    public static boolean isVideoSocketClosed() {
    }

    private static boolean p(String s, String s1) {
    }

    public static void setCamFps(int v) {
        DJISysPropManager.p("dji.camera.fps", "" + v);
    }

    public static void setFps(int v) {
    }

    public static void setFpv(int v) {
    }

    public static void setFpvBroadcastState(String s) {
    }
}

