package dji.thirdparty.rx.internal.util;

import java.security.PrivilegedAction;

public final class PlatformDependent {
    private static final int ANDROID_API_VERSION;
    public static final int ANDROID_API_VERSION_IS_NOT_ANDROID;
    private static final boolean IS_ANDROID;

    static {
    }

    public static int getAndroidApiVersion() {
    }

    static ClassLoader getSystemClassLoader() {

        final class dji.thirdparty.rx.internal.util.PlatformDependent.1 implements PrivilegedAction {
            public ClassLoader run() {
            }

            @Override
            public Object run() {
            }
        }

    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean isAndroid() {
    }

    private static int resolveAndroidApiVersion() {
        try {
            return (int)(((Integer)Class.forName("android.os.Build$VERSION", true, PlatformDependent.getSystemClassLoader()).getField("SDK_INT").get(null)));
        }
        catch(Exception unused_ex) {
            return 0;
        }
    }
}

