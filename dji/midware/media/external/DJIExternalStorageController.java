package dji.midware.media.external;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.documentfile.provider.DocumentFile;
import dji.midware.util.DjiSharedPreferencesManager;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class DJIExternalStorageController {
    public static class ExternalStorageEvent {
        public @interface EventAction {
        }

        public static final int kTZ;
        public static final int kUa;
        public static final int kUb;
        public static final int kUc;
        public static final int kUd;
        public static final int kUe;
        public static final int kUf;
        private final int kUg;

        public ExternalStorageEvent(int v) {
            this.kUg = v;
        }

        public int dBG() {
        }
    }

    public static class ExternalStorageInfo {
        public final int kUh;
        public final Uri uri;

        public ExternalStorageInfo(Uri uri0, int v) {
        }
    }

    static final class Holder {
        private static final DJIExternalStorageController kUi;

        static {
        }
    }

    public static class SdCardBroadcastReceiver extends BroadcastReceiver {
        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

    public static final boolean DEBUG;
    private static final String TAG;
    private static boolean kMQ;
    private static final String kTU;
    private static final String kTV;
    private static final String kTW;
    private String kTX;
    private Context mContext;

    static {
    }

    public static String Illlllllllllllllllllllllll(File file0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(Uri uri0) {
        DjiSharedPreferencesManager.Wwwwwwww(this.mContext, "global_tree_uri_saf", (uri0 == null ? "" : uri0.toString()));
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0) {
        if(documentFile0 == null) {
            return null;
        }
        if(documentFile0.isDirectory()) {
            return documentFile0.getName();
        }
        String[] arr_s = documentFile0.getName().split("\\.");
        if(arr_s.length <= 2) {
            return arr_s[0];
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < arr_s.length - 1; ++v) {
            stringBuilder0.append(arr_s[v]);
            stringBuilder0.append((v == arr_s.length - 2 ? "" : "."));
        }
        return stringBuilder0.toString();
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0) {
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0, String s) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0) {
    }

    public static DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0, String s) {
    }

    public static DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0, String s, String s1) {
        if(documentFile0 != null && (documentFile0.exists()) && (documentFile0.isDirectory())) {
            DocumentFile documentFile1 = documentFile0.Kkkkkkkkkk(s1);
            return documentFile1 != null && (documentFile1.exists()) ? documentFile1 : documentFile0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1);
        }
        return null;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, DocumentFile documentFile0, boolean z) throws IOException {
    }

    public static boolean cV(Context context0) {
    }

    private void dBB() {
    }

    public String dBC() {
    }

    public boolean dBD() {
    }

    public boolean dBE() {
    }

    public Uri dBF() {
    }

    public static Context getContext() {
    }

    public static DJIExternalStorageController getInstance() {
        return Holder.kUi;
    }

    public void init(Context context0) {

        class dji.midware.media.external.DJIExternalStorageController.1 implements Runnable {
            final DJIExternalStorageController kTY;

            dji.midware.media.external.DJIExternalStorageController.1(DJIExternalStorageController dJIExternalStorageController0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private static void logd(String s) {
    }

    static boolean uL(boolean z) {
        DJIExternalStorageController.kMQ = z;
        return z;
    }

    static void yT(String s) {
    }
}

