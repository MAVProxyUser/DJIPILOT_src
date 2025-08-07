package com.google.firebase.crashlytics.internal.common;

import android.app.Activity;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import android.view.View;
import com.google.firebase.crashlytics.internal.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;

public class CommonUtils {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Architecture extends Enum {
        private static final Architecture[] $VALUES;
        public static final enum Architecture ARM64;
        public static final enum Architecture ARMV6;
        public static final enum Architecture ARMV7;
        public static final enum Architecture ARMV7S;
        public static final enum Architecture ARM_UNKNOWN;
        public static final enum Architecture PPC;
        public static final enum Architecture PPC64;
        public static final enum Architecture UNKNOWN;
        public static final enum Architecture X86_32;
        public static final enum Architecture X86_64;
        private static final Map matcher;

        static {
            Architecture.X86_32 = new Architecture("X86_32", 0);
            Architecture.X86_64 = new Architecture("X86_64", 1);
            Architecture.ARM_UNKNOWN = new Architecture("ARM_UNKNOWN", 2);
            Architecture.PPC = new Architecture("PPC", 3);
            Architecture.PPC64 = new Architecture("PPC64", 4);
            Architecture.ARMV6 = new Architecture("ARMV6", 5);
            Architecture.ARMV7 = new Architecture("ARMV7", 6);
            Architecture.UNKNOWN = new Architecture("UNKNOWN", 7);
            Architecture.ARMV7S = new Architecture("ARMV7S", 8);
            Architecture.ARM64 = new Architecture("ARM64", 9);
            Architecture.$VALUES = new Architecture[]{Architecture.X86_32, Architecture.X86_64, Architecture.ARM_UNKNOWN, Architecture.PPC, Architecture.PPC64, Architecture.ARMV6, Architecture.ARMV7, Architecture.UNKNOWN, Architecture.ARMV7S, Architecture.ARM64};
            Architecture.matcher = new HashMap(4);
            Architecture.matcher.put("armeabi-v7a", Architecture.ARMV7);
            Architecture.matcher.put("armeabi", Architecture.ARMV6);
            Architecture.matcher.put("arm64-v8a", Architecture.ARM64);
            Architecture.matcher.put("x86", Architecture.X86_32);
        }

        private Architecture(String s, int v) {
        }

        static Architecture getValue() {
            String s = Build.CPU_ABI;
            if(TextUtils.isEmpty(s)) {
                Logger.getLogger().d("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return Architecture.UNKNOWN;
            }
            Architecture commonUtils$Architecture0 = (Architecture)Architecture.matcher.get(s.toLowerCase(Locale.US));
            return commonUtils$Architecture0 == null ? Architecture.UNKNOWN : commonUtils$Architecture0;
        }

        public static Architecture valueOf(String s) {
            return (Architecture)Enum.valueOf(Architecture.class, s);
        }

        public static Architecture[] values() {
            return (Architecture[])Architecture.$VALUES.clone();
        }
    }

    static final int BYTES_IN_A_GIGABYTE;
    static final int BYTES_IN_A_KILOBYTE;
    static final int BYTES_IN_A_MEGABYTE;
    private static final boolean CLS_TRACE_DEFAULT;
    private static final String CLS_TRACE_PREFERENCE_NAME;
    public static final int DEVICE_STATE_BETAOS;
    public static final int DEVICE_STATE_COMPROMISEDLIBRARIES;
    public static final int DEVICE_STATE_DEBUGGERATTACHED;
    public static final int DEVICE_STATE_ISSIMULATOR;
    public static final int DEVICE_STATE_JAILBROKEN;
    public static final int DEVICE_STATE_VENDORINTERNAL;
    public static final Comparator FILE_MODIFIED_COMPARATOR;
    private static final String GOOGLE_SDK;
    private static final char[] HEX_VALUES;
    static final String LEGACY_MAPPING_FILE_ID_RESOURCE_NAME;
    public static final String LEGACY_SHARED_PREFS_NAME;
    private static final String LOG_PRIORITY_NAME_ASSERT;
    private static final String LOG_PRIORITY_NAME_DEBUG;
    private static final String LOG_PRIORITY_NAME_ERROR;
    private static final String LOG_PRIORITY_NAME_INFO;
    private static final String LOG_PRIORITY_NAME_UNKNOWN;
    private static final String LOG_PRIORITY_NAME_VERBOSE;
    private static final String LOG_PRIORITY_NAME_WARN;
    static final String MAPPING_FILE_ID_RESOURCE_NAME;
    private static final String SDK;
    private static final String SHA1_INSTANCE;
    private static final String SHA256_INSTANCE;
    public static final String SHARED_PREFS_NAME;
    private static final long UNCALCULATED_TOTAL_RAM;
    private static final String UNITY_EDITOR_VERSION;
    private static Boolean clsTrace;
    private static long totalRamInBytes;

