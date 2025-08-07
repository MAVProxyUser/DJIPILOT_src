package androidx.multidex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build.VERSION;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexClassLoader;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class MultiDex {
    static final class V14 {
        interface ElementConstructor {
            Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File arg1, DexFile arg2) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException, IOException;
        }

        static class ICSElementConstructor implements ElementConstructor {
            private final Constructor avR;

            ICSElementConstructor(Class class0) throws SecurityException, NoSuchMethodException {
            }

            @Override  // androidx.multidex.MultiDex$V14$ElementConstructor
            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, DexFile dexFile0) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException, IOException {
            }
        }

        static class JBMR11ElementConstructor implements ElementConstructor {
            private final Constructor avR;

            JBMR11ElementConstructor(Class class0) throws SecurityException, NoSuchMethodException {
            }

            @Override  // androidx.multidex.MultiDex$V14$ElementConstructor
            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, DexFile dexFile0) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
            }
        }

        static class JBMR2ElementConstructor implements ElementConstructor {
            private final Constructor avR;

            JBMR2ElementConstructor(Class class0) throws SecurityException, NoSuchMethodException {
            }

            @Override  // androidx.multidex.MultiDex$V14$ElementConstructor
            public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, DexFile dexFile0) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
            }
        }

        private static final int avP;
        private final ElementConstructor avQ;

        static {
        }

        private Object[] Wwwwwwwwwwwwwwwwwwww(List list0) throws IOException, SecurityException, IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
        }

        private static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(File file0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, List list0) throws IOException, SecurityException, IllegalArgumentException, ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchFieldException {
        }
    }

    static final class V19 {
        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, List list0, File file0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException {
        }

        private static Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0, File file0, ArrayList arrayList1) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        }
    }

    static final class V4 {
        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, List list0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, IOException {
        }
    }

    static final String TAG;
    private static final String avF;
    private static final String avG;
    private static final String avH;
    private static final int avI;
    private static final int avJ;
    private static final int avK;
    private static final int avL;
    private static final String avM;
    private static final Set avN;
    private static final boolean avO;

    static {
    }

    static boolean Illllllllllllllllllllll(String s) {
    }

    private static void Kkkkkkk(Context context0) throws Exception {
    }

    private static ApplicationInfo Kkkkkkkk(Context context0) {
    }

    private static ClassLoader Kkkkkkkkk(Context context0) {
        ClassLoader classLoader0;
        try {
            classLoader0 = context0.getClassLoader();
        }
        catch(RuntimeException runtimeException0) {
            Log.w("MultiDex", "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", runtimeException0);
            return null;
        }
        if(Build.VERSION.SDK_INT >= 14) {
            if(!(classLoader0 instanceof BaseDexClassLoader)) {
                Log.e("MultiDex", "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching.");
                return null;
            }
            return classLoader0;
        }
        if(!(classLoader0 instanceof DexClassLoader) && !(classLoader0 instanceof PathClassLoader)) {
            Log.e("MultiDex", "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching.");
            return null;
        }
        return classLoader0;
    }

    public static void Kkkkkkkkkk(Context context0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0) throws IOException {
    }

    static Field Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) throws NoSuchFieldException {
    }

    private static Field Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) throws NoSuchFieldException {
    }

    static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, Class[] arr_class) throws NoSuchMethodException {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, Object[] arr_object) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        MultiDex.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s, arr_object);
    }

    private static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, String s) throws IOException {
        File file1 = new File(file0, "code_cache");
        try {
            MultiDex.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(file1);
        }
        catch(IOException unused_ex) {
            file1 = new File(context0.getFilesDir(), "code_cache");
            MultiDex.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(file1);
        }
        File file2 = new File(file1, s);
        MultiDex.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(file2);
        return file2;
    }

    private static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, Class[] arr_class) throws NoSuchMethodException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Context context1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, File file0, File file1, String s, String s1, boolean z) throws IOException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, SecurityException, ClassNotFoundException, InstantiationException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0, List list0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException, SecurityException, ClassNotFoundException, InstantiationException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, Object[] arr_object) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
    }
}

