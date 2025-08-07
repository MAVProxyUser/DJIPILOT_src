package dji.thirdparty.afinal.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Date;

public class FieldUtils {
    public static final ThreadLocal SDF;

    static {
    }

    public static Method getBooleanFieldGetMethod(Class class0, String s) {
    }

    public static Method getBooleanFieldSetMethod(Class class0, Field field0) {
    }

    public static String getColumnByField(Field field0) {
    }

    public static Field getFieldByColumnName(Class class0, String s) {
    }

    public static Field getFieldByName(Class class0, String s) {
        return s == null ? null : class0.getDeclaredField(s);
    }

    public static Method getFieldGetMethod(Class class0, String s) {
    }

    public static Method getFieldGetMethod(Class class0, Field field0) {
    }

    public static Method getFieldSetMethod(Class class0, String s) {
    }

    public static Method getFieldSetMethod(Class class0, Field field0) {
    }

    public static Object getFieldValue(Object object0, String s) {
    }

    public static Object getFieldValue(Object object0, Field field0) {
    }

    public static String getPropertyDefaultValue(Field field0) {
    }

    private static Object invoke(Object object0, Method method0) {
    }

    public static boolean isBaseDateType(Field field0) {
    }

    private static boolean isISStart(String s) {
    }

    public static boolean isManyToOne(Field field0) {
    }

    public static boolean isManyToOneOrOneToMany(Field field0) {
    }

    public static boolean isOneToMany(Field field0) {
    }

    public static boolean isTransient(Field field0) {
    }

    public static void setFieldValue(Object object0, Field field0, Object object1) {
        try {
            Method method0 = FieldUtils.getFieldSetMethod(object0.getClass(), field0);
            if(method0 != null) {
                method0.setAccessible(true);
                Class class0 = field0.getType();
                if(class0 == String.class) {
                    method0.invoke(object0, object1.toString());
                    return;
                }
                if(class0 != Integer.TYPE && class0 != Integer.class) {
                    if(class0 != Float.TYPE && class0 != Float.class) {
                        if(class0 != Long.TYPE && class0 != Long.class) {
                            if(class0 == Date.class) {
                                Object[] arr_object = new Object[1];
                                arr_object[0] = object1 == null ? ((Date)0) : FieldUtils.stringToDateTime(object1.toString());
                                method0.invoke(object0, arr_object);
                                return;
                            }
                            method0.invoke(object0, object1);
                            return;
                        }
                        Object[] arr_object1 = new Object[1];
                        arr_object1[0] = (long)(object1 == null ? ((long)(((Long)0))) : Long.parseLong(object1.toString()));
                        method0.invoke(object0, arr_object1);
                        return;
                    }
                    Object[] arr_object2 = new Object[1];
                    arr_object2[0] = (float)(object1 == null ? ((float)(((Float)0))) : Float.parseFloat(object1.toString()));
                    method0.invoke(object0, arr_object2);
                    return;
                }
                Object[] arr_object3 = new Object[1];
                arr_object3[0] = (int)(object1 == null ? 0 : Integer.parseInt(object1.toString()));
                method0.invoke(object0, arr_object3);
                return;
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return;
        }
    }

    public static Date stringToDateTime(String s) {
    }

    final class dji.thirdparty.afinal.utils.FieldUtils.1 extends ThreadLocal {
    }

}