    static {
    }

    public static long calculateFreeRamInBytes(Context context0) {
    }

    public static long calculateUsedDiskSpaceInBytes(String s) {
        StatFs statFs0 = new StatFs(s);
        long v = (long)statFs0.getBlockSize();
        return ((long)statFs0.getBlockCount()) * v - v * ((long)statFs0.getAvailableBlocks());
    }

    public static boolean canTryConnection(Context context0) {
    }

    public static boolean checkPermission(Context context0, String s) {
        return context0.checkCallingOrSelfPermission(s) == 0;
    }

    public static void closeOrLog(Closeable closeable0, String s) {
    }

    public static void closeQuietly(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
                return;
            }
            catch(RuntimeException runtimeException0) {
                throw runtimeException0;
            }
            catch(Exception unused_ex) {
                return;
            }
        }
    }

    static long convertMemInfoToBytes(String s, String s1, int v) {
    }

    public static void copyStream(InputStream inputStream0, OutputStream outputStream0, byte[] arr_b) throws IOException {
    }

    public static Cipher createCipher(int v, String s) throws InvalidKeyException {
    }

    public static String createInstanceIdFrom(String[] arr_s) {
    }

    public static byte[] dehexify(String s) {
    }

    public static String extractFieldFromSystemFile(File file0, String s) {
    }

    public static void finishAffinity(Activity activity0, int v) {
    }

    public static void finishAffinity(Context context0, int v) {
    }

    public static void flushOrLog(Flushable flushable0, String s) {
    }

    public static String getAppIconHashOrNull(Context context0) {
    }

    public static int getAppIconResourceId(Context context0) {
    }

    public static ActivityManager.RunningAppProcessInfo getAppProcessInfo(String s, Context context0) {
    }

    public static boolean getBooleanResourceValue(Context context0, String s, boolean z) {
    }

    public static int getCpuArchitectureInt() {
    }

    public static int getDeviceState(Context context0) {
        int v = CommonUtils.isEmulator(context0) ? 1 : 0;
        if(CommonUtils.isRooted(context0)) {
            v |= 2;
        }
        return CommonUtils.isDebuggerAttached() ? v | 4 : v;
    }

    public static SharedPreferences getLegacySharedPrefs(Context context0) {
        return context0.getSharedPreferences("com.crashlytics.prefs", 0);
    }

    public static String getMappingFileId(Context context0) {
        int v = CommonUtils.getResourcesIdentifier(context0, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if(v == 0) {
            v = CommonUtils.getResourcesIdentifier(context0, "com.crashlytics.android.build_id", "string");
        }
        return v == 0 ? null : context0.getResources().getString(v);
    }

    public static boolean getProximitySensorEnabled(Context context0) {
        return CommonUtils.isEmulator(context0) ? false : ((SensorManager)context0.getSystemService("sensor")).getDefaultSensor(8) != null;
    }

    public static String getResourcePackageName(Context context0) {
    }

    public static int getResourcesIdentifier(Context context0, String s, String s1) {
    }

    public static SharedPreferences getSharedPrefs(Context context0) {
    }

    public static String getStringsFileValue(Context context0, String s) {
    }

    public static long getTotalRamInBytes() {
        long v1;
        Class class0 = CommonUtils.class;
        synchronized(class0) {
            if(CommonUtils.totalRamInBytes == -1L) {
                long v = 0L;
                String s = CommonUtils.extractFieldFromSystemFile(new File("/proc/meminfo"), "MemTotal");
                if(!TextUtils.isEmpty(s)) {
                    String s1 = s.toUpperCase(Locale.US);
                    try {
                        if(s1.endsWith("KB")) {
                            v = CommonUtils.convertMemInfoToBytes(s1, "KB", 0x400);
                        }
                        else if(s1.endsWith("MB")) {
                            v = CommonUtils.convertMemInfoToBytes(s1, "MB", 0x100000);
                        }
                        else if(s1.endsWith("GB")) {
                            v = CommonUtils.convertMemInfoToBytes(s1, "GB", 0x40000000);
                        }
                        else {
                            Logger.getLogger().d("Unexpected meminfo format while computing RAM: " + s1);
                        }
                    }
                    catch(NumberFormatException numberFormatException0) {
                        Logger.getLogger().e("Unexpected meminfo format while computing RAM: " + s1, numberFormatException0);
                    }
                }
                CommonUtils.totalRamInBytes = v;
            }
            v1 = CommonUtils.totalRamInBytes;
        }
        return v1;
    }

    private static String hash(InputStream inputStream0, String s) {
        try {
            MessageDigest messageDigest0 = MessageDigest.getInstance(s);
            byte[] arr_b = new byte[0x400];
            while(true) {
                int v = inputStream0.read(arr_b);
                if(v == -1) {
                    break;
                }
                messageDigest0.update(arr_b, 0, v);
            }
            return CommonUtils.hexify(messageDigest0.digest());
        }
        catch(Exception exception0) {
            Logger.getLogger().e("Could not calculate hash for app icon.", exception0);
            return "";
        }
    }

    private static String hash(String s, String s1) {
    }

    private static String hash(byte[] arr_b, String s) {
    }

    public static String hexify(byte[] arr_b) {
    }

    public static void hideKeyboard(Context context0, View view0) {
    }

    public static boolean isAppDebuggable(Context context0) {
    }

    public static boolean isClsTrace(Context context0) {
    }

    public static boolean isDebuggerAttached() {
        return (Debug.isDebuggerConnected()) || (Debug.waitingForDebugger());
    }

    public static boolean isEmulator(Context context0) {
    }

    public static boolean isLoggingEnabled(Context context0) {
    }

    public static boolean isNullOrEmpty(String s) {
        return s == null || s.length() == 0;
    }

    public static boolean isRooted(Context context0) {
        boolean z = CommonUtils.isEmulator(context0);
        if(!z && Build.TAGS != null && (Build.TAGS.contains("test-keys"))) {
            return true;
        }
        return new File("/system/app/Superuser.apk").exists() ? true : !z && (new File("/system/xbin/su").exists());
    }

    public static void logControlled(Context context0, int v, String s, String s1) {
    }

    public static void logControlled(Context context0, String s) {
    }

    public static void logControlledError(Context context0, String s, Throwable throwable0) {
        if(CommonUtils.isClsTrace(context0)) {
            Logger.getLogger().e(s);
        }
    }

    public static String logPriorityToString(int v) {
    }

    public static void openKeyboard(Context context0, View view0) {
    }

    public static String padWithZerosToMaxIntWidth(int v) {
        if(v >= 0) {
            return String.format(Locale.US, "%1$10s", v).replace(' ', '0');
        }
        throw new IllegalArgumentException("value must be zero or greater");
    }

    public static String resolveUnityEditorVersion(Context context0) {
    }

    public static String sha1(InputStream inputStream0) {
    }

    public static String sha1(String s) {
    }

    public static String sha256(String s) {
    }

    public static String streamToString(InputStream inputStream0) throws IOException {
    }

    public static boolean stringsEqualIncludingNull(String s, String s1) {
    }

    class com.google.firebase.crashlytics.internal.common.CommonUtils.1 implements Comparator {
        public int compare(File file0, File file1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}

