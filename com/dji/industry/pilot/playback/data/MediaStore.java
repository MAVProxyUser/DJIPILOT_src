package com.dji.industry.pilot.playback.data;

import android.content.Context;
import android.os.Environment;
import java.io.File;

public class MediaStore {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MediaFolder extends Enum {
        public static final enum MediaFolder PHOTO_ORG;
        private static final MediaFolder[] geu;
        private String mPath;

        static {
        }

        private MediaFolder(String s, int v, String s1) {
        }

        public String getPath() {
        }

        public static MediaFolder valueOf(String s) {
            return (MediaFolder)Enum.valueOf(MediaFolder.class, s);
        }

        public static MediaFolder[] values() {
        }
    }

    public static String Kkkkkkkkkkkkkkk(Context context0, String s) {
    }

    public static boolean Kkkkkkkkkkkkkkkk(Context context0, String s) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0) {
    }

    public static File Xxxxxxxx(Context context0) {
    }

    public static File Xxxxxxxxx(Context context0) {
    }

    public static String Xxxxxxxxxx(Context context0) {
        return Environment.getExternalStorageDirectory() + "/DJI/" + "com.dji.industry.pilot";
    }
}

