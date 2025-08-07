package dji.thirdparty.sanselan.util;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

public final class Debug {
    private static long counter;
    public static String newline;

    static {
    }

    private static final String byteQuadToString(int v) {
    }

    public static boolean compare(String s, Map map0, Map map1) {
    }

    public static boolean compare(String s, Map map0, Map map1, ArrayList arrayList0, StringBuffer stringBuffer0) {
        boolean z = true;
        if(map0 == null && map1 == null) {
            Debug.log(stringBuffer0, s + " both maps null");
            return true;
        }
        if(map0 == null) {
            Debug.log(stringBuffer0, s + " map a: null, map b: map");
            return false;
        }
        if(map1 == null) {
            Debug.log(stringBuffer0, s + " map a: map, map b: null");
            return false;
        }
        ArrayList arrayList1 = new ArrayList(map0.keySet());
        ArrayList arrayList2 = new ArrayList(map1.keySet());
        if(arrayList0 != null) {
            arrayList1.removeAll(arrayList0);
            arrayList2.removeAll(arrayList0);
        }
        for(int v = 0; v < arrayList1.size(); ++v) {
            Object object0 = arrayList1.get(v);
            if(arrayList2.contains(object0)) {
                arrayList2.remove(object0);
                Object object1 = map0.get(object0);
                Object object2 = map1.get(object0);
                if(!object1.equals(object2)) {
                    Debug.log(stringBuffer0, s + "key(" + object0 + ") value a: " + object1 + ") !=  b: " + object2 + ")");
                    z = false;
                }
            }
            else {
                Debug.log(stringBuffer0, s + "b is missing key \'" + object0 + "\' from a");
                z = false;
            }
        }
        int v1 = 0;
        while(v1 < arrayList2.size()) {
            Debug.log(stringBuffer0, s + "a is missing key \'" + arrayList2.get(v1) + "\' from b");
            ++v1;
            z = false;
        }
        if(z) {
            Debug.log(stringBuffer0, s + "a is the same as  b");
        }
        return z;
    }

    public static void debug() {
        Debug.newline();
    }

    public static void debug(Class class0, Throwable throwable0) {
    }

    public static void debug(Object object0) {
        System.out.println((object0 == null ? "null" : object0.toString()));
    }

    public static void debug(String s) {
    }

    public static void debug(String s, double f) {
    }

    public static void debug(String s, int v) {
    }

    public static void debug(String s, long v) {
    }

    public static void debug(String s, File file0) {
        Debug.debug((s + ": " + (file0 == null ? "null" : file0.getPath())));
    }

    public static void debug(String s, Object object0) {
    }

    public static void debug(String s, String s1) {
    }

    public static void debug(String s, Throwable throwable0) {
    }

    public static void debug(String s, Calendar calendar0) {
    }

    public static void debug(String s, Date date0) {
        Debug.debug(s, (date0 == null ? "null" : new SimpleDateFormat("MM/dd/yyyy HH:mm:ss").format(date0)));
    }

