package com.dji.industry.pandora.utils;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NativeLibraryUtil {
    static final class V14 {
        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
        }
    }

    static final class V23 {
        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
        }
    }

    static final class V25 {
        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
            Object object0 = NativeLibraryUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(classLoader0, "pathList").get(classLoader0);
            List list0 = (List)NativeLibraryUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, "nativeLibraryDirectories").get(object0);
            if(list0 == null) {
                list0 = new ArrayList(2);
            }
            Iterator iterator0 = list0.iterator();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                if(!file0.equals(((File)object1))) {
                    continue;
                }
                iterator0.remove();
                break;
            }
            list0.add(0, file0);
            List list1 = (List)NativeLibraryUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, "systemNativeLibraryDirectories").get(object0);
            if(list1 == null) {
                list1 = new ArrayList(2);
            }
            ArrayList arrayList0 = new ArrayList(list0.size() + list1.size() + 1);
            arrayList0.addAll(list0);
            arrayList0.addAll(list1);
            Object[] arr_object = (Object[])NativeLibraryUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, "makePathElements", new Class[]{List.class}).invoke(object0, arrayList0);
            NativeLibraryUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, "nativeLibraryPathElements").set(object0, arr_object);
        }
    }

    static final class V4 {
        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
            String s = file0.getPath();
            Field field0 = NativeLibraryUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(classLoader0, "libPath");
            String[] arr_s = ((String)field0.get(classLoader0)).split(":");
            StringBuilder stringBuilder0 = new StringBuilder(s);
            for(int v = 0; v < arr_s.length; ++v) {
                String s1 = arr_s[v];
                if(s1 != null && !s.equals(s1)) {
                    stringBuilder0.append(':');
                    stringBuilder0.append(s1);
                }
            }
            field0.set(classLoader0, stringBuilder0.toString());
            Field field1 = NativeLibraryUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(classLoader0, "libraryPathElements");
            List list0 = (List)field1.get(classLoader0);
            Iterator iterator0 = list0.iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                if(!s.equals(((String)object0))) {
                    continue;
                }
                iterator0.remove();
                break;
            }
            list0.add(0, s);
            field1.set(classLoader0, list0);
        }
    }

    private static final String TAG;

    static Field Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) throws NoSuchFieldException {
    }

    static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, Class[] arr_class) throws NoSuchMethodException {
    }

    private static Field Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) throws NoSuchFieldException {
    }

    private static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, Class[] arr_class) throws NoSuchMethodException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClassLoader classLoader0, File file0) throws Throwable {
    }
}

