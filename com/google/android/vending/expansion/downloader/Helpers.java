package com.google.android.vending.expansion.downloader;

import android.content.Context;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;

public class Helpers {
    private static final Pattern CONTENT_DISPOSITION_PATTERN;
    private static final String TAG;
    public static Random sRandom;

    static {
    }

    static void deleteFile(String s) {
    }

    public static boolean doesFileExist(Context context0, String s, long v, String s1, boolean z) {
        File file0 = new File(Helpers.generateSaveFileName(context0, s));
        if(file0.exists()) {
            if(file0.length() == v && (Helpers.getFileMD5(file0).equals(s1))) {
                return true;
            }
            if(z) {
                file0.delete();
            }
        }
        return false;
    }

    public static boolean doesFileExist(Context context0, String s, long v, boolean z) {
    }

    public static String generateSaveFileName(Context context0, String s) {
    }

    public static long getAvailableBytes(File file0) {
    }

    public static String getDownloadProgressPercent(long v, long v1) {
    }

    public static String getDownloadProgressString(long v, long v1) {
    }

    public static String getDownloadProgressStringNotification(long v, long v1) {
    }

    public static int getDownloaderStringResourceIDFromState(int v) {
    }

    public static String getExpansionAPKFileName(Context context0, boolean z, int v) {
    }

    public static String getFileMD5(File file0) {
    }

    public static File getFilesystemRoot(String s) {
    }

    public static String getSaveFilePath(Context context0) {
    }

    public static String getSpeedString(float f) {
    }

    public static String getTimeRemaining(long v) {
    }

    public static boolean isExternalMediaMounted() {
    }

    public static boolean isFilenameValid(String s) {
    }

    static String parseContentDisposition(String s) {
    }
}