    public static void debug(String s, List list0) {
        long v = Debug.counter;
        Debug.counter = 1L + v;
        String s1 = " [" + v + "]";
        Debug.debug((s + " (" + list0.size() + ")" + s1));
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            Debug.debug(("\t" + list0.get(v1).toString() + s1));
        }
        Debug.debug();
    }

    public static void debug(String s, Map map0) {
    }

    public static void debug(String s, boolean z) {
    }

    public static void debug(String s, byte[] arr_b) {
        Debug.debug(Debug.getDebug(s, arr_b));
    }

    public static void debug(String s, byte[] arr_b, int v) {
    }

    public static void debug(String s, char[] arr_c) {
        Debug.debug(Debug.getDebug(s, arr_c));
    }

    public static void debug(String s, int[] arr_v) {
    }

    public static void debug(String s, Object[] arr_object) {
        if(arr_object == null) {
            Debug.debug(s, "null");
        }
        Debug.debug(s, arr_object.length);
        for(int v = 0; v < arr_object.length && v < 10; ++v) {
            Debug.debug(("\t" + v), arr_object[v]);
        }
        if(arr_object.length > 10) {
            Debug.debug("\t...");
        }
        Debug.debug();
    }

    public static void debug(Throwable throwable0) {
    }

    public static void debug(Throwable throwable0, int v) {
    }

    public static void debugByteQuad(String s, int v) {
    }

    public static void debugIPQuad(String s, int v) {
    }

    public static void debugIPQuad(String s, byte[] arr_b) {
    }

    public static void dump(String s, Object object0) {
    }

    public static void dumpStack() {
    }

    public static void dumpStack(int v) {
    }

    public static String getDebug(Class class0, Throwable throwable0) {
    }

    public static String getDebug(String s) {
    }

    public static String getDebug(String s, double f) {
    }

    public static String getDebug(String s, int v) {
    }

    public static String getDebug(String s, long v) {
    }

    public static String getDebug(String s, File file0) {
        return Debug.getDebug((s + ": " + (file0 == null ? "null" : file0.getPath())));
    }

    public static String getDebug(String s, Object object0) {
    }

    public static String getDebug(String s, String s1) {
    }

    public static String getDebug(String s, Throwable throwable0) {
        return s + "\r\n" + Debug.getDebug(throwable0);
    }

    public static String getDebug(String s, Calendar calendar0) {
    }

    public static String getDebug(String s, Date date0) {
    }

    public static String getDebug(String s, List list0) {
        StringBuffer stringBuffer0 = new StringBuffer();
        long v = Debug.counter;
        Debug.counter = 1L + v;
        String s1 = " [" + v + "]";
        stringBuffer0.append(Debug.getDebug((s + " (" + list0.size() + ")" + s1)) + Debug.newline);
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            stringBuffer0.append(Debug.getDebug(("\t" + list0.get(v1).toString() + s1)) + Debug.newline);
        }
        stringBuffer0.append(Debug.newline);
        return stringBuffer0.toString();
    }

    public static String getDebug(String s, Map map0) {
    }

    public static String getDebug(String s, boolean z) {
        return Debug.getDebug((s + " " + (z ? "true" : "false")));
    }

    public static String getDebug(String s, byte[] arr_b) {
    }

    public static String getDebug(String s, byte[] arr_b, int v) {
        int v3;
        StringBuffer stringBuffer0 = new StringBuffer();
        if(arr_b == null) {
            stringBuffer0.append(s + " (" + null + ")" + Debug.newline);
            return stringBuffer0.toString();
        }
        stringBuffer0.append(s + " (" + arr_b.length + ")" + Debug.newline);
        for(int v1 = 0; v1 < v && v1 < arr_b.length; ++v1) {
            int v2 = arr_b[v1] & 0xFF;
            switch(v2) {
                case 0: 
                case 10: 
                case 11: 
                case 13: {
                    v3 = 0x20;
                    break;
                }
                default: {
                    v3 = (char)v2;
                }
            }
            stringBuffer0.append("\t" + v1 + ": " + v2 + " (" + ((char)v3) + ", 0x" + Integer.toHexString(v2) + ")" + Debug.newline);
        }
        if(arr_b.length > v) {
            stringBuffer0.append("\t..." + Debug.newline);
        }
        stringBuffer0.append(Debug.newline);
        return stringBuffer0.toString();
    }

    public static String getDebug(String s, char[] arr_c) {
    }

    public static String getDebug(String s, int[] arr_v) {
    }

    public static String getDebug(String s, Object[] arr_object) {
    }

    public static String getDebug(Throwable throwable0) {
    }

    public static String getDebug(Throwable throwable0, int v) {
        new SimpleDateFormat("yyyy-MM-dd kk:mm:ss:SSS");
        return "\r\n" + ("Throwable: " + (throwable0 == null ? "" : "(" + throwable0.getClass().getName() + ")") + ":" + "2024-03-19 17:09:21:173" + "\r\n") + ("Throwable: " + (throwable0 == null ? "null" : throwable0.getLocalizedMessage()) + "\r\n") + "\r\n" + Debug.getStackTrace(throwable0, v) + "Caught here:\r\n" + Debug.getStackTrace(new Exception(), v, 1) + "\r\n";
    }

    public static String getStackTrace(Throwable throwable0) {
        return Debug.getStackTrace(throwable0, -1);
    }

    public static String getStackTrace(Throwable throwable0, int v) {
    }

    public static String getStackTrace(Throwable throwable0, int v, int v1) {
    }

    public static String getType(Object object0) {
    }

    public static boolean isArray(Object object0) {
    }

    private static void log(StringBuffer stringBuffer0, String s) {
    }

    public static void newline() {
    }

    public static final void purgeMemory() {
    }
}

