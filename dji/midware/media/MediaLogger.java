package dji.midware.media;

import android.util.Log;
import dji.log.DJILogHelper;
import dji.midware.media.metadata.VideoMetadataManager;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MediaLogger {
    private static boolean DEBUG;
    private static String TAG;
    private static MediaLogger kRZ;
    private FileWriter kSa;
    private BufferedWriter kSb;

    static {
    }

    private MediaLogger() {
        this.kSa = null;
        this.kSb = null;
        try {
            this.kSa = new FileWriter(VideoMetadataManager.dBQ() + "MediaLogger.log");
            this.kSb = new BufferedWriter(this.kSa);
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
        }
    }

    public static void A(String s, String s1) {
    }

    public static void B(String s, String s1) {
    }

    public static void C(String s, String s1) {
    }

    public static String Wwwwwwwwwwwwwwww(Exception exception0) {
    }

    public static void Wwwwwwwwwwwwwwwww(Exception exception0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Exception exception0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Exception exception0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Exception exception0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Exception exception0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, String s1) {
    }

    public static void d(String s, String s1) {
    }

    private static MediaLogger dBb() {
        if(MediaLogger.kRZ == null) {
            MediaLogger.kRZ = new MediaLogger();
        }
        return MediaLogger.kRZ;
    }

    public static void e(String s, String s1) {
    }

    public static void i(String s, String s1) {
    }

    public void onDestroy() {
    }

    public static void yQ(String s) {
        DJILogHelper.getInstance().LOGD(MediaLogger.TAG, s, false, true);
        if(MediaLogger.DEBUG) {
            Log.i(MediaLogger.TAG, s);
        }
    }

    public static void z(String s, String s1) {
    }
}

