package com.secneo.apkwrapper;

import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class a {
    static final class com.secneo.apkwrapper.a.a {
        static void a(ClassLoader classLoader0, List list0, File file0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
            com.secneo.apkwrapper.a.a.b(classLoader0, list0, file0);
        }

        private static Object[] a(Object object0, ArrayList arrayList0, File file0) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        }

        private static void b(ClassLoader classLoader0, List list0, File file0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
        }
    }

    static final class b {
        static void a(ClassLoader classLoader0, List list0, File file0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
        }

        static Object[] a(Object object0, ArrayList arrayList0, File file0, ArrayList arrayList1) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        }

        private static void b(ClassLoader classLoader0, List list0, File file0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
        }

        private static Object[] b(Object object0, ArrayList arrayList0, File file0, ArrayList arrayList1) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            Method method0;
            try {
                method0 = a.a(object0, "makeDexElements", new Class[]{ArrayList.class, File.class, ArrayList.class});
            }
            catch(Exception unused_ex) {
                method0 = null;
            }
            if(method0 == null) {
                try {
                    method0 = a.a(object0, "makePathElements", new Class[]{List.class, File.class, List.class});
                }
                catch(Exception unused_ex) {
                }
            }
            return (Object[])method0.invoke(object0, arrayList0, file0, arrayList1);
        }
    }

    static final class c {
        static void a(ClassLoader classLoader0, List list0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, IOException {
        }

        private static void b(ClassLoader classLoader0, List list0) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, IOException {
        }
    }

    private static ArrayList a;

    static {
    }

    static Field a(Object object0, String s) throws NoSuchFieldException {
    }

    static Method a(Object object0, String s, Class[] arr_class) throws NoSuchMethodException {
    }

    private static void a(ClassLoader classLoader0, File file0, List list0, boolean z) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException {
    }

    private static void a(ClassLoader classLoader0, String s) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
    }

    public static void a(ClassLoader classLoader0, String s, String s1) {
    }

    public static void a(ClassLoader classLoader0, String s, String s1, boolean z) {
    }

    public static void a(Object object0) {
        try {
            ArrayList ex1 = new ArrayList();
            Field field0 = a.b(object0, "dexElements");
            Object[] arr_object = (Object[])field0.get(object0);
            for(int v = 0; v < arr_object.length; ++v) {
                Object object1 = arr_object[v];
                DexFile dexFile0 = (DexFile)a.b(object1, "dexFile").get(object1);
                if(dexFile0 != null) {
                    ex1.add(new File(dexFile0.getName()));
                    a.a.add(dexFile0);
                }
            }
            field0.set(object0, b.a(object0, ex1, null, new ArrayList()));
        }
        catch(Exception unused_ex) {
        }
    }

    static void a(Object object0, String s, Object[] arr_object) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        a.b(object0, s, arr_object);
    }

    static void a(Object object0, String s, Object[] arr_object, boolean z) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
    }

    private static Field b(Object object0, String s) throws NoSuchFieldException {
    }

    private static Method b(Object object0, String s, Class[] arr_class) throws NoSuchMethodException {
    }

    private static void b(Object object0, String s, Object[] arr_object) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
    }

    private static void b(Object object0, String s, Object[] arr_object, boolean z) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
    }
}

