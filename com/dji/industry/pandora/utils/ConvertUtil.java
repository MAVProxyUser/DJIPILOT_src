package com.dji.industry.pandora.utils;

import java.util.Locale;

public class ConvertUtil {
    private static long cre;
    private static long crf;
    private static long crg;
    public static final int crh;
    public static final int cri;
    public static final int crj;
    public static final int crk;
    public static final int crm;
    public static final int crn;

    static {
    }

    public static Long IIl(Object object0) {
        return object0 == null || !(object0 instanceof Long) ? ((long)0L) : ((Long)object0);
    }

    public static Integer IIll(Object object0) {
    }

    public static Float IIlll(Object object0) {
        return object0 == null || !(object0 instanceof Float) ? ((float)0.0f) : ((Float)object0);
    }

    public static Double IIllll(Object object0) {
    }

    public static String Illlllllllllllllllllllll(long v) {
    }

    public static String Illllllllllllllllllllllll(long v) {
    }

    public static String O000000000(Object object0) {
    }

    public static Boolean O0000000000(Object object0) {
    }

    public static double QQO(float f) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
        return boolean0 != null && (boolean0.booleanValue());
    }

    public static String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v, boolean z) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v, boolean z) {
        String s1;
        double f4;
        String s;
        double f2;
        if((f < 0.0)) {
            f2 = Math.abs(f);
            s = "S";
        }
        else {
            f2 = f;
            s = "N";
        }
        int v1 = (int)f2;
        double f3 = (f2 - ((double)v1)) * 60.0;
        if((f1 < 0.0)) {
            f4 = Math.abs(f1);
            s1 = "W";
        }
        else {
            f4 = f1;
            s1 = "E";
        }
        int v2 = (int)f4;
        double f5 = (f3 - ((double)(((int)f3)))) * 60.0;
        double f6 = (f4 - ((double)v2)) * 60.0;
        double f7 = (f6 - ((double)(((int)f6)))) * 60.0;
        switch(v) {
            case 1: {
                return z ? String.format(Locale.US, "%s %02d°%02d\'%02.4f\" %s %02d°%02d\'%02.4f\"", s, v1, ((int)f3), f5, s1, v2, ((int)f6), f7) : String.format(Locale.US, "%s %02d°%02d\'%02.3f\" %s %02d°%02d\'%02.3f\"", s, v1, ((int)f3), f5, s1, v2, ((int)f6), f7);
            }
            case 2: {
                return String.format(Locale.US, "%02d°%02d\'%02d\" %s %02d°%02d\'%02d\" %s", v1, ((int)f3), ((int)f5), s, v2, ((int)f6), ((int)f7), s1);
            }
            case 3: {
                Locale locale1 = Locale.US;
                Object[] arr_object1 = new Object[6];
                if(!s.equals("N")) {
                    v1 = -v1;
                }
                arr_object1[0] = v1;
                arr_object1[1] = (int)f3;
                arr_object1[2] = f5;
                if(!s1.equals("E")) {
                    v2 = -v2;
                }
                arr_object1[3] = v2;
                arr_object1[4] = (int)f6;
                arr_object1[5] = f7;
                return String.format(locale1, (z ? "%02d°%02d\'%02.4f\",%02d°%02d\'%02.4f\"" : "%02d°%02d\'%02.3f\",%02d°%02d\'%02.3f\""), arr_object1);
            }
            case 4: {
                Locale locale2 = Locale.US;
                Object[] arr_object2 = new Object[4];
                String s2 = "-";
                arr_object2[0] = s.equals("N") ? "+" : "-";
                arr_object2[1] = f2;
                if(s1.equals("E")) {
                    s2 = "+";
                }
                arr_object2[2] = s2;
                arr_object2[3] = f4;
                return String.format(locale2, (z ? "%s%.9f %s%.9f" : "%s%.6f %s%.6f"), arr_object2);
            }
            case 5: {
                return z ? String.format(Locale.US, "%02d°%.7f\',%02d°%.7f\'", v1, f3, v2, f6) : String.format(Locale.US, "%02d°%.3f\',%02d°%.3f\'", v1, f3, v2, f6);
            }
            default: {
                Locale locale0 = Locale.US;
                Object[] arr_object = new Object[2];
                if(!s.equals("N")) {
                    f2 = -f2;
                }
                arr_object[0] = f2;
                if(!s1.equals("E")) {
                    f4 = -f4;
                }
                arr_object[1] = f4;
                return String.format(locale0, (z ? "%.9f,%.9f" : "%.6f,%.6f"), arr_object);
            }
        }
    }

    public static String je(int v) {
    }

    public static String jf(int v) {
    }

    public static double toDouble(Double double0) {
    }

    public static float toFloat(Float float0) {
    }

    public static long toLong(Long long0) {
    }
}

