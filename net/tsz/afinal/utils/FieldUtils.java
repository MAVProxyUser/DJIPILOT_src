package net.tsz.afinal.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FieldUtils {
    private static SimpleDateFormat sdf;

    static {
    }

    public static Method getBooleanFieldGetMethod(Class class0, String s) {
    }

    public static Method getBooleanFieldSetMethod(Class class0, Field field0) {
        String s = field0.getName();
        String s1 = FieldUtils.isISStart(field0.getName()) ? "set" + s.substring(2, 3).toUpperCase() + s.substring(3) : "set" + s.substring(0, 1).toUpperCase() + s.substring(1);
        try {
            return class0.getDeclaredMethod(s1, field0.getType());
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            noSuchMethodException0.printStackTrace();
            return null;
        }
    }

    public static String getColumnByField(Field field0) {
    }

    public static Field getFieldByColumnName(Class class0, String s) {
    }

    public static Field getFieldByName(Class class0, String s) {
    }

    public static Method getFieldGetMethod(Class class0, String s) {
    }

    public static Method getFieldGetMethod(Class class0, Field field0) {
    }

    public static Method getFieldSetMethod(Class class0, String s) {
    }

    public static Method getFieldSetMethod(Class class0, Field field0) {
        String s = field0.getName();
        StringBuilder stringBuilder0 = new StringBuilder("set");
        stringBuilder0.append(s.substring(0, 1).toUpperCase());
        stringBuilder0.append(s.substring(1));
        try {
            return class0.getDeclaredMethod(stringBuilder0.toString(), field0.getType());
        }
        catch(NoSuchMethodException unused_ex) {
            return field0.getType() == Boolean.TYPE ? FieldUtils.getBooleanFieldSetMethod(class0, field0) : null;
        }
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
        Class class0 = field0.getType();
        return (class0.equals(String.class)) || (class0.equals(Integer.class)) || (class0.equals(Byte.class)) || (class0.equals(Long.class)) || (class0.equals(Double.class)) || (class0.equals(Float.class)) || (class0.equals(Character.class)) || (class0.equals(Short.class)) || (class0.equals(Boolean.class)) || (class0.equals(Date.class)) || (class0.equals(Date.class)) || (class0.equals(java.sql.Date.class)) || (class0.isPrimitive());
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
                Date date0 = null;
                if(class0 != Integer.TYPE && class0 != Integer.class) {
                    if(class0 != Float.TYPE && class0 != Float.class) {
                        if(class0 != Long.TYPE && class0 != Long.class) {
                            if(class0 == Date.class) {
                                Object[] arr_object = new Object[1];
                                if(object1 != null) {
                                    date0 = FieldUtils.stringToDateTime(object1.toString());
                                }
                                arr_object[0] = date0;
                                method0.invoke(object0, arr_object);
                                return;
                            }
                            method0.invoke(object0, object1);
                            return;
                        }
                        Object[] arr_object1 = new Object[1];
                        arr_object1[0] = (long)(object1 == null ? ((long)null) : Long.parseLong(object1.toString()));
                        method0.invoke(object0, arr_object1);
                        return;
                    }
                    Object[] arr_object2 = new Object[1];
                    arr_object2[0] = (float)(object1 == null ? ((float)null) : Float.parseFloat(object1.toString()));
                    method0.invoke(object0, arr_object2);
                    return;
                }
                Object[] arr_object3 = new Object[1];
                arr_object3[0] = (int)(object1 == null ? ((int)null) : Integer.parseInt(object1.toString()));
                method0.invoke(object0, arr_object3);
                return;
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return;
        }
    }

    private static Date stringToDateTime(String s) {
    }
}

